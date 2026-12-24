# Pattern practice: three programs in one file.
n = 5  # Number of rows

# Program 1: Left-aligned inverted triangle
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 1: Left-aligned inverted triangle")
for i in range(n, 0, -1):
    for s in range(0):
        print(" ", end="")
    for j in range(1, i + 1):
        print("*", end="")
    print()  # Move to the next row.
print()

# Program 2: Right-aligned inverted triangle
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 2: Right-aligned inverted triangle")
for i in range(n, 0, -1):
    for s in range(n - i):
        print(" ", end="")
    for j in range(1, i + 1):
        print("*", end="")
    print()  # Move to the next row.
print()

# Program 3: Hollow inverted triangle
# Outer loop controls rows; inner loops print spaces and stars.
print("Program 3: Hollow inverted triangle")
for i in range(n, 0, -1):
    for s in range(0):
        print(" ", end="")
    for j in range(1, i + 1):
        # Print stars only on the boundary.
        if i == n or j == 1 or j == i:
            print("*", end="")
        else:
            print(" ", end="")
    print()  # Move to the next row.
print()


# Sample output (n = 5):
# Program 1: Left-aligned inverted triangle
# *****
# ****
# ***
# **
# *
# 
# Program 2: Right-aligned inverted triangle
# *****
#  ****
#   ***
#    **
#     *
# 
# Program 3: Hollow inverted triangle
# *****
# *  *
# * *
# **
# *
# 
