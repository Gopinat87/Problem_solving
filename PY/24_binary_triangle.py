n = 5

# Program 1: Alternating by position
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 1: Alternating by position")
for i in range(n):
    k = i
    for j in range(i+1):
        print(str((i+j+1)%2) if True else " ", end=" ")
    print()

# Program 2: Alternating by column
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 2: Alternating by column")
for i in range(n):
    k = i
    for j in range(i+1):
        print(str((j+1)%2) if True else " ", end=" ")
    print()

# Program 3: Alternating by row
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 3: Alternating by row")
for i in range(n):
    k = i
    for j in range(i+1):
        print(str((i+1)%2) if True else " ", end=" ")
    print()
