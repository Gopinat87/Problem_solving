n = 5

# Program 1: Increasing alphabets
# Use character codes to convert a number into a letter.
print("\nProgram 1: Increasing alphabets")
for i in range(1, n+1):
    for j in range(i):
        print(chr(65 + j), end=" ")
    print()

# Program 2: Repeated alphabets
# Use character codes to convert a number into a letter.
print("\nProgram 2: Repeated alphabets")
for i in range(1, n+1):
    for j in range(i):
        print(chr(65 + i-1), end=" ")
    print()

# Program 3: Reverse alphabets
# Use character codes to convert a number into a letter.
print("\nProgram 3: Reverse alphabets")
for i in range(1, n+1):
    for j in range(i):
        print(chr(65 + i-j-1), end=" ")
    print()
