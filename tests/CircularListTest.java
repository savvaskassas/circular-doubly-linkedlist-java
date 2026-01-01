package circularlist;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CircularList implementation.
 * This class uses JUnit 5 for testing.
 * 
 * To run tests, you need JUnit 5 in your classpath.
 */
public class CircularListTest {
    
    private CircularList list;
    
    @BeforeEach
    public void setUp() {
        list = new CircularList();
    }
    
    @Test
    public void testEmptyList() {
        assertNull(list.getCurrent(), "Empty list should have null current");
    }
    
    @Test
    public void testInsertSingleElement() {
        list.insertAfterCurrent(5);
        assertNotNull(list.getCurrent(), "List should not be null after insertion");
        assertEquals(5, list.getCurrent().key(), "Inserted element should have correct key");
    }
    
    @Test
    public void testInsertMultipleElements() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(3);
        
        assertEquals(3, list.getCurrent().key(), "Current should be at last inserted element");
        list.goNext();
        assertEquals(1, list.getCurrent().key(), "Navigation should work correctly");
    }
    
    @Test
    public void testNavigationForward() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(3);
        
        list.goNext(); // Should go to 1
        assertEquals(1, list.getCurrent().key());
        list.goNext(); // Should go to 2
        assertEquals(2, list.getCurrent().key());
        list.goNext(); // Should go to 3 (circular)
        assertEquals(3, list.getCurrent().key());
    }
    
    @Test
    public void testNavigationBackward() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(3);
        
        list.goPrev(); // Should go to 2
        assertEquals(2, list.getCurrent().key());
        list.goPrev(); // Should go to 1
        assertEquals(1, list.getCurrent().key());
        list.goPrev(); // Should go to 3 (circular)
        assertEquals(3, list.getCurrent().key());
    }
    
    @Test
    public void testCopy() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(3);
        
        CircularList copy = list.copy();
        assertNotNull(copy.getCurrent(), "Copy should not be null");
        
        // Verify elements match
        int count = 0;
        Node start = copy.getCurrent();
        Node current = start;
        do {
            count++;
            current = current.next;
        } while (current != start);
        
        assertEquals(3, count, "Copy should have same number of elements");
    }
    
    @Test
    public void testFilterWithCommonElements() {
        // List 1: [1, 3, 5, 7]
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(3);
        list.insertAfterCurrent(5);
        list.insertAfterCurrent(7);
        
        // List 2: [3, 5, 9]
        CircularList list2 = new CircularList();
        list2.insertAfterCurrent(3);
        list2.insertAfterCurrent(5);
        list2.insertAfterCurrent(9);
        
        CircularList result = list.filter(list2);
        assertNotNull(result.getCurrent(), "Filter result should not be null");
        
        // Should contain 3 and 5
        assertEquals(5, result.getCurrent().key());
        result.goNext();
        assertEquals(3, result.getCurrent().key());
    }
    
    @Test
    public void testFilterWithNoCommonElements() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        
        CircularList list2 = new CircularList();
        list2.insertAfterCurrent(3);
        list2.insertAfterCurrent(4);
        
        CircularList result = list.filter(list2);
        assertNull(result.getCurrent(), "Filter with no common elements should return empty list");
    }
    
    @Test
    public void testMergeSortedLists() {
        // List 1: [1, 3, 5]
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(3);
        list.insertAfterCurrent(5);
        
        // List 2: [2, 4, 6]
        CircularList list2 = new CircularList();
        list2.insertAfterCurrent(2);
        list2.insertAfterCurrent(4);
        list2.insertAfterCurrent(6);
        
        CircularList merged = list.merge(list2);
        
        // Verify sorted order starting from minimum (1)
        assertEquals(1, merged.getCurrent().key());
        merged.goNext();
        assertEquals(2, merged.getCurrent().key());
        merged.goNext();
        assertEquals(3, merged.getCurrent().key());
    }
    
    @Test
    public void testMultiplesWithDuplicates() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(3);
        list.insertAfterCurrent(2);
        
        CircularList result = list.multiples();
        assertNotNull(result.getCurrent(), "Multiples result should not be null");
        
        // Should contain 1 and 2 (both appear twice)
        int count = 0;
        Node start = result.getCurrent();
        Node current = start;
        do {
            count++;
            current = current.next;
        } while (current != start);
        
        assertEquals(2, count, "Should have 2 duplicate elements");
    }
    
    @Test
    public void testMultiplesWithNoDuplicates() {
        list.insertAfterCurrent(1);
        list.insertAfterCurrent(2);
        list.insertAfterCurrent(3);
        
        CircularList result = list.multiples();
        assertNull(result.getCurrent(), "Multiples with no duplicates should return empty list");
    }
    
    @Test
    public void testSelectionSort() {
        list.insertAfterCurrent(64);
        list.insertAfterCurrent(34);
        list.insertAfterCurrent(25);
        list.insertAfterCurrent(12);
        list.insertAfterCurrent(22);
        
        CircularList.selectionSort(list);
        
        // Verify sorted order starting from minimum
        assertEquals(12, list.getCurrent().key());
        list.goNext();
        assertEquals(22, list.getCurrent().key());
        list.goNext();
        assertEquals(25, list.getCurrent().key());
        list.goNext();
        assertEquals(34, list.getCurrent().key());
        list.goNext();
        assertEquals(64, list.getCurrent().key());
    }
    
    @Test
    public void testSelectionSortEmptyList() {
        CircularList.selectionSort(list);
        assertNull(list.getCurrent(), "Sorting empty list should remain empty");
    }
    
    @Test
    public void testSelectionSortSingleElement() {
        list.insertAfterCurrent(42);
        CircularList.selectionSort(list);
        assertEquals(42, list.getCurrent().key(), "Single element should remain unchanged");
    }
}
