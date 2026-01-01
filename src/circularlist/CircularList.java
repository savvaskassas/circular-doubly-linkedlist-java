package circularlist;

/**
 * A circular doubly linked list implementation.
 * The list maintains a current pointer that can be moved forward or backward.
 */
public class CircularList {
    private Node current;

    /**
     * Constructs an empty circular list.
     */
    public CircularList() {
        this.current = null;
    }

    /**
     * Returns the current node in the list.
     * 
     * @return the current node, or null if the list is empty
     */
    public Node getCurrent() {
        return this.current;
    }

    /**
     * Inserts a new node with the specified key after the current node.
     * If the list is empty, the new node becomes the current node.
     * After insertion, the current pointer moves to the newly inserted node.
     * 
     * @param key the key value for the new node
     */
    public void insertAfterCurrent(int key) {
        Node tmp = new Node(key);
        if (this.current == null) {
            current = tmp;
            return;
        }
        tmp.prev = current;
        tmp.next = current.next;
        tmp.prev.next = tmp;
        tmp.next.prev = tmp;
        this.current = tmp;
    }

    /**
     * Moves the current pointer to the next node in the list.
     * If the list is empty, this method does nothing.
     */
    public void goNext() {
        if (current == null) return;
        current = current.next;
    }

    /**
     * Moves the current pointer to the previous node in the list.
     * If the list is empty, this method does nothing.
     */
    public void goPrev() {
        if (current == null) return;
        current = current.prev;
    }

    /**
     * Prints the entire list starting from the current node.
     * The list is printed in the format: [ element1, element2, ... ]
     */
    public void print() {
        System.out.print("[");
        if (this.current == null) {
            System.out.println(" ]");
            return;
        }
        Node node = this.current;
        do {
            node.print(" ", ",");
            node = node.next;
        } while(node != this.current);
        System.out.println(" ]");
    }

    /**
     * Creates a deep copy of the current list.
     * The copy has the same elements in the same order.
     * 
     * @return a new CircularList that is a copy of this list
     */
    public CircularList copy() {
        CircularList list = new CircularList();
        if (this.current == null) return list;
        
        Node node = this.current;
        do {
            list.insertAfterCurrent(node.key());
            node = node.next;
        } while(node != this.current);
        list.goNext();
        return list;
    }

    /**
     * Filters this list by another list, returning a new list containing only
     * the common elements (intersection) between the two lists.
     * 
     * @param list the list to filter with
     * @return a new CircularList containing elements present in both lists
     */
    public CircularList filter(CircularList list) {
        // Create the result list that will contain common elements
        CircularList result = new CircularList();
        
        // If either list is empty, return the empty result list
        if (this.current == null || list.current == null) return result;
        
        // Keep starting point for the current list (this)
        Node startThis = this.current;
        
        // Outer loop: Iterate through each node of the current list (this)
        do {
            // Keep starting point for the second list (list)
            Node startList = list.current;
            
            // Inner loop: Iterate through each node of the second list (list)
            do {
                // Check if the key of the current list's node equals the key of the second list's node
                if (this.current.key() == list.current.key()) {
                    // If we find a common element, add it to the result list
                    result.insertAfterCurrent(this.current.key());
                    // Exit the inner loop to continue with the next node of the current list
                    break;
                }
                // Move to the next node of the second list
                list.goNext();
            } while (list.current != startList); // Inner loop ends when we return to the starting point of the second list
            
            this.goNext();
        } while (this.current != startThis); // Outer loop ends when we return to the starting point of the current list
        
        return result;
    }

