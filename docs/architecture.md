# Architecture Documentation

## Overview

This document describes the architecture and design decisions of the Circular Doubly Linked List implementation.

## System Architecture

### Class Diagram

```
┌─────────────────────────┐
│        Node             │
├─────────────────────────┤
│ - key: int              │
│ + next: Node            │
│ + prev: Node            │
├─────────────────────────┤
│ + Node(int)             │
│ + print(String, String) │
│ + key(): int            │
│ + setKey(int): void     │
└─────────────────────────┘
           △
           │ uses
           │
┌─────────────────────────┐
│    CircularList         │
├─────────────────────────┤
│ - current: Node         │
├─────────────────────────┤
│ + CircularList()        │
│ + insertAfterCurrent()  │
│ + goNext()              │
│ + goPrev()              │
│ + print()               │
│ + copy()                │
│ + filter()              │
│ + merge()               │
│ + multiples()           │
│ + selectionSort()       │
└─────────────────────────┘
```

## Core Components

### 1. Node Class

**Purpose**: Represents a single element in the circular doubly linked list.

**Key Features**:
- Encapsulates the integer data (key)
- Maintains bidirectional links (next and prev)
- Self-referential by default (points to itself when created)

**Design Decisions**:
- `next` and `prev` are package-private to allow CircularList direct access while hiding from external users
- The `key` field is private with a getter method for encapsulation
- Constructor initializes the node to point to itself, simplifying insertion logic

### 2. CircularList Class

**Purpose**: Manages the circular doubly linked list structure and provides operations.

**Key Features**:
- Maintains a `current` pointer for navigation
- Provides insertion, navigation, and manipulation methods
- Implements advanced algorithms (filter, merge, sort)

**Design Decisions**:
- Single pointer (`current`) reduces memory overhead
- Circular structure eliminates null checks for next/prev operations
- Methods preserve the circular property after every operation

## Data Structure Properties

### Circular Property

Every node's `next` pointer eventually leads back to itself:
```
node -> node.next -> node.next.next -> ... -> node
```

The same applies in reverse with `prev` pointers.

### Doubly Linked Property

Every node maintains two pointers:
- `next`: Points to the successor
- `prev`: Points to the predecessor

This allows O(1) bidirectional traversal.

## Key Algorithms

### 1. Insertion (insertAfterCurrent)

**Time Complexity**: O(1)

**Algorithm**:
1. Create a new node
2. If list is empty, set current to the new node (which points to itself)
3. Otherwise:
   - Link the new node between current and current.next
   - Update all four pointer references
4. Move current to the newly inserted node

**Diagram**:
```
Before:  A ⟷ B ⟷ C ⟷ A  (current at B)
After:   A ⟷ B ⟷ X ⟷ C ⟷ A  (current at X)
```

### 2. Filter (Intersection)

**Time Complexity**: O(n × m)

**Algorithm**:
1. Iterate through each element of the first list (outer loop)
2. For each element, search the entire second list (inner loop)
3. If a match is found, add to result and break inner loop
4. Continue until all elements are processed

**Properties**:
- Preserves order from the first list
- No duplicates in result (each match only added once)

### 3. Merge (Sorted Lists)

**Time Complexity**: O(n + m)

**Algorithm**:
1. Compare elements from both lists
2. Insert the smaller element into result
3. Advance the pointer of the list from which element was taken
4. Continue until one list is exhausted
5. Append remaining elements from both lists
6. Find and set current to the minimum element

**Properties**:
- Requires both input lists to be sorted
- Result is sorted in ascending order
- Original lists remain unchanged (pointers restored)

### 4. Multiples (Find Duplicates)

**Time Complexity**: O(n²)

**Algorithm**:
1. For each element in the list (outer loop)
2. Count its occurrences by traversing the entire list (inner loop)
3. If count > 1 and element not already in result, add it
4. Continue for all elements

**Properties**:
- Each duplicate element appears once in result
- Order of first occurrence is preserved

