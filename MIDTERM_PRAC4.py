from datetime import datetime
import math


def parse_date(prompt_text: str) -> datetime.date:
    formats = ("%m %d, %y", "%m/%d/%Y", "%m-%d-%Y", "%Y-%m-%d")
    while True:
        raw = input(prompt_text).strip()
        for fmt in formats:
            try:
                return datetime.strptime(raw, fmt).date()
            except ValueError:
                continue
        print("Invalid date format. Try something like: 08 1, 21 or 2026-12-08")


def main() -> None:
    print("==========================================")
    print("Python Program Activity 4")
    print("==========================================")

    total_pages = int(input("How many pages does the book have? ").strip())
    pages_read = int(input("How many pages have you read? ").strip())

    print("\nEnter dates (e.g., 08 1, 21) or press Enter to type day counts directly:")
    issue_raw = input("Issue Date (MM DD, YY or Enter to skip): ").strip()

    if issue_raw:
       
        formats = ("%m %d, %y", "%m/%d/%Y", "%m-%d-%Y", "%Y-%m-%d")
        issue_date = None
        for fmt in formats:
            try:
                issue_date = datetime.strptime(issue_raw, fmt).date()
                break
            except ValueError:
                continue
        while issue_date is None:
            issue_date = parse_date("Please re-enter Issue Date (e.g., 08 1, 21): ")

        due_date = parse_date("Due Date (e.g., 08 16, 21): ")
        current_date = parse_date("Current / Today's Date (e.g., 08 11, 21): ")

        days_elapsed = max((current_date - issue_date).days, 0)
        days_remaining = max((due_date - current_date).days, 0)
    else:
        days_elapsed = int(input("How many days have you been reading? ").strip())
        allotted_days = int(input("How many days were allotted for borrowing? ").strip())
        days_remaining = max(allotted_days - days_elapsed, 0)

   
    percent_read = (pages_read / total_pages) * 100 if total_pages > 0 else 0.0

   
    pages_remaining = max(total_pages - pages_read, 0)
    if pages_remaining == 0:
        pages_per_day = 0
    elif days_remaining > 0:
        
        pages_per_day = math.ceil(pages_remaining / days_remaining)
    else:
        pages_per_day = pages_remaining

    print("\n--- Summary ---")
    print(f"Days spent reading: {days_elapsed}")
    print(f"You have read {percent_read:.0f}% of the book.")
    print(f"You have {days_remaining} days remaining to return the book.")
    print(f"You should read {pages_per_day} pages per day.")


if __name__ == "__main__":
    main()