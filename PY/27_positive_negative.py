# Check whether a number is positive, negative or zero.
n = -5
if n > 0:
    print("Positive")
elif n < 0:
    print("Negative")
else:
    print("Zero")

# Count positive and negative numbers.
numbers = [3, -2, 0, 5, -7]
positive = negative = 0
for n in numbers:
    if n > 0:
        positive += 1
    elif n < 0:
        negative += 1
print(positive, negative)

# Separate positive and negative numbers into lists.
positives = []
negatives = []
for n in numbers:
    if n > 0:
        positives.append(n)
    elif n < 0:
        negatives.append(n)
print(positives, negatives)
