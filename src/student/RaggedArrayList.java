/**
 * File: RaggedArrayList.java
 * ****************************************************************************
 *                           Revision History
 * ****************************************************************************
 *
 * 8/2015 - Anne Applin - Added formatting and JavaDoc
 * 2015 - Bob Boothe - starting code
 * ****************************************************************************
 */
package student;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * *
 * The RaggedArrayList is a 2 level data structure that is an array of arrays.
 *
 * It keeps the items in sorted order according to the comparator. Duplicates
 * are allowed. New items are added after any equivalent items.
 *
 * NOTE: normally fields, internal nested classes and non API methods should all
 * be private, however they have been made public so that the tester code can
 * set them
 *
 * @author Bob Booth
 * @param <E> A generic data type so that this structure can be built with any
 * data type (object)
 */
public class RaggedArrayList<E> implements Iterable<E> {

    // must be even so when split get two equal pieces
    private static final int MINIMUM_SIZE = 4;
    /**
     * The total number of elements in the entire RaggedArrayList
     */
    public int size;
    /**
     * really is an array of L2Array, but compiler won't let me cast to that
     */
    public Object[] l1Array;
    /**
     * The number of elements in the l1Array that are used.
     */
    public int l1NumUsed;
    /**
     * a Comparator object so we can use compare for Song
     */
    private Comparator<E> comp;

    /**
     * create an empty list always have at least 1 second level array even if
     * empty, makes code easier (DONE - do not change)
     *
     * @param c a comparator object
     */
    public RaggedArrayList(Comparator<E> c) {
        size = 0;
        // you can't create an array of a generic type
        l1Array = new Object[MINIMUM_SIZE];
        // first 2nd level array
        l1Array[0] = new L2Array(MINIMUM_SIZE);
        l1NumUsed = 1;
        comp = c;
    }

    /**
     * ***********************************************************
     * nested class for 2nd level arrays read and understand it. (DONE - do not
     * change)
     */
    public class L2Array {

        /**
         * the array of items
         */
        public E[] items;
        /**
         * number of items in this L2Array with values
         */
        public int numUsed;

        /**
         * Constructor for the L2Array
         *
         * @param capacity the initial length of the array
         */
        public L2Array(int capacity) {
            // you can't create an array of a generic type
            items = (E[]) new Object[capacity];
            numUsed = 0;
        }
    }// end of nested class L2Array

    // ***********************************************************
    /**
     * total size (number of entries) in the entire data structure (DONE - do
     * not change)
     *
     * @return total size of the data structure
     */
    public int size() {
        return size;
    }

    /**
     * null out all references so garbage collector can grab them but keep
     * otherwise empty l1Array and 1st L2Array (DONE - Do not change)
     */
    public void clear() {
        size = 0;
        // clear all but first l2 array
        Arrays.fill(l1Array, 1, l1Array.length, null);
        l1NumUsed = 1;
        L2Array l2Array = (L2Array) l1Array[0];
        // clear out l2array
        Arrays.fill(l2Array.items, 0, l2Array.numUsed, null);
        l2Array.numUsed = 0;
    }

    /**
     * *********************************************************
     * nested class for a list position used only internally 2 parts: level 1
     * index and level 2 index
     */
    public class ListLoc {

        /**
         * Level 1 index
         */
        public int level1Index;

        /**
         * Level 2 index
         */
        public int level2Index;

        /**
         * Parameterized constructor DONE (Do Not Change)
         *
         * @param level1Index input value for property
         * @param level2Index input value for property
         */
        public ListLoc(int level1Index, int level2Index) {
            this.level1Index = level1Index;
            this.level2Index = level2Index;
        }

        /**
         * test if two ListLoc's are to the same location (done -- do not
         * change)
         *
         * @param otherObj the other listLoc
         * @return true if they are the same location and false otherwise
         */
        public boolean equals(Object otherObj) {
            // not really needed since it will be ListLoc
            if (getClass() != otherObj.getClass()) {
                return false;
            }
            ListLoc other = (ListLoc) otherObj;

            return level1Index == other.level1Index
                    && level2Index == other.level2Index;
        }

        /**
         * move ListLoc to next entry when it moves past the very last entry it
         * will be one index past the last value in the used level 2 array. Can
         * be used internally to scan through the array for sublist also can be
         * used to implement the iterator.
         */
        public void moveToNext() {

            L2Array current = (L2Array) l1Array[level1Index];
            level2Index++;

            if (level2Index >= current.numUsed && level1Index < l1NumUsed - 1) {
                level1Index++;
                level2Index = 0;

            }

        }
    }

