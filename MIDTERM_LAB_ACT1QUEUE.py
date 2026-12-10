PURPOSES = ("Enrollment", "Records", "Payment")
SERVICE_TYPES = ("regular", "priority")
NUM_COUNTERS = 2
MAX_PRIORITY_STREAK = 2  

tickets = []          
completed = []        
counters = []         
next_number = 1       
priority_streak = 0   


class QueueError(ValueError):
    
    def reset_state():
        global next_number, priority_streak
        tickets.clear()
        completed.clear()
        counters[:] = [None for _ in range(NUM_COUNTERS)]  
        next_number = 1
        priority_streak = 0


    reset_state()


def validate_purpose(purpose):
    
    if not isinstance(purpose, str):
        raise QueueError("Purpose must be text.")
    cleaned = purpose.strip().title()
    if cleaned not in PURPOSES:
        raise QueueError(f"Invalid purpose '{purpose.strip()}'. Choose from: {', '.join(PURPOSES)}.")
    return cleaned


def validate_service_type(service_type):
    
    if not isinstance(service_type, str):
        raise QueueError("Service type must be text.")
    cleaned = service_type.strip().lower()
    if cleaned not in SERVICE_TYPES:
        raise QueueError(f"Invalid service type '{service_type.strip()}'. Choose regular or priority.")
    return cleaned


def issue_ticket(purpose, service_type="regular"):
    
    global next_number
    purpose = validate_purpose(purpose)              
    service_type = validate_service_type(service_type)
    ticket = {
        "number": next_number,
        "service_type": service_type,
        "purpose": purpose,
        "status": "waiting",
        "counter": None,
    }
    tickets.append(ticket)
    next_number += 1
    return ticket["number"]


def issue_many(*requests):
    
    cleaned = []
    for position, request in enumerate(requests, start=1):
        try:
            if isinstance(request, str):
                request = (request,)
            if not isinstance(request, (tuple, list)) or not 1 <= len(request) <= 2:
                raise QueueError("a request must be (purpose,) or (purpose, service_type)")
            purpose = validate_purpose(request[0])
            service = validate_service_type(request[1]) if len(request) == 2 else "regular"
        except QueueError as err:
            raise QueueError(f"Request {position} is invalid: {err} No tickets were issued.") from None
        cleaned.append((purpose, service))
    return [issue_ticket(purpose, service) for purpose, service in cleaned]


def get_waiting():
    return [t for t in tickets if t["status"] == "waiting"]


def next_ticket(waiting, priority_streak):
    first_priority = None
    first_regular = None
    for index, ticket in enumerate(waiting):
        if ticket["service_type"] == "priority":
            if first_priority is None:
                first_priority = index
        elif first_regular is None:
            first_regular = index
    if first_priority is None:
        return first_regular            
    if first_regular is None:
        return first_priority
    if priority_streak >= MAX_PRIORITY_STREAK:
        return first_regular
    return first_priority


def update_streak(streak, ticket):
    return streak + 1 if ticket["service_type"] == "priority" else 0


def free_counter_index():
    for i in range(NUM_COUNTERS):
        if counters[i] is None:
            return i
    return None


def call_next():
    global priority_streak
    free = free_counter_index()
    if free is None:
        raise QueueError("All counters are busy. Complete a service first.")
    waiting = get_waiting()
    index = next_ticket(waiting, priority_streak)
    if index is None:
        raise QueueError("No tickets are waiting.")
    ticket = waiting[index]
    ticket["status"] = "serving"
    ticket["counter"] = free + 1
    counters[free] = ticket["number"]
    priority_streak = update_streak(priority_streak, ticket)
    return ticket, free + 1


def parse_ticket_number(text):
    try:
        number = int(str(text).strip())
    except ValueError:
        raise QueueError(f"'{str(text).strip()}' is not a number. Enter a whole ticket number.") from None
    if number < 1:
        raise QueueError("Ticket numbers start at 1.")
    return number


def find_ticket(number):
    for ticket in tickets:
        if ticket["number"] == number:
            return ticket
    return None


def complete_service(number):
    ticket = find_ticket(number)
    if ticket is None:
        raise QueueError(f"Ticket {number} does not exist.")
    if ticket["status"] == "served":
        raise QueueError(f"Ticket {number} was already completed.")
    if ticket["status"] == "cancelled":
        raise QueueError(f"Ticket {number} was cancelled and cannot be completed.")
    if ticket["status"] == "waiting":
        raise QueueError(f"Ticket {number} has not been called yet.")
    counters[ticket["counter"] - 1] = None
    ticket["status"] = "served"
    completed.append(ticket)
    return ticket["counter"]


def cancel_ticket(number):
    ticket = find_ticket(number)
    if ticket is None:
        raise QueueError(f"Ticket {number} does not exist.")
    if ticket["status"] != "waiting":
        raise QueueError(f"Ticket {number} is {ticket['status']}; only waiting tickets can be cancelled.")
    ticket["status"] = "cancelled"


