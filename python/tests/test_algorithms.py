import os
import random
import sys
import unittest

sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from basics.python_basics import even_or_odd, minimum
from searching.binary_search import binary_search
from sorting.bubble_sort import bubble_sort
from sorting.insertion_sort import insertion_sort
from sorting.quick_sort import quick_sort
from sorting.selection_sort import selection_sort


class SortingTests(unittest.TestCase):
    def test_all_sorts_match_the_built_in_sort(self):
        generator = random.Random(2021)
        cases = [[], [1], [2, 1], [3, 3, 3], [5, 6, 1, 9, 4], list(range(20, 0, -1))]
        cases += [[generator.randint(-50, 50) for _ in range(30)] for _ in range(20)]

        for sort in (bubble_sort, insertion_sort, quick_sort, selection_sort):
            for case in cases:
                with self.subTest(sort=sort.__name__, case=case):
                    items = list(case)
                    sort(items)
                    self.assertEqual(items, sorted(case))


class SearchingTests(unittest.TestCase):
    def test_binary_search(self):
        items = [1, 3, 5, 7, 9, 11]
        for index, value in enumerate(items):
            self.assertEqual(binary_search(items, value), index)
        for missing in (0, 4, 12):
            self.assertEqual(binary_search(items, missing), -1)
        self.assertEqual(binary_search([], 1), -1)


class BasicsTests(unittest.TestCase):
    def test_minimum_and_parity(self):
        self.assertEqual(minimum(3, 1, 2), 1)
        self.assertEqual(minimum(1, 1, 2), 1)
        self.assertEqual(even_or_odd(6), "Even")
        self.assertEqual(even_or_odd(3), "Odd")


if __name__ == "__main__":
    unittest.main()
