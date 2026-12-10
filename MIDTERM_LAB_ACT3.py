

#1
def run_program_1():
    print("==========================================")
    print("Python Program Activity 3")
    print("==========================================")
    
    print("PROGRAM 1: Bytes and Bytearray")
    message = "Hello Python"

    #program 1
    bytes_obj = message.encode("utf-8")
    print(f"1. Bytes object: {bytes_obj}")

    #program 2
    decoded_str = bytes_obj.decode("utf-8")
    print(f"2. Bytes to string: {decoded_str}")

    #program 3
    hex_str = bytes_obj.hex()
    print(f"3. Bytes to hex: {hex_str}")

    #program 4
    hex_to_bytes = bytes.fromhex(hex_str)
    print(f"4. Hex to bytes: {hex_to_bytes}")

    #program 5
    new_bytearray = bytearray(message, "utf-8")
    print(f"5. New bytearray: {new_bytearray}")

    #program 6
    converted_bytearray = bytearray(bytes_obj)
    print(f"6. Bytes to bytearray: {converted_bytearray}")

    #program 7
    sliced_bytes = bytes_obj[6:]
    print(f"7. Sliced bytes: {sliced_bytes}")

    #program 8
    converted_bytearray[0] = ord("h")
    modified_message = converted_bytearray.decode("utf-8")
    print(f"8. Modified message: {modified_message}\n")


#2
def run_program_2():
    print("PROGRAM 2: Strings and Immutability")

    #program 1
    first_name = "Maria"
    last_name = "Santos"
    print(f"First name: {first_name}")
    print(f"Last name: {last_name}")

    #program 2
    full_name = first_name + " " + last_name
    print(f"Full name: {full_name}")

    #program 3
    print(f"First character: {full_name[0]}")
    print(f"Last character: {full_name[-1]}")

    #program 4
    try:
        first_name[0] = "D"
    except TypeError as e:
        print(
            f"Strings are immutable; individual characters cannot be changed directly. ({e})"
        )

    #program 5
    new_name = "D" + first_name[1:]
    print(f"New name: {new_name}")
    print(f"Original name: {first_name}")

    #program 6
    print("Characters in the full name:")
    for ch in full_name:
        print(ch)

    #program 7
    sliced_first = full_name[:5]
    sliced_last = full_name[6:]
    print(f"Sliced first name: {sliced_first}")
    print(f"Sliced last name: {sliced_last}")

    #program 8
    while True:
        char_input = input("Enter one character to search: ")
        if len(char_input) == 1:
            break
        print("Please enter exactly one character.")

    if char_input in full_name:
        index = full_name.find(char_input)
        print(f"Character found at index: {index}")
    else:
        print("Character not found.")


if __name__ == "__main__":
    run_program_1()
    run_program_2()