def summary_counts():
    return {
        "waiting": sum(1 for t in tickets if t["status"] == "waiting"),
        "served": sum(1 for t in tickets if t["status"] == "served"),
        "cancelled": sum(1 for t in tickets if t["status"] == "cancelled"),
        "free_counters": sum(1 for c in counters if c is None),
    }


def estimate_position(number):
    
    target = find_ticket(number)
    if target is None:
        raise QueueError(f"Ticket {number} does not exist.")
    if target["status"] != "waiting":
        raise QueueError(f"Ticket {number} is {target['status']}, not waiting.")
    queue = [dict(t) for t in get_waiting()]   
    streak = priority_streak                   
    position = 0
    while queue:
        chosen = queue.pop(next_ticket(queue, streak))
        position += 1
        if chosen["number"] == number:
            return position
        streak = update_streak(streak, chosen)
    raise QueueError("Ticket not found in simulation.")  


def completions_needed(position):
    return max(0, position - summary_counts()["free_counters"])



class WaitingTicketIterator:

    def __init__(self, ticket_list=None):
        self._tickets = tickets if ticket_list is None else ticket_list
        self._position = 0
        self._finished = False

    def __iter__(self):
        return self                      

    def __next__(self):
        if not self._finished:
            while self._position < len(self._tickets):
                ticket = self._tickets[self._position]
                self._position += 1
                if ticket["status"] == "waiting":   
                    return ticket
        self._finished = True
        raise StopIteration



def build_report_lines(**kwargs):
    labels = {
        "waiting": "Waiting",
        "served": "Served",
        "cancelled": "Cancelled",
        "free_counters": "Free counters",
    }
    lines = [f"{label}: {kwargs[key]}" for key, label in labels.items() if key in kwargs]
    for key in sorted(k for k in kwargs if k not in labels):
        lines.append(f"(extra info, not used) {key} = {kwargs[key]}")
    return lines


def report(**kwargs):
    
    for line in build_report_lines(**kwargs):
        print(line)


def describe(ticket):
    return f"#{ticket['number']} [{ticket['service_type']}] {ticket['purpose']}"



MENU_TEXT = """
===================================
 Campus Service Queue Manager
===================================
[1] Issue a ticket
[2] Call the next ticket
[3] Complete a service
[4] Cancel a waiting ticket
[5] Show waiting tickets
[6] Show counter status and completed history
[7] Show a summary report
[8] Exit"""


def menu_issue():
    purpose = input(f"Purpose ({'/'.join(PURPOSES)}): ")
    service = input("Service type (regular/priority) [regular]: ").strip()
    number = issue_ticket(purpose) if service == "" else issue_ticket(purpose, service)
    position = estimate_position(number)
    print(f"Ticket #{number} issued. Estimated call position: {position}.")


def menu_call():
    ticket, counter = call_next()
    print(f"Now serving {describe(ticket)} at counter {counter}.")


def menu_complete():
    number = parse_ticket_number(input("Ticket number to complete: "))
    counter = complete_service(number)
    print(f"Ticket #{number} completed. Counter {counter} is now free.")


def menu_cancel():
    number = parse_ticket_number(input("Ticket number to cancel: "))
    cancel_ticket(number)
    print(f"Ticket #{number} cancelled.")


def menu_show_waiting():
    waiting = list(WaitingTicketIterator())
    if not waiting:
        print("No tickets are waiting.")
        return
    print("Row  Ticket  Type      Purpose      Call position  Completions needed first")
    for row in range(len(waiting)):                      
        t = waiting[row]
        pos = estimate_position(t["number"])
        print(f"{row + 1:<4} #{t['number']:<6} {t['service_type']:<9} {t['purpose']:<12} "
              f"{pos:<14} {completions_needed(pos)}")
    print("Call position = order in which tickets will be called, NOT minutes.")


def menu_show_counters():
    for i in range(NUM_COUNTERS):
        if counters[i] is None:
            print(f"Counter {i + 1}: free")
        else:
            print(f"Counter {i + 1}: busy with ticket #{counters[i]}")
    print("Completed history:")
    if not completed:
        print("  (none yet)")
    for n in range(len(completed)):
        t = completed[n]
        print(f"  {n + 1}. {describe(t)} (counter {t['counter']})")


def menu_report():
    counts = summary_counts()
    report(waiting=counts["waiting"], served=counts["served"],
           cancelled=counts["cancelled"], free_counters=counts["free_counters"])


ACTIONS = {
    "1": menu_issue,
    "2": menu_call,
    "3": menu_complete,
    "4": menu_cancel,
    "5": menu_show_waiting,
    "6": menu_show_counters,
    "7": menu_report,
}


def main():
    while True:
        print(MENU_TEXT)
        try:
            choice = input("Choose an option (1-8): ").strip()
        except EOFError:
            print("\nInput ended. Goodbye.")
            return
        if choice == "8":
            print("Thank you! Have a great day!")
            return
        action = ACTIONS.get(choice)
        if action is None:
            print(f"'{choice}' is not a valid choice. Please enter a number from 1 to 8.")
            continue
        try:
            action()
        except QueueError as err:       
            print(f"Error: {err}")
        except EOFError:
            print("\nInput ended. Goodbye.")
            return


if __name__ == "__main__":
    main()