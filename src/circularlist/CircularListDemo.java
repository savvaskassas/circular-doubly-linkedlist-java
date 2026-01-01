package circularlist;

/**
 * Demonstration program for the CircularList implementation.
 * This class contains examples of how to use the circular doubly linked list.
 */
public class CircularListDemo {
    
    /**
     * Main method demonstrating various operations on CircularList.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Example 1: Basic list operations
        System.out.println("=== Example 1: Basic Operations ===");
        CircularList list1 = new CircularList();
        list1.insertAfterCurrent(5);
        list1.insertAfterCurrent(3);
        list1.insertAfterCurrent(8);
        list1.insertAfterCurrent(1);
        System.out.print("List 1: ");
        list1.print();
        
        // Example 2: Navigation
        System.out.println("\n=== Example 2: Navigation ===");
        System.out.print("Moving forward: ");
        list1.goNext();
        list1.print();
        System.out.print("Moving backward: ");
        list1.goPrev();
        list1.print();
        
        // Example 3: Copy operation
        System.out.println("\n=== Example 3: Copy ===");
        CircularList list2 = list1.copy();
        System.out.print("Copied list: ");
        list2.print();
        
        // Example 4: Filter (intersection)
        System.out.println("\n=== Example 4: Filter (Intersection) ===");
        CircularList list3 = new CircularList();
        list3.insertAfterCurrent(8);
        list3.insertAfterCurrent(10);
        list3.insertAfterCurrent(5);
        list3.insertAfterCurrent(2);
        System.out.print("List A: ");
        list1.print();
        System.out.print("List B: ");
        list3.print();
        CircularList filtered = list1.filter(list3);
        System.out.print("Common elements: ");
        filtered.print();
        
        // Example 5: Merge sorted lists
        System.out.println("\n=== Example 5: Merge Sorted Lists ===");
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
        
        System.out.print("Sorted List 1: ");
        sorted1.print();
        System.out.print("Sorted List 2: ");
        sorted2.print();
        CircularList merged = sorted1.merge(sorted2);
        System.out.print("Merged List: ");
        merged.print();
        
        // Example 6: Find multiples (duplicates)
        System.out.println("\n=== Example 6: Find Duplicates ===");
        CircularList listWithDuplicates = new CircularList();
        listWithDuplicates.insertAfterCurrent(5);
        listWithDuplicates.insertAfterCurrent(3);
        listWithDuplicates.insertAfterCurrent(5);
        listWithDuplicates.insertAfterCurrent(8);
        listWithDuplicates.insertAfterCurrent(3);
        listWithDuplicates.insertAfterCurrent(9);
        System.out.print("List with duplicates: ");
        listWithDuplicates.print();
        CircularList duplicates = listWithDuplicates.multiples();
        System.out.print("Duplicate elements: ");
        duplicates.print();
        
        // Example 7: Selection sort
        System.out.println("\n=== Example 7: Selection Sort ===");
        CircularList unsorted = new CircularList();
        unsorted.insertAfterCurrent(64);
        unsorted.insertAfterCurrent(34);
        unsorted.insertAfterCurrent(25);
        unsorted.insertAfterCurrent(12);
        unsorted.insertAfterCurrent(22);
        unsorted.insertAfterCurrent(11);
        unsorted.insertAfterCurrent(90);
        System.out.print("Before sorting: ");
        unsorted.print();
        CircularList.selectionSort(unsorted);
        System.out.print("After sorting: ");
        unsorted.print();
    }
}