    /**
     * find 1st matching entry
     *
     * @param item the thing we are searching for a place to put.
     * @return ListLoc of 1st matching item or of 1st item greater than the item
     * if no match this might be an unused slot at the end of a level 2 array
     */
    public ListLoc findFront(E item) {

        // start the search at the first level array. 
        for (int i = 0; i < l1NumUsed; i++) {
            // get the level 2 array at this index
            L2Array l2Array = (L2Array) l1Array[i];

            // check if the last item in this level 2 array 
            // is greater than or equal to the item we are looking for
            if (l2Array.numUsed > 0
                    && comp.compare(l2Array.items[l2Array.numUsed - 1], item) >= 0) {
                // if it is, then we need to search through this level 2 array
                // to find the first item that is greater than or equal to the item we are looking
                for (int j = 0; j < l2Array.numUsed; j++) {

                    if (comp.compare(l2Array.items[j], item) >= 0) {
                        return new ListLoc(i, j);
                    }
                }

            }

        }

        int lastIndex = l1NumUsed - 1;
        L2Array lastL2Array = (L2Array) l1Array[lastIndex];
        return new ListLoc(lastIndex, lastL2Array.numUsed);

    }

    /**
     * find location after the last matching entry or if no match, it finds the
     * index of the next larger item this is the position to add a new entry
     * this might be an unused slot at the end of a level 2 array
     *
     * @param item the thing we are searching for a place to put.
     * @return the location where this item should go
     */
    public ListLoc findEnd(E item) {

        // same as findFront except we are looking for the
        // first item that is greater than the item we are looking for
        for (int i = 0; i < l1NumUsed; i++) {
            L2Array l2Array = (L2Array) l1Array[i];

            if (l2Array.numUsed > 0
                    && comp.compare(l2Array.items[l2Array.numUsed - 1], item) >= 0) {

                for (int j = 0; j < l2Array.numUsed; j++) {
                    if (comp.compare(l2Array.items[j], item) > 0) {
                        return new ListLoc(i, j);
                    }
                }
            }
        }

        int lastIndex = l1NumUsed - 1;
        L2Array lastL2Array = (L2Array) l1Array[lastIndex];
        return new ListLoc(lastIndex, lastL2Array.numUsed);

    }

    /**
     * add object after any other matching values findEnd will give the
     * insertion position
     *
     * @param item the thing we are searching for a place to put.
     * @return
     */
    public boolean add(E item) {

        ListLoc loc = findEnd(item);

        int i1 = loc.level1Index;
        int i2 = loc.level2Index;

        L2Array l2Array = (L2Array) l1Array[i1];

        // first part is inserting the item in the l2Array at the right index 
        // returned by findEnd()
        System.arraycopy(l2Array.items, i2, l2Array.items, i2 + 1, l2Array.numUsed - i2);
        l2Array.items[i2] = item; // assigning the value at location index to the item
        l2Array.numUsed++;
        size++;

        // the second part consists of dealing with the level 2 array getting full
        // we have to double or split l2Array depending on the sizes of l1Array and L2Array
        // first, we check if the array is full.
        if (l2Array.numUsed == l2Array.items.length) {

            //now we check if l2Array is smaller than l1Array
            if (l2Array.items.length < l1Array.length) {

                // if it is smaller l2Array should be doubled.
                // we copy l2Array into another array twice the length of l2Array
                l2Array.items = Arrays.copyOf(l2Array.items, (l2Array.items.length) * 2);
            } else {
                // if not we split the array the level 2 Array
                // we declare a second l2Array with the same length as the original array.

                L2Array l2ArrayT = new L2Array(l2Array.items.length);
                // copying the second half of the original l2Array into the new l2Array
                System.arraycopy(l2Array.items, (l2Array.items.length) / 2,
                        l2ArrayT.items, 0, (l2Array.items.length) / 2);
                // filling the top half of the original l2Array with nulls

                Arrays.fill(l2Array.items, l2Array.items.length / 2,
                        l2Array.items.length, null);

                // updating the numUsed for both l2 Arrays
                l2Array.numUsed = (l2Array.items.length) / 2;
                l2ArrayT.numUsed = (l2Array.items.length) / 2;

                // we need to copy the l1Array up by one, to insert l2ArrayT into  it.
                int j = i1 + 1; // index were to insert l2ArrayT.

                System.arraycopy(l1Array, j, l1Array, j + 1, l1NumUsed - j);
                l1Array[j] = l2ArrayT; // level 1 array at wanted 
                //index takes the value of the second l2Array
                l1NumUsed++; // increase the number of values in the level 1 array.

                // we check if l1Array fills up, if it does we double it.
                if (l1NumUsed == l1Array.length) {
                    l1Array = Arrays.copyOf(l1Array, l1NumUsed * 2);

                }

            }

        }

        return true;
    }

