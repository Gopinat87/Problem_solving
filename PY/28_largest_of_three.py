a, b, c = 10, 25, 15

# Compare all three numbers using if-elif.
if a >= b and a >= c:
    print(a)
elif b >= c:
    print(b)
else:
    print(c)

# Compare two numbers first using nested if.
if a >= b:
    if a >= c:
        print(a)
    else:
        print(c)
else:
    if b >= c:
        print(b)
    else:
        print(c)

# Use the built-in max function.
print(max(a, b, c))
