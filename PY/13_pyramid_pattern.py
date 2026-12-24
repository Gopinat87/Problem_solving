# Pattern practice: three programs in one file.
n = 5  # Number of rows

# Program 1: Solid pyramid
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 1: Solid pyramid")
for i in range(1, n + 1):
    for s in range(n - i):
        print(" ", end="")
    for j in range(1, 2 * i - 1 + 1):
        print("*", end="")
    print()  # Move to the next row.
print()

# Program 2: Spaced-star pyramid
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 2: Spaced-star pyramid")
for i in range(1, n + 1):
    for s in range(n - i):
        print(" ", end="")
    for j in range(1, i + 1):
        print("* ", end="")
    print()  # Move to the next row.
print()

# Program 3: Hollow pyramid
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 3: Hollow pyramid")
for i in range(1, n + 1):
    for s in range(n - i):
        print(" ", end="")
    for j in range(1, 2 * i - 1 + 1):
        # Print stars only on the boundary.
        if i == n or j == 1 or j == 2 * i - 1:
            print("*", end="")
        else:
            print(" ", end="")
    print()  # Move to the next row.
print()


# Sample output (n = 5):
# Program 1: Solid pyramid
#     *
#    ***
#   *****
#  *******
# *********
# 
# Program 2: Spaced-star pyramid
#     * 
#    * * 
#   * * * 
#  * * * * 
# * * * * * 
# 
# Program 3: Hollow pyramid
#     *
#    * *
#   *   *
#  *     *
# *********
# 
