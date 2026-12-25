n = 5

# Program 1: Solid pattern
# Print all stars in each row.
print("\nProgram 1: Solid pattern")
for row in range(1, 2*n):
    i = n-abs(n-row)
    print(" " * (n-i) + "*" * (2*i-1))

# Program 2: Spaced stars
# Separate stars with spaces.
print("\nProgram 2: Spaced stars")
for row in range(1, 2*n):
    i = n-abs(n-row)
    print(" " * (n-i) + "* " * i)

# Program 3: Hollow pattern
# Print only boundary stars.
print("\nProgram 3: Hollow pattern")
for row in range(1, 2*n):
    i = n-abs(n-row)
    print(" " * (n-i) + "".join("*" if c == 0 or c == 2*i-2 else " " for c in range(2*i-1)))
