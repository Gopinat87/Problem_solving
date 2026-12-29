n = 5

# Program 1: Star pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 1: Star pattern")
for i in range(2*n-1):
    k = n-abs(n-1-i)
    for j in range(2*n):
        print("*" if j<k or j>=2*n-k else " ", end=" ")
    print()

# Program 2: Row number pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 2: Row number pattern")
for i in range(2*n-1):
    k = n-abs(n-1-i)
    for j in range(2*n):
        print(str(i+1) if j<k or j>=2*n-k else " ", end=" ")
    print()

# Program 3: Alphabet pattern
# Outer loop controls rows; inner loop controls columns.
print("\nProgram 3: Alphabet pattern")
for i in range(2*n-1):
    k = n-abs(n-1-i)
    for j in range(2*n):
        print(chr(65+i) if j<k or j>=2*n-k else " ", end=" ")
    print()
