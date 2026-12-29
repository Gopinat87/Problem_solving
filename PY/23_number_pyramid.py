n = 5

# Program 1: Repeated row number
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 1: Repeated row number")
for i in range(n):
    k = i
    for j in range(2*n-1):
        print(str(i+1) if abs(j-(n-1))<=k else " ", end=" ")
    print()

# Program 2: Ascending and descending numbers
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 2: Ascending and descending numbers")
for i in range(n):
    k = i
    for j in range(2*n-1):
        print(str(k+1-abs(j-(n-1))) if abs(j-(n-1))<=k else " ", end=" ")
    print()

# Program 3: Increasing distance from center
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 3: Increasing distance from center")
for i in range(n):
    k = i
    for j in range(2*n-1):
        print(str(abs(j-(n-1))+1) if abs(j-(n-1))<=k else " ", end=" ")
    print()
