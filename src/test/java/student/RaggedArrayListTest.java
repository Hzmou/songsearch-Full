package student;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import student.RaggedArrayList;

class RaggedArrayListTest {

    private RaggedArrayList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new RaggedArrayList<>(Integer::compareTo);

        list.add(5);
        list.add(1);
        list.add(3);
        list.add(3);
        list.add(7);
    }

    @Test
    void containsFindsExistingAndMissingValues() {
        assertTrue(list.contains(1));
        assertTrue(list.contains(3));
        assertTrue(list.contains(7));
        assertFalse(list.contains(2));
        assertFalse(list.contains(100));
    }

    @Test
    void iteratorReturnsElementsInSortedOrder() {
        Iterator<Integer> iterator = list.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(1, iterator.next());
        assertEquals(3, iterator.next());
        assertEquals(3, iterator.next());
        assertEquals(5, iterator.next());
        assertEquals(7, iterator.next());
        assertFalse(iterator.hasNext());

        assertThrows(
            java.util.NoSuchElementException.class,
            iterator::next
        );
    }

    @Test
    void toArrayCopiesAllElements() {
        Integer[] array = new Integer[list.size()];
        list.toArray(array);

        assertArrayEquals(
            new Integer[]{1, 3, 3, 5, 7},
            array
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> list.toArray(new Integer[0])
        );
    }

    @Test
    void subListUsesInclusiveStartAndExclusiveEnd() {
        RaggedArrayList<Integer> sublist =
            list.subList(3, 7);

        assertArrayEquals(
            new Integer[]{3, 3, 5},
            sublist.toArray(new Integer[sublist.size()])
        );
    }

    @Test
    void subListDoesNotIncludeTheEndElement() {
        RaggedArrayList<Integer> sublist =
            list.subList(1, 5);

        assertArrayEquals(
            new Integer[]{1, 3, 3},
            sublist.toArray(new Integer[sublist.size()])
        );
    }

    @Test
    void subListIsIndependentFromTheOriginalList() {
        RaggedArrayList<Integer> sublist =
            list.subList(3, 7);

        sublist.add(4);

        assertTrue(sublist.contains(4));
        assertFalse(list.contains(4));
    }

    @Test
    void subListReturnsEmptyListForInvalidRange() {
        RaggedArrayList<Integer> sublist =
            list.subList(7, 3);

        assertEquals(0, sublist.size());
    }

    @Test
    void subListHandlesEmptyOriginalList() {
        RaggedArrayList<Integer> empty =
            new RaggedArrayList<>(Integer::compareTo);

        RaggedArrayList<Integer> sublist =
            empty.subList(1, 5);

        assertEquals(0, sublist.size());
    }

    @Test
    void duplicateValuesRemainInCorrectOrder() {
        assertArrayEquals(
            new Integer[]{1, 3, 3, 5, 7},
            list.toArray(new Integer[list.size()])
        );
    }
}