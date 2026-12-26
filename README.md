# Algorithms Practice

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![DSA](https://img.shields.io/badge/Topic-Data%20Structures%20%26%20Algorithms-2E8B57?style=for-the-badge)
![Year](https://img.shields.io/badge/Year-2021-lightgrey?style=for-the-badge)

Core data structures and algorithms written from scratch: data structures in Java, sorting and searching in Python. Neither part has any dependencies.

> Originally written in September and October 2021 as undergraduate practice. In 2026 the code was reorganised, several edge-case bugs were fixed, and tests were added for the Python part.

## Features

- Stack, queues, linked lists and a binary search tree in Java
- Four sorting algorithms and binary search in Python
- Runnable demos, tests for the Python part and a timing comparison

## Data structures (Java)

| Structure | Source | Operations |
|---|---|---|
| Stack | [`CharStack`](java/src/stack/CharStack.java) | push, pop, peek |
| Parentheses checker | [`BracketChecker`](java/src/stack/BracketChecker.java) | Validates `( )` pairs with a stack |
| Linear queue | [`LinearQueue`](java/src/queue/LinearQueue.java) | insert, remove, peek |
| Circular queue | [`CircularQueue`](java/src/queue/CircularQueue.java) | insert with wrap-around, remove, peek |
| Singly linked list | [`LinkList`](java/src/linkedlist/LinkList.java) | insert first, insert after a key, find, delete first |
| Linked list of records | [`StudentList`](java/src/linkedlist/StudentList.java) | insert, delete by name |
| Binary search tree | [`BinarySearchTree`](java/src/tree/BinarySearchTree.java) | insert, iterative and recursive find, in-order, pre-order and post-order traversal |

## Algorithms (Python)

| Algorithm | Source | Average | Worst |
|---|---|---|---|
| Insertion sort | [`insertion_sort.py`](python/sorting/insertion_sort.py) | O(n²) | O(n²) |
| Selection sort | [`selection_sort.py`](python/sorting/selection_sort.py) | O(n²) | O(n²) |
| Bubble sort | [`bubble_sort.py`](python/sorting/bubble_sort.py) | O(n²) | O(n²) |
| Quick sort | [`quick_sort.py`](python/sorting/quick_sort.py) | O(n log n) | O(n²) |
| Binary search | [`binary_search.py`](python/searching/binary_search.py) | O(log n) | O(log n) |

![Line chart of sorting time by list size: bubble, selection and insertion sort rise steeply while quick sort stays near zero](docs/images/sorting-times.png)

Measured with the functions in this repository. Exact times depend on the computer.

There is also a small [Python basics](python/basics/python_basics.py) warm-up.

## Tech stack

| Area | Tools |
|---|---|
| Data structures | Java, no libraries |
| Algorithms and tests | Python, standard library only |

## Getting started

```bash
git clone https://github.com/PulasthiTharaka/Algorithms-Practice.git
cd Algorithms-Practice
```

**Java** (JDK 8 or later), from the `java` folder:

```bash
javac -d out src/stack/*.java src/queue/*.java src/linkedlist/*.java src/tree/*.java
java -cp out stack.StackDemo
java -cp out queue.QueueDemo
java -cp out linkedlist.LinkedListDemo
java -cp out tree.TreeDemo
```

**Python** (3.8 or later), from the `python` folder:

```bash
python sorting/quick_sort.py
python -m unittest discover tests
```

## Author

**Pulasthi Gunasekara** · [GitHub](https://github.com/PulasthiTharaka)