    /**
     * check if list contains a match
     *
     * @param item the thing we are looking for.
     * @return true if the item is already in the data structure
     */
    public boolean contains(E item) {

        // check if the item is in the data structure by finding
        // the first matching entry
        ListLoc loc = findFront(item);

        L2Array l2Array = (L2Array) l1Array[loc.level1Index];

        return loc.level2Index < l2Array.numUsed
                && comp.compare(l2Array.items[loc.level2Index], item) == 0;

    }

    /**
     * copy the contents of the RaggedArrayList into the given array
     *
     * @param a - an array of the actual type and of the correct size
     * @return the filled in array
     */
    public E[] toArray(E[] a) {

        if (a.length != size) {

            throw new IllegalArgumentException("Array size does not match the size of the RaggedArrayList");

        }

        Iterator<E> it = iterator();
        int i = 0;

        while (it.hasNext()) {
            a[i] = it.next();
            i++;
        }

        return a;
    }

    /**
     * returns a new independent RaggedArrayList whose elements range from
     * fromElemnt, inclusive, to toElement, exclusive. The original list is
     * unaffected findStart and findEnd will be useful here
     *
     * @param fromElement the starting element
     * @param toElement the element after the last element we actually want
     * @return the sublist
     */
    public RaggedArrayList<E> subList(E fromElement, E toElement) {

        RaggedArrayList<E> result = new RaggedArrayList<E>(comp);

        // check if fromElement is greater than or equal to
        //  toElement, if it is we return an empty list
        if (comp.compare(fromElement, toElement) >= 0) {
            return result;
        }

        ListLoc start = findFront(fromElement);
        ListLoc end = findFront(toElement);
        ListLoc loc = start;

        while (loc.level1Index < end.level1Index
                || (loc.level1Index == end.level1Index
                && loc.level2Index < end.level2Index)) {
            L2Array l2Array = (L2Array) l1Array[loc.level1Index];
            result.add(l2Array.items[loc.level2Index]);
            loc.moveToNext();

        }

        return result;
    }

    /**
     * returns an iterator for this list this method just creates an instance of
     * the inner Itr() class (DONE)
     *
     * @return an iterator
     */
    public Iterator<E> iterator() {
        return new Itr();
    }

    /**
     * Iterator is just a list loc. It starts at (0,0) and finishes with index2
     * 1 past the last item in the last block
     */
    private class Itr implements Iterator<E> {

        private ListLoc loc;

        /*
         * create iterator at start of list
         * (DONE)
         */
        Itr() {
            loc = new ListLoc(0, 0);
        }

        /**
         * check to see if there are more items
         */
        public boolean hasNext() {
            return loc.level1Index < l1NumUsed
                    && loc.level2Index
                    < ((L2Array) l1Array[loc.level1Index]).numUsed;
        }

        /**
         * return item and move to next throws NoSuchElementException if off end
         * of list. An exception is thrown here because calling next() without
         * calling hasNext() shows a certain level or stupidity on the part of
         * the programmer, so it can blow up. They deserve it.
         */
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            E item = ((L2Array) l1Array[loc.level1Index]).items[loc.level2Index];
            loc.moveToNext();

            return item;
        }

        /**
         * Remove is not implemented. Just use this code. (DONE)
         */
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /**
     * Written by Bob Booth as part of the testing harness for Project Part 5,
     * this stats method allows any RaggedArrayList object to print its own
     * statistics. You must remember to reset the Comparator object's count
     * field before creating a ragged array list. Modified to be a RAL method by
     * Anne Applin
     */
    public void stats() {
        System.out.println("STATS:");
        int size = this.size();
        System.out.println("list size N = " + size);

        // level 1 array
        int l1NumUsed = this.l1NumUsed;
        System.out.println("level 1 array " + l1NumUsed + " of "
                + this.l1Array.length + " used.");

        // level 2 arrays
        int minL2size = Integer.MAX_VALUE, maxL2size = 0;
        for (int i1 = 0; i1 < this.l1NumUsed; i1++) {
            RaggedArrayList<Song>.L2Array l2array
                    = (RaggedArrayList<Song>.L2Array) (this.l1Array[i1]);
            minL2size = Math.min(minL2size, l2array.numUsed);
            maxL2size = Math.max(maxL2size, l2array.numUsed);
        }
        System.out.printf("level 2 array sizes: min = %d used, avg = %.1f "
                + "used, max = %d used.%n%n",
                minL2size,
                (double) size / l1NumUsed, maxL2size);
    }
}
