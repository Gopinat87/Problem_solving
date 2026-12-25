n = 5

# Program 1: Increasing numbers
# Count from 1 to the row number.
print("\nProgram 1: Increasing numbers")
for i in range(1, n+1):
    for c in range(1, i+1):
        print(c, end=" ")
    print()

# Program 2: Repeated row number
# Repeat the row number in each column.
print("\nProgram 2: Repeated row number")
for i in range(1, n+1):
    for c in range(1, i+1):
        print(i, end=" ")
    print()

# Program 3: Descending numbers
# Count down to 1.
print("\nProgram 3: Descending numbers")
for i in range(1, n+1):
    for c in range(1, i+1):
        print(i-c+1, end=" ")
    print()
