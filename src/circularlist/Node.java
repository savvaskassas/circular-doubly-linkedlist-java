package circularlist;

/**
 * Represents a node in a circular doubly linked list.
 * Each node contains a key and references to the next and previous nodes.
 */
public class Node {
    private int key;
    Node next;
    Node prev;

    /**
     * Constructs a new node with the specified key.
     * The node's next and prev pointers initially point to itself.
     * 
     * @param key the integer key to store in this node
     */
    public Node(int key) {
        this.key = key;
        this.next = this;
        this.prev = this;
    }

    /**
     * Prints the node's key with specified prefix and suffix.
     * 
     * @param pre the string to print before the key
     * @param post the string to print after the key
     */
    public void print(String pre, String post) {
        System.out.print(pre + this.key + post);
    }

    /**
     * Returns the key stored in this node.
     * 
     * @return the integer key
     */
    public int key() {
        return this.key;
    }

    /**
     * Sets the key value for this node.
     * 
     * @param key the new key value
     */
    void setKey(int key) {
        this.key = key;
    }
}
