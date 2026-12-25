"""Recursive binary search: O(log n). The list must already be sorted."""


def binary_search(items, key, low=0, high=None):
    """Return the index of key, or -1 when it is not in the list."""
    if high is None:
        high = len(items) - 1

    if high < low:
        return -1

    mid = (low + high) // 2

    if items[mid] == key:
        return mid
    if items[mid] > key:
        return binary_search(items, key, low, mid - 1)
    return binary_search(items, key, mid + 1, high)


if __name__ == "__main__":
    numbers = sorted(int(value) for value in input("Numbers separated by spaces: ").split())
    target = int(input("Number to find: "))
    print("Sorted list:", numbers)

    result = binary_search(numbers, target)
    if result == -1:
        print("Element is not in the list")
    else:
        print("Element is at index", result)
