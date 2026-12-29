n = 5

# Program 1: Star pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 1: Star pattern")
for i in range(2*n-1):
    k = i
    for j in range(2*n-1):
        print("*" if j==i or j==2*n-2-i else " ", end=" ")
    print()

# Program 2: Row number pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 2: Row number pattern")
for i in range(2*n-1):
    k = i
    for j in range(2*n-1):
        print(str(i+1) if j==i or j==2*n-2-i else " ", end=" ")
    print()

# Program 3: Alphabet pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 3: Alphabet pattern")
for i in range(2*n-1):
    k = i
    for j in range(2*n-1):
        print(chr(65+i) if j==i or j==2*n-2-i else " ", end=" ")
    print()
