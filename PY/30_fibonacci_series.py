n = 10
# Add the previous two numbers using a for loop.
a, b = 0, 1
for i in range(n):
    print(a, end=" ")
    a, b = b, a + b
print()

# Generate the same series using a while loop.
a, b = 0, 1
i = 0
while i < n:
    print(a, end=" ")
    a, b = b, a + b
    i += 1
print()

# Recursively calculate each Fibonacci number.
def fib(n):
    if n <= 1:
        return n
    return fib(n - 1) + fib(n - 2)

for i in range(n):
    print(fib(i), end=" ")
print()
