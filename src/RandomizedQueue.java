import java.util.Iterator;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

public class RandomizedQueue<Item> implements Iterable<Item> {

    private Item first;
    private Item last;
    private Item[] queue;
    private int n;

    // construct an empty randomized queue
    public RandomizedQueue(){
        queue = (Item[]) new Object[2];
        n = 0;
    }

    // is the randomized queue empty?
    public boolean isEmpty(){
        return n == 0;
    }

    // return the number of items on the randomized queue
    public int size(){
        return n;
    }

    // add the item
    public void enqueue(Item item){
        if( item == null) {
            throw new IllegalArgumentException("Invalid argument: item cannot be null");
        }
        if(n == queue.length){
            resize(2*queue.length);
        }
        queue[n] = queue[0];
        queue[0]= item;
        n++;
    }
    
    
    private void resize(int capacity){
        Item[] copy = (Item[]) new Object[capacity];
        for (int i=0; i < n; i++){
            copy[i] = queue[i];
        }
        queue = copy;
    }

    // remove and return a random item
    public Item dequeue(){
        if(isEmpty()){
            throw new java.util.NoSuchElementException("Queue is empty");
        }

        int random = StdRandom.uniformInt(n);
        Item removed = queue[random];
        queue[random] = queue[n-1];
        queue[n-1] = null;
        n--;

        if (n > 0 && n == queue.length / 4) {
        resize(queue.length / 2);
        }
        return removed;
    }

    // return a random item (but do not remove it)
    public Item sample(){
         if(isEmpty()){
            throw new java.util.NoSuchElementException("Queue is empty");
        }
        int random = StdRandom.uniformInt( size());
        return queue[random];
    }

    private class RandomizedQueueIterator implements Iterator<Item> {
        private int n = 0;
        
        public boolean hasNext() {
            return queue[n + 1] != null;
        }
        
        public Item next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException("No more elements");
            }
            Item next = queue[n+1];
            return next;
        }
        public void remove(){
            throw new UnsupportedOperationException("Unsupported method");
        }
    }
    // return an independent iterator over items in random order
    public Iterator<Item> iterator(){
        return new RandomizedQueueIterator();
    }

    // unit testing (required)
    public static void main(String[] args)

}