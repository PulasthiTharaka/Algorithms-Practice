"""Selection sort: O(n^2) comparisons, but at most n - 1 swaps."""


def selection_sort(items):
    """Sort a list in place."""
    n = len(items)
    for i in range(0, n - 1):
        smallest = i
        for j in range(i + 1, n):
            if items[j] < items[smallest]:
                smallest = j
        items[i], items[smallest] = items[smallest], items[i]


if __name__ == "__main__":
    numbers = [int(value) for value in input("Numbers separated by spaces: ").split()]
    selection_sort(numbers)
    print("Sorted:", numbers)
