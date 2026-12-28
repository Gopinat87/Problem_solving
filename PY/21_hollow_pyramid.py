n = 5

# Program 1: Star hollow pyramid
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 1: Star hollow pyramid")
for i in range(n):
    print(" " * (n-i-1), end="")
    for j in range(2*i+1):
        print("*" if j == 0 or j == 2*i or i == n-1 else " ", end="")
    print()

# Program 2: Number hollow pyramid
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 2: Number hollow pyramid")
for i in range(n):
    print(" " * (n-i-1), end="")
    for j in range(2*i+1):
        print(str(i+1) if j == 0 or j == 2*i or i == n-1 else " ", end="")
    print()

# Program 3: Alphabet hollow pyramid
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 3: Alphabet hollow pyramid")
for i in range(n):
    print(" " * (n-i-1), end="")
    for j in range(2*i+1):
        print(chr(65+i) if j == 0 or j == 2*i or i == n-1 else " ", end="")
    print()
