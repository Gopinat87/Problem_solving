n = 5

# Program 1: Increasing numbers
# Keep a counter across rows and increase it after each number.
print("\nProgram 1: Increasing numbers")
num = 1
for i in range(1, n+1):
    for j in range(i):
        print(num, end=" ")
        num += 1
    print()

# Program 2: Reverse row order
# Keep a counter across rows and increase it after each number.
print("\nProgram 2: Reverse row order")
num = 1
for i in range(n, 0, -1):
    for j in range(i):
        print(num, end=" ")
        num += 1
    print()

# Program 3: Even numbers
# Keep a counter across rows and increase it after each number.
print("\nProgram 3: Even numbers")
num = 2
for i in range(1, n+1):
    for j in range(i):
        print(num, end=" ")
        num += 2
    print()
