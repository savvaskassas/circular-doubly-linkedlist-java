# Complexity Analysis

This document provides a detailed time and space complexity analysis for all operations in the Circular Doubly Linked List implementation.

## Table of Contents
- [Basic Operations](#basic-operations)
- [Advanced Operations](#advanced-operations)
- [Sorting Algorithm](#sorting-algorithm)
- [Summary Table](#summary-table)
- [Detailed Analysis](#detailed-analysis)

## Basic Operations

### 1. insertAfterCurrent(int key)

**Time Complexity**: O(1)
- Creating a new node: O(1)
- Updating pointer references: O(1)
- No iteration required

**Space Complexity**: O(1)
- Allocates one new node
- No auxiliary data structures

**Analysis**:
```
Steps:
1. Create new node: 1 operation
2. Update 4 pointers: 4 operations
3. Update current: 1 operation
Total: 6 operations (constant)
```

---

### 2. goNext() / goPrev()

**Time Complexity**: O(1)
- Direct pointer assignment
- No traversal needed

**Space Complexity**: O(1)
- Only updates a single pointer reference

**Analysis**:
```
Steps:
1. Check if current is null: 1 operation
2. Follow pointer reference: 1 operation
Total: 2 operations (constant)
```

---

### 3. print()

**Time Complexity**: O(n)
- Must visit every node exactly once
- n = number of nodes in the list

**Space Complexity**: O(1)
- No additional data structures
- Uses only a single pointer for traversal

**Analysis**:
```
For n nodes:
- Outer loop: 1 iteration
- Do-while loop: n iterations
- Print per node: 1 operation
Total: n + 2 operations
Complexity: O(n)
```

---

### 4. getCurrent()

**Time Complexity**: O(1)
- Direct reference return

**Space Complexity**: O(1)
- No allocation

---

## Advanced Operations

### 5. copy()

**Time Complexity**: O(n)
- Must traverse entire source list: O(n)
- Insert each element into new list: n × O(1) = O(n)

**Space Complexity**: O(n)
- Creates n new nodes
- New CircularList object

**Analysis**:
```
For n nodes:
- Traverse source list: n iterations
- Insert each node: n × O(1)
- Navigation: 1 operation
Total: 2n + 1 operations
Complexity: O(n)
```

**Worst Case**: Empty list → O(1)
**Average Case**: n nodes → O(n)
**Best Case**: Empty list → O(1)

---

### 6. filter(CircularList list)

**Time Complexity**: O(n × m)
- n = size of first list (this)
- m = size of second list (parameter)
- Nested loops: outer O(n) × inner O(m)

**Space Complexity**: O(k)
- k = number of common elements
- Result list stores only matches

**Analysis**:
```
For n nodes in this, m nodes in list:
- Outer loop: n iterations
- Inner loop per outer: m iterations
- Comparison: 1 operation
- Insertion (worst case): k operations
Total: n × m + k operations
Complexity: O(n × m)
```

**Worst Case**: All elements match → O(n × m) + O(n)
**Average Case**: Few matches → O(n × m)
**Best Case**: No matches or empty list → O(1) or O(n × m)

---

### 7. merge(CircularList list)

**Time Complexity**: O(n + m)
- First pass (merge): min(n, m) comparisons
- Second pass (remaining from list1): at most n operations
- Third pass (remaining from list2): at most m operations
- Find minimum: O(n + m)

**Space Complexity**: O(n + m)
- Result list contains all elements from both lists

**Analysis**:
```
For n nodes in this, m nodes in list:
Phase 1 (merge): min(n, m) operations
Phase 2 (remaining this): n - min(n, m) operations
Phase 3 (remaining list): m - min(n, m) operations
Phase 4 (find min): n + m operations

Total: 2(n + m) operations
Complexity: O(n + m)
```

**Precondition**: Both lists must be sorted
**Postcondition**: Result is sorted, current at minimum

---

### 8. multiples()

**Time Complexity**: O(n²)
- Outer loop: n iterations
- Inner loop per outer: n iterations (count occurrences)
- Result check loop: O(k) per insertion
- Total: n × (n + k) → O(n²) since k ≤ n

**Space Complexity**: O(k)
- k = number of duplicate elements
- k ≤ n

**Analysis**:
```
For n nodes:
- Outer loop: n iterations
- Inner loop per outer: n iterations
- Count comparisons: n² comparisons
- Result list check: k operations per match
Total: n² + n×k operations

Since k ≤ n:
Worst case: n² + n² = 2n²
Complexity: O(n²)
```

**Worst Case**: All elements are duplicates → O(n²)
**Average Case**: Few duplicates → O(n²)
**Best Case**: No duplicates → O(n²)

---

## Sorting Algorithm

### 9. selectionSort(CircularList list)

**Time Complexity**: O(n²)
- Outer loop: n iterations
- Inner loop per outer: n iterations (find minimum)
- Swap: O(1)

**Space Complexity**: O(1)
- In-place sorting
- Only uses temporary variables

**Analysis**:
```
For n nodes:
- Outer loop: n iterations
- Inner loop iterations:
  * 1st: n comparisons
  * 2nd: n-1 comparisons
  * 3rd: n-2 comparisons
  * ...
  * nth: 1 comparison

Total comparisons: n + (n-1) + (n-2) + ... + 1
= n(n+1)/2
= (n² + n)/2

Total swaps: n (worst case)

Total: (n² + n)/2 + n
Complexity: O(n²)
```

**Worst Case**: Reverse sorted → O(n²)
**Average Case**: Random order → O(n²)
**Best Case**: Already sorted → O(n²) (still checks)

**Properties**:
- Unstable sort
- Not adaptive (no best case optimization)
- Minimal swaps: O(n)

---

## Summary Table

| Operation | Time Complexity | Space Complexity | Notes |
|-----------|----------------|------------------|-------|
| insertAfterCurrent | O(1) | O(1) | Constant time insertion |
| goNext / goPrev | O(1) | O(1) | Direct pointer navigation |
| print | O(n) | O(1) | Must visit all nodes |
| getCurrent | O(1) | O(1) | Direct access |
| copy | O(n) | O(n) | Full traversal + new list |
| filter | O(n × m) | O(k) | Nested iteration |
| merge | O(n + m) | O(n + m) | Linear merge, requires sorted |
| multiples | O(n²) | O(k) | Nested loops for counting |
| selectionSort | O(n²) | O(1) | In-place, quadratic comparisons |

**Legend**:
- n = number of nodes in the first list
- m = number of nodes in the second list
- k = size of result (k ≤ min(n, m) for filter, k ≤ n for multiples)

---

## Detailed Analysis

### Comparison with Other Data Structures

#### vs. Array

| Operation | Circular DLL | Array |
|-----------|-------------|-------|
| Access by index | O(n) | O(1) |
| Insert at position | O(1)* | O(n) |
| Delete at position | O(1)* | O(n) |
| Search | O(n) | O(n) |
| Space per element | 16-24 bytes | 4 bytes |

*Assuming current pointer is at the position

#### vs. Singly Linked List

| Operation | Circular DLL | Singly LL |
|-----------|-------------|----------|
| Go to previous | O(1) | O(n) |
| Delete current | O(1) | O(n)* |
| Space per node | 16 bytes | 12 bytes |

*Requires finding predecessor

---

### Space Complexity Breakdown

#### Per Node
```
Node object:
- Object header: 8-12 bytes
- int key: 4 bytes
- Node next: 4-8 bytes (reference)
- Node prev: 4-8 bytes (reference)
Total: 20-32 bytes per node

JVM typically: ~24 bytes per node
```

#### Per List
```
CircularList object:
- Object header: 8-12 bytes
- Node current: 4-8 bytes (reference)
Total: 12-20 bytes

JVM typically: ~16 bytes
```

#### Total for n nodes
```
Total memory = List overhead + (n × Node size)
            = 16 + (n × 24)
            = 16 + 24n bytes

Complexity: O(n)
```

---

### Amortized Analysis

#### insertAfterCurrent
- Each operation: O(1)
- n operations: O(n)
- Amortized: O(1) per operation
- No resize operations (unlike dynamic arrays)

#### copy
- Single operation: O(n)
- No amortization benefit
- Always requires full traversal

---

### Practical Performance Considerations

#### Cache Performance
- **Poor spatial locality**: Nodes scattered in heap
- **Impact**: ~2-3x slower than arrays for traversal
- **Mitigation**: Use arrays for sequential access patterns

#### Memory Fragmentation
- Frequent insertions/deletions can fragment heap
- **Impact**: Slower allocation, poor cache usage
- **Mitigation**: Object pooling, bulk allocation

#### Pointer Overhead
- 3x memory overhead vs arrays (24 bytes vs 4 bytes)
- **Impact**: Fewer elements fit in cache
- **Mitigation**: Use when flexibility > memory cost

---

### Big-O Growth Rates

For reference, relative growth rates:

```
O(1)      < O(log n) < O(n) < O(n log n) < O(n²) < O(2ⁿ) < O(n!)

Constant  < Logarithmic < Linear < Linearithmic < Quadratic < Exponential < Factorial

Our operations:
├─ O(1): insertAfterCurrent, goNext, goPrev, getCurrent
├─ O(n): print, copy
├─ O(n × m): filter
├─ O(n + m): merge
└─ O(n²): multiples, selectionSort
```

---

### Optimization Opportunities

#### Filter (O(n × m) → O(n + m))
Use hash set for second list:
```java
Set<Integer> set = new HashSet<>();
// Add all elements from list2: O(m)
// Check each element from list1: O(n)
// Total: O(n + m)
```

#### Multiples (O(n²) → O(n))
Use hash map for counting:
```java
Map<Integer, Integer> counts = new HashMap<>();
// Count occurrences: O(n)
// Filter count > 1: O(n)
// Total: O(n)
```

#### SelectionSort (O(n²) → O(n log n))
Use merge sort or quicksort:
- Average case: O(n log n)
- Trade-off: O(n) extra space

---

## Conclusion

### Strengths
- O(1) insertion at current position
- O(1) bidirectional navigation
- No resize overhead
- Natural circular traversal

### Weaknesses
- O(n) access by position
- O(n²) worst case for some algorithms
- High memory overhead
- Poor cache locality

### Best Use Cases
- Circular buffers
- Round-robin scheduling
- Frequent insertions/deletions at specific positions
- Applications requiring bidirectional traversal

### Avoid When
- Random access is primary operation
- Memory is constrained
- Cache performance is critical
- Working with large datasets
