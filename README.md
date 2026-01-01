# Circular Doubly Linked List - Java Implementation

## Contents
1. [Additional Assumptions and Deviations](#additional-assumptions-and-deviations)
2. [Technologies Used](#technologies-used)
3. [Description of Constructed Files](#description-of-constructed-files)
4. [Data Structure Description](#data-structure-description)
5. [System Execution Guide](#system-execution-guide)
6. [System Usage Guide (with examples)](#system-usage-guide-with-examples)
7. [References](#references)

---

## Additional Assumptions and Deviations

- The implementation uses Java as the primary programming language.
- The data structure is designed for educational purposes, demonstrating fundamental concepts of circular doubly linked lists.
- The `current` pointer serves as the entry point and can be moved bidirectionally through the list.
- All nodes maintain circular connectivity, with the last node pointing to the first and vice versa.
- The list supports duplicate elements, which can be detected using the `multiples()` method.
- Sorting is performed in-place using selection sort algorithm.
- The implementation prioritizes clarity and educational value over maximum performance optimization.

---

## Technologies Used

- **Java SE 8+** (core programming language)
- **Java Standard Library** (collections, I/O)
- **JUnit 5** (optional, for unit testing)
- **Javadoc** (documentation generation)

---

## Description of Constructed Files

### Source Code (`src/circularlist/`)
- **`Node.java`**: Represents a node in the circular doubly linked list. Contains:
  - `int key`: The data stored in the node
  - `Node next`: Reference to the next node
  - `Node prev`: Reference to the previous node
  - Helper methods: `print()`, `key()`, `setKey()`

- **`CircularList.java`**: Main implementation of the circular doubly linked list. Includes:
  - Core operations: `insertAfterCurrent()`, `goNext()`, `goPrev()`
  - Advanced operations: `copy()`, `filter()`, `merge()`, `multiples()`
  - Static method: `selectionSort()`

- **`CircularListDemo.java`**: Demonstration program with 7 examples showing:
  - Basic operations (insertion, navigation)
  - List copying
  - Filtering (intersection)
  - Merging sorted lists
  - Finding duplicates
  - Sorting

### Documentation (`docs/`)
- **`architecture.md`**: Detailed architecture documentation including:
  - Class diagrams
  - Design patterns used
  - Algorithm explanations with diagrams
  - Memory management details

- **`complexity-analysis.md`**: Comprehensive complexity analysis covering:
  - Time complexity for each operation
  - Space complexity breakdown
  - Comparison with other data structures
  - Optimization opportunities

### Testing (`tests/`)
- **`CircularListTest.java`**: JUnit 5 test suite with:
  - Unit tests for all operations
  - Edge case testing
  - Boundary condition validation

### Configuration Files
- **`.gitignore`**: Git ignore rules for Java projects
- **`LICENSE`**: MIT License for the project

---

## Data Structure Description

The **Circular Doubly Linked List** is a data structure where:

1. **Nodes**: Each node contains:
   - An integer key (data)
   - A pointer to the next node
   - A pointer to the previous node

2. **Circular Property**: 
   - The last node's `next` points to the first node
   - The first node's `prev` points to the last node
   - No null pointers exist in the structure

3. **Doubly Linked Property**:
   - Bidirectional traversal is possible
   - O(1) insertion and deletion at known positions

4. **Current Pointer**:
   - Maintains a reference to a node in the list
   - Can be moved forward or backward
   - Serves as the insertion point

**Visual Representation**:
```
     ┌─────┐     ┌─────┐     ┌─────┐     ┌─────┐
  ┌─→│  5  │────→│  3  │────→│  8  │────→│  1  │─┐
  │  │     │←────│     │←────│     │←────│     │ │
  │  └─────┘     └─────┘     └─────┘     └─────┘ │
  └────────────────────────────────────────────────┘
          ↑
      current
```

---

## System Execution Guide

### Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
   - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify installation:
     ```bash
     java -version
     javac -version
     ```

2. **Text Editor or IDE** (optional)
   - IntelliJ IDEA, Eclipse, VS Code, or any text editor

### Compilation and Execution

**Step 1: Navigate to Project Directory**
```bash
cd "Circular Doubly Linked List"
```

**Step 2: Compile All Java Files**
```bash
javac src/circularlist/*.java
```

**Step 3: Run the Demo Program**
```bash
java -cp src circularlist.CircularListDemo
```

**Expected Output**:
```
=== Example 1: Basic Operations ===
List 1: [ 1, 8, 3, 5, ]

=== Example 2: Navigation ===
Moving forward: [ 5, 1, 8, 3, ]
Moving backward: [ 1, 8, 3, 5, ]

=== Example 3: Copy ===
Copied list: [ 5, 1, 8, 3, ]

...
```

### Running Tests (Optional)

If you have JUnit 5 configured:
```bash
javac -cp ".:junit-platform-console-standalone.jar" tests/*.java src/circularlist/*.java
java -jar junit-platform-console-standalone.jar --class-path . --scan-class-path
```

---

## System Usage Guide (with examples)

### 1. Creating and Populating a List

**Example: Basic Insertion**
```java
import circularlist.CircularList;

public class Example1 {
    public static void main(String[] args) {
        CircularList list = new CircularList();
        
        // Insert elements
        list.insertAfterCurrent(10);
        list.insertAfterCurrent(20);
        list.insertAfterCurrent(30);
        
        // Print the list
        list.print();  // Output: [ 30, 10, 20, ]
    }
}
```

**Explanation**: Each insertion adds the element after the current position and moves the current pointer to the newly inserted element.

---

### 2. Navigating the List

**Example: Forward and Backward Navigation**
```java
CircularList list = new CircularList();
list.insertAfterCurrent(1);
list.insertAfterCurrent(2);
list.insertAfterCurrent(3);
list.insertAfterCurrent(4);

System.out.println("Starting position:");
list.print();  // [ 4, 1, 2, 3, ]

// Move forward
list.goNext();
System.out.println("After goNext():");
list.print();  // [ 1, 2, 3, 4, ]

// Move backward
list.goPrev();
System.out.println("After goPrev():");
list.print();  // [ 4, 1, 2, 3, ]
```

---

### 3. Copying a List

**Example: Create a Deep Copy**
```java
CircularList original = new CircularList();
original.insertAfterCurrent(5);
original.insertAfterCurrent(10);
original.insertAfterCurrent(15);

CircularList copy = original.copy();

System.out.print("Original: ");
original.print();  // [ 15, 5, 10, ]

System.out.print("Copy: ");
copy.print();      // [ 15, 5, 10, ]
```

---

### 4. Finding Common Elements (Filter)

**Example: Intersection of Two Lists**
```java
CircularList list1 = new CircularList();
list1.insertAfterCurrent(1);
list1.insertAfterCurrent(3);
list1.insertAfterCurrent(5);
list1.insertAfterCurrent(7);

CircularList list2 = new CircularList();
list2.insertAfterCurrent(2);
list2.insertAfterCurrent(3);
list2.insertAfterCurrent(5);
list2.insertAfterCurrent(8);

CircularList common = list1.filter(list2);

System.out.print("List 1: ");
list1.print();     // [ 7, 1, 3, 5, ]

System.out.print("List 2: ");
list2.print();     // [ 8, 2, 3, 5, ]

System.out.print("Common: ");
common.print();    // [ 5, 3, ]
```

---

### 5. Merging Sorted Lists

**Example: Merge Two Sorted Lists**
```java
CircularList sorted1 = new CircularList();
sorted1.insertAfterCurrent(1);
sorted1.insertAfterCurrent(3);
sorted1.insertAfterCurrent(5);
sorted1.insertAfterCurrent(7);

CircularList sorted2 = new CircularList();
sorted2.insertAfterCurrent(2);
sorted2.insertAfterCurrent(4);
sorted2.insertAfterCurrent(6);
sorted2.insertAfterCurrent(8);

CircularList merged = sorted1.merge(sorted2);

System.out.print("Merged: ");
merged.print();    // [ 1, 2, 3, 4, 5, 6, 7, 8, ]
```

**Note**: Both input lists must be sorted in ascending order.

---

### 6. Finding Duplicate Elements

**Example: Identify Elements That Appear Multiple Times**
```java
CircularList list = new CircularList();
list.insertAfterCurrent(5);
list.insertAfterCurrent(3);
list.insertAfterCurrent(5);
list.insertAfterCurrent(8);
list.insertAfterCurrent(3);
list.insertAfterCurrent(9);
list.insertAfterCurrent(3);

CircularList duplicates = list.multiples();

System.out.print("Original: ");
list.print();       // [ 3, 9, 3, 8, 5, 3, 5, ]

System.out.print("Duplicates: ");
duplicates.print(); // [ 3, 5, ]
```

---

### 7. Sorting a List

**Example: Sort Using Selection Sort**
```java
CircularList unsorted = new CircularList();
unsorted.insertAfterCurrent(64);
unsorted.insertAfterCurrent(34);
unsorted.insertAfterCurrent(25);
unsorted.insertAfterCurrent(12);
unsorted.insertAfterCurrent(22);
unsorted.insertAfterCurrent(11);
unsorted.insertAfterCurrent(90);

System.out.print("Before: ");
unsorted.print();  // [ 90, 64, 34, 25, 12, 22, 11, ]

CircularList.selectionSort(unsorted);

System.out.print("After: ");
unsorted.print();  // [ 11, 12, 22, 25, 34, 64, 90, ]
```

---

## References

1. **Data Structures and Algorithms**
   - Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2009). *Introduction to Algorithms* (3rd ed.). MIT Press.

2. **Linked Lists**
   - [Circular Linked List - Wikipedia](https://en.wikipedia.org/wiki/Linked_list#Circular_linked_list)
   - [Doubly Linked List - Wikipedia](https://en.wikipedia.org/wiki/Doubly_linked_list)

3. **Java Documentation**
   - [Oracle Java SE Documentation](https://docs.oracle.com/en/java/)
   - [Java Collections Framework](https://docs.oracle.com/javase/8/docs/technotes/guides/collections/)

4. **Testing**
   - [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

5. **Project Documentation**
   - [Architecture Documentation](docs/architecture.md)
   - [Complexity Analysis](docs/complexity-analysis.md)

---

**License**: MIT License - See [LICENSE](LICENSE) for details  
**Author**: Created as an educational project for data structures and algorithms  
**Contributions**: Issues and feature requests are welcome!
