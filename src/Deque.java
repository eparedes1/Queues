import edu.princeton.cs.algs4.StdOut;
import java.util.Iterator;

public class Deque<Item> implements Iterable<Item> {

    
    private class Node {
        Item item;
        Node next;
        Node prev;
    }

    private Node first;
    private Node last;
    private int size= 0;

    // construct an empty deque
    public Deque(){
       first = null;
        last = null;
        size = 0;
    }

    // is the deque empty?
    public boolean isEmpty(){
        return first == null;
    }

    // return the number of items on the deque
    public int size(){
        return size;
    }

    // add the item to the front
    public void addFirst(Item item){
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        Node oldfirst = first;
        Node newfirst = new Node();
        if(isEmpty()){
            newfirst.item = item;
            first = newfirst;
            last = first;
        }else{
            newfirst.item = item;
            newfirst.next = oldfirst;
            oldfirst.prev = newfirst;
            first = newfirst;
        }
        size++;
    }

    // add the item to the back
    public void addLast(Item item){
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        Node oldlast = last;
        Node newlast = new Node();
        newlast.item = item;
         if (isEmpty()) {
        first = newlast;
        last = newlast;
        } else {
        oldlast.next = newlast;
        newlast.prev = oldlast;
        last = newlast;
    }
    size++;
    }

    // remove and return the item from the front
    public Item removeFirst(){
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Deque is empty");
        }
        Item item = first.item;
        if(size == 1 )
        {
            first = null;
            last = null;
        }else{
            first = first.next; 
            first.prev = null;
        }
         size --;
        return item;
        }
        

    // remove and return the item from the back
    public Item removeLast(){
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Deque is empty");
        }
        Item item = last.item;

       if(size == 1 ){
        first = null;
        last = null;
       }else{
         last = last.prev; 
         last.next = null;
       } 
        size--;
         return item;
    }
    
    private class ListIterator implements Iterator<Item>{
        private Node current = first;

        public boolean hasNext() {
            return current.next != null;
        }
        public Item next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException("No more elements");
            }
            Item item = current.item;
            current = current.next;
            return item;
        }
        public void remove(){
            throw new UnsupportedOperationException("Unsupported method");
        }
    }

    // return an iterator over items in order from front to back
    public Iterator<Item> iterator(){
        return new ListIterator();
    }

    // unit testing (required)
    public static void main(String[] args){
        Deque<Integer> deque = new Deque<>();
        deque.addFirst(1);
        deque.addLast(2);
        deque.addFirst(0);
        StdOut.println("Size: " + deque.size()); // Should print 3
        StdOut.println("Remove First: " + deque.removeFirst()); // Should print 0
        StdOut.println("Remove Last: " + deque.removeLast()); // Should print 2
        StdOut.println("Is Empty: " + deque.isEmpty()); // Should print false
        StdOut.println("Size: " + deque.size()); // Should print 1

        for (int item : deque) {
            StdOut.println(item); // Should print 1
        }
    }

}