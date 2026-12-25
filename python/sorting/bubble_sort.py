"""Bubble sort: O(n^2). The smallest value moves to the front on every pass."""


def bubble_sort(items):
    """Sort a list in place."""
    n = len(items)
    for i in range(0, n):
        for j in range(n - 1, i, -1):
            if items[j] < items[j - 1]:
                items[j], items[j - 1] = items[j - 1], items[j]


if __name__ == "__main__":
    numbers = [int(value) for value in input("Numbers separated by spaces: ").split()]
    bubble_sort(numbers)
    print("Sorted:", numbers)
