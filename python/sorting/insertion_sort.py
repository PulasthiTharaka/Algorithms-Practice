"""Insertion sort: O(n) best case, O(n^2) average and worst case."""


def insertion_sort(items):
    """Sort a list in place."""
    for j in range(1, len(items)):
        key = items[j]
        i = j - 1
        while i >= 0 and items[i] > key:
            items[i + 1] = items[i]
            i = i - 1
        items[i + 1] = key


if __name__ == "__main__":
    numbers = [int(value) for value in input("Numbers separated by spaces: ").split()]
    insertion_sort(numbers)
    print("Sorted:", numbers)