### 5. Selection Sort

**Time Complexity**: O(n²)

**Algorithm**:
1. Set sorted boundary to the starting node
2. For each position from boundary to end:
   - Find the minimum element in the unsorted portion
   - Swap it with the element at the boundary
   - Move boundary forward
3. Find the overall minimum and set current to it

**Properties**:
- In-place sorting (O(1) space)
- Unstable sort
- Current pointer ends at the minimum element

## Memory Management

### Memory Layout

```
Heap Memory:
┌──────────┬──────────┬──────────┬──────────┐
│  Node A  │  Node B  │  Node C  │  Node D  │
│  key: 5  │  key: 3  │  key: 8  │  key: 1  │
│  next: → │  next: → │  next: → │  next: → │
│  prev: ← │  prev: ← │  prev: ← │  prev: ← │
└──────────┴──────────┴──────────┴──────────┘
     ↓          ↓          ↓          ↓
   [B]        [C]        [D]        [A]  (circular)

Stack Memory:
┌──────────────────┐
│  CircularList    │
│  current: → [A]  │
└──────────────────┘
```

### Space Complexity

- **Node**: 16 bytes (int + 2 references) + object header
- **CircularList**: 8 bytes (1 reference) + object header
- **Total for n nodes**: O(n) space

## Design Patterns

### 1. Iterator Pattern (Implicit)

The `current` pointer and `goNext()`/`goPrev()` methods implement a form of the Iterator pattern, allowing traversal without exposing internal structure.

### 2. Factory Pattern (Implicit)

Methods like `copy()`, `filter()`, `merge()`, and `multiples()` act as factory methods, creating and returning new CircularList instances.

### 3. Template Method Pattern

The traversal logic is consistent across methods:
```java
Node start = current;
do {
    // Process current node
    goNext();
} while (current != start);
```

## Thread Safety

**Current Status**: Not thread-safe

**Considerations**:
- No synchronization mechanisms
- Concurrent modifications can corrupt the list structure
- Requires external synchronization for multi-threaded use

**Future Improvements**:
- Add synchronized methods
- Implement copy-on-write for read-heavy scenarios
- Use concurrent data structures

## Performance Characteristics

### Best Use Cases
- Circular buffers
- Round-robin scheduling
- Polynomial arithmetic
- Undo/redo functionality
- Music/video playlist management

### Limitations
- No random access (must traverse to find elements)
- Higher memory overhead than arrays (3x per element)
- Cache unfriendly (non-contiguous memory)

## Extension Points

### Future Enhancements

1. **Generic Type Support**
   ```java
   public class CircularList<T> {
       private Node<T> current;
       // ...
   }
   ```

2. **Iterator Implementation**
   ```java
   public class CircularListIterator implements Iterator<Integer> {
       // Implement hasNext(), next(), remove()
   }
   ```

3. **Bulk Operations**
   - `addAll(Collection)`
   - `removeAll(Predicate)`
   - `forEach(Consumer)`

4. **Search Optimization**
   - Hash-based lookup for O(1) contains()
   - Skip list for O(log n) search

## Testing Strategy

### Unit Tests

1. **Node Tests**
   - Constructor initialization
   - Getter/setter methods
   - Print functionality

2. **CircularList Tests**
   - Empty list operations
   - Single element operations
   - Multiple element operations
   - Edge cases (null, duplicates)

3. **Algorithm Tests**
   - Filter with various inputs
   - Merge sorted lists
   - Selection sort correctness
   - Multiples detection

### Integration Tests

- End-to-end scenarios from CircularListDemo
- Performance benchmarks
- Memory leak detection

## Conclusion

This architecture provides a clean, maintainable implementation of a circular doubly linked list with a focus on:
- Simplicity in design
- Efficient core operations
- Rich set of utility methods
- Clear separation of concerns

The single-pointer approach with bidirectional navigation strikes a balance between functionality and simplicity, making the code easy to understand and extend.
