n = 5

# Program 1: Star hollow square
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 1: Star hollow square")
for i in range(n):
    for j in range(n):
        print("*" if i == 0 or i == n-1 or j == 0 or j == n-1 else " ", end=" ")
    print()

# Program 2: Number hollow square
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 2: Number hollow square")
for i in range(n):
    for j in range(n):
        print(str(i+1) if i == 0 or i == n-1 or j == 0 or j == n-1 else " ", end=" ")
    print()

# Program 3: Alphabet hollow square
# Print symbols only on the boundary; leave the interior empty.
print("\nProgram 3: Alphabet hollow square")
for i in range(n):
    for j in range(n):
        print(chr(65+i) if i == 0 or i == n-1 or j == 0 or j == n-1 else " ", end=" ")
    print()
