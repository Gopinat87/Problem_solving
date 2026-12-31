# Check divisors up to the square root of the number.
def is_prime(n):
    if n < 2:
        return False
    i = 2
    while i * i <= n:
        if n % i == 0:
            return False
        i += 1
    return True

# Check a single number.
print(is_prime(17))

# Print all prime numbers from 1 to 50.
for n in range(1, 51):
    if is_prime(n):
        print(n, end=" ")
print()

# Count prime numbers in the range.
count = 0
for n in range(1, 51):
    if is_prime(n):
        count += 1
print(count)