    /**
     * Merges this sorted list with another sorted list.
     * Both lists must be sorted in ascending order.
     * The result is a new sorted list containing all elements from both lists.
     * 
     * @param list the sorted list to merge with
     * @return a new CircularList containing all elements from both lists in sorted order
     */
    public CircularList merge(CircularList list) {
        CircularList result = new CircularList();
        
        if (this.current == null) return list.copy(); // If this is empty
        if (list.current == null) return this.copy(); // If list is empty
        
        Node thisStart = this.current;
        Node listStart = list.current;
        
        // Merge elements from both lists
        do {
            if (this.current.key() <= list.current.key()) {
                result.insertAfterCurrent(this.current.key());
                this.goNext();
            } else {
                result.insertAfterCurrent(list.current.key());
                list.goNext();
            }
        } while (this.current != thisStart && list.current != listStart);
        
        // Add remaining elements from the first list
        do {
            result.insertAfterCurrent(this.current.key());
            this.goNext();
        } while (this.current != thisStart);
        
        // Add remaining elements from the second list
        do {
            result.insertAfterCurrent(list.current.key());
            list.goNext();
        } while (list.current != listStart);
        
        // Restore the original pointers in the lists
        this.current = thisStart;
        list.current = listStart;
        
        // Find the smallest element in the new list
        Node resultStart = result.current;
        Node minNode = result.current;
        Node temp = result.current;
        do {
            if (temp.key() < minNode.key()) {
                minNode = temp;
            }
            temp = temp.next;
        } while (temp != resultStart);
        result.current = minNode; // Current points to the smallest element
        
        return result;
    }

    /**
     * Returns a new list containing elements that appear multiple times in this list.
     * Each duplicate element appears only once in the result.
     * 
     * @return a new CircularList containing elements that appear more than once
     */
    public CircularList multiples() {
        // Create the result list
        CircularList result = new CircularList();
        
        // If the current list is empty, return the empty result list
        if (this.current == null) return result;
        
        // Keep starting point for the current list
        Node start = this.current;
        Node outer = start;
        
        // Outer loop: Iterate through each node of the list
        do {
            int count = 0; // Counter for the number of occurrences of the current element
            Node inner = start;
            
            // Inner loop: Compare the current node with all other nodes
            do {
                if (outer.key() == inner.key()) {
                    count++;
                }
                inner = inner.next; // Move to the next node
            } while (inner != start); // Inner loop ends when we return to the starting point
            
            if (count > 1) {
                boolean exists = false;
                
                // Check if the element already exists in the result list
                Node resultNode = result.current;
                if (resultNode != null) {
                    Node resultStart = result.current;
                    
                    // Loop to check if the element already exists in the result list
                    do {
                        if (resultNode.key() == outer.key()) {
                            exists = true; // The element already exists
                            break;
                        }
                        resultNode = resultNode.next;
                    } while (resultNode != resultStart); // End when we return to the start of the result list
                }
                
                // If the element doesn't already exist in the result list, add it
                if (!exists) {
                    result.insertAfterCurrent(outer.key());
                }
            }
            outer = outer.next;
        } while (outer != start); // Outer loop ends when we return to the starting point
        
        return result;
    }

    /**
     * Sorts the list using the selection sort algorithm.
     * The algorithm finds the minimum element in each iteration and swaps it with the current position.
     * After sorting, the current pointer points to the smallest element.
     * 
     * @param list the CircularList to sort
     */
    public static void selectionSort(CircularList list) {
        if (list.current == null) return; // If the list is empty, do nothing
        
        Node start = list.current;
        Node sortedBoundary = start;
        
        do {
            Node minNode = sortedBoundary;
            Node current = sortedBoundary.next;
            
            // Find the node with the smallest key
            do {
                if (current.key() < minNode.key()) {
                    minNode = current;
                }
                current = current.next;
            } while (current != list.current);
            
            // Swap values of sortedBoundary and minNode
            if (minNode != sortedBoundary) {
                int temp = sortedBoundary.key();
                sortedBoundary.setKey(minNode.key());
                minNode.setKey(temp);
            }
            
            sortedBoundary = sortedBoundary.next;
        } while (sortedBoundary != list.current);
        
        // Find and move current to the node with the smallest key
        Node minNode = list.current;
        Node temp = list.current.next;
        while (temp != list.current) {
            if (temp.key() < minNode.key()) {
                minNode = temp;
            }
            temp = temp.next;
        }
        list.current = minNode;
    }
}
