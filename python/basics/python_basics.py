"""First steps in Python: conditions, loops and formatted output."""


def minimum(a, b, c):
    if a <= b and a <= c:
        return a
    if b <= a and b <= c:
        return b
    return c


def even_or_odd(number):
    return "Even" if number % 2 == 0 else "Odd"


def number_triangle(rows):
    for i in range(1, rows + 1):
        for j in range(1, i + 1):
            print(j, end="")
        print()


if __name__ == "__main__":
    print("Minimum of 10, 20, 30:", minimum(10, 20, 30))
    print("6 is", even_or_odd(6))

    total = 0
    for i in range(1, 6):
        total = total + i
    print("Sum of 1 to 5:", total)

    for count in range(4, 1, -1):
        print("Counting down:", count)

    number_triangle(7)
