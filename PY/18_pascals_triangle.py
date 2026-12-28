n = 5

# Program 1: Standard triangle
# Calculate binomial coefficients for each row.
print("\nProgram 1: Standard triangle")
for i in range(n):
    value = 1
    for j in range(i+1):
        print(value, end=" ")
        value = value * (i-j) // (j+1)
    print()

# Program 2: Centered triangle
# Calculate binomial coefficients for each row.
print("\nProgram 2: Centered triangle")
for i in range(n):
    print(" " * (n-i-1), end="")
    value = 1
    for j in range(i+1):
        print(value, end=" ")
        value = value * (i-j) // (j+1)
    print()

# Program 3: Factorial method
# Calculate binomial coefficients for each row.
print("\nProgram 3: Factorial method")
from math import factorial
for i in range(n):
    for j in range(i+1):
        print(factorial(i) // (factorial(j)*factorial(i-j)), end=" ")
    print()
