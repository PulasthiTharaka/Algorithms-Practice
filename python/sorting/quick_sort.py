"""Quick sort (Lomuto partition): O(n log n) average, O(n^2) worst case."""


def partition(items, low, high):
    """Move values <= pivot to the left and return the pivot's final index."""
    pivot = items[high]
    i = low - 1

    for j in range(low, high):
        if items[j] <= pivot:
            i = i + 1
            items[i], items[j] = items[j], items[i]

    items[i + 1], items[high] = items[high], items[i + 1]
    return i + 1


def quick_sort(items, low=0, high=None):
    """Sort a list in place."""
    if high is None:
        high = len(items) - 1

    if low < high:
        pivot_index = partition(items, low, high)
        quick_sort(items, low, pivot_index - 1)
        quick_sort(items, pivot_index + 1, high)


if __name__ == "__main__":
    numbers = [int(value) for value in input("Numbers separated by spaces: ").split()]
    quick_sort(numbers)
    print("Sorted:", numbers)
