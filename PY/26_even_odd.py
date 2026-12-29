# Program 1: Check whether a number is even or odd using modulus.
num = 12
if num % 2 == 0:
    print("Even")
else:
    print("Odd")

# Program 2: Print even numbers from 1 to 20.
for i in range(1, 21):
    if i % 2 == 0:
        print(i, end=" ")
print()

# Program 3: Count even and odd numbers in a list.
even = odd = 0
for num in [2, 5, 8, 11, 14]:
    if num % 2 == 0:
        even += 1
    else:
        odd += 1
print("Even count:", even)
print("Odd count:", odd)
