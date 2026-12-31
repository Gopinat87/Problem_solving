n = 5
# Multiply integers from 1 to n using a for loop.
result = 1
for i in range(1, n + 1):
    result *= i
print(result)

# Repeat multiplication using a while loop.
result = 1
i = 1
while i <= n:
    result *= i
    i += 1
print(result)

# Recursion stops when n reaches 0 or 1.
def factorial(n):
    if n <= 1:
        return 1
    return n * factorial(n - 1)

print(factorial(n))
