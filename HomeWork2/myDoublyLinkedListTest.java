import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class myDoublyLinkedListTest {

    private MyDoublyLinkedList<String> list;

    @BeforeEach
    void setUp() {
        list = new MyDoublyLinkedList<>();
    }

    @Test
    void testEmptyListBehavior() {
        assertEquals(0, list.size(), "empty list should have size 0");
        assertFalse(list.contains("X"), "empty list contains(...) should be false");
        assertEquals(-1, list.indexOf("X"), "empty list indexOf(...) should be -1");
        assertNull(list.iteratorAt("X"), "iteratorAt on empty should return null");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(0, "fail"));
    }

    @Test
    void testAddGetSize() 
    {
        list.add("Dawn");
        list.add("Day");
        list.add("Dusk");
    assertEquals(3, list.size());
    assertEquals("Dawn", list.get(0));
    assertEquals("Day", list.get(1));
    assertEquals("Dusk", list.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
    }

    @Test
    void testAddAtIndex() {
        list.add(0, "Hari Seldon");
        list.add(1, "Gaal Dornick");
        list.add(1, "Hober");
        list.add(3, "Constant");
    assertEquals(4, list.size());
    assertEquals("Hari Seldon",  list.get(0));
    assertEquals("Hober", list.get(1));
    assertEquals("Gaal Dornick",  list.get(2));
    assertEquals("Constant", list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "fail"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(5, "fail"));
    }

    @Test
    void testRemove() {
        list.add("Trantor");
        list.add("Terminus");
        list.add("Kalgan");
        list.add("Helicon");
        assertEquals("Trantor", list.remove(0));
        assertEquals(3, list.size());
        assertEquals("Terminus", list.get(0));
        assertEquals("Helicon", list.remove(list.size() - 1));
        assertEquals(2, list.size());
        assertEquals("Kalgan", list.get(list.size() - 1));
        assertEquals("Terminus", list.remove(0));
        assertEquals("Kalgan", list.remove(0));
        assertEquals(0, list.size());
        assertTrue(list.contains(null) == false);
    }

    @Test
    void testContainsAndIndexOf() {
        list.add("Beki");
        list.add(null);
        list.add("demerezel");
        assertTrue(list.contains("Beki"));
        assertTrue(list.contains(null));
        assertTrue(list.contains("demerezel"));
        assertFalse(list.contains("darkness"));

        assertEquals(0, list.indexOf("Beki"));
        assertEquals(1, list.indexOf(null));
        assertEquals(2, list.indexOf("demerezel"));
        assertEquals(-1, list.indexOf("darkness"));
    }


    @Test
    void testIteratorForwardAndBackward() {
        list.add("Elliott");
        list.add("Peter");
        list.add("Chris");

        MyDoublyLinkedList<String>.MyListIterator it = list.iterator();
        assertTrue(it.hasNext());
        assertEquals("Elliott", it.next());
        assertTrue(it.hasNext());
        assertEquals("Peter", it.next());
        assertTrue(it.hasNext());
        assertEquals("Chris", it.next());
        assertFalse(it.hasNext());
        assertTrue(it.hasPrevious());
        assertEquals("Chris", it.previous());
        assertTrue(it.hasPrevious());
        assertEquals("Peter", it.previous());
        assertTrue(it.hasPrevious());
        assertEquals("Elliott", it.previous());
        assertFalse(it.hasPrevious());
    }

    @Test
    void testSetToEnd() {
        list.add("spacer");
        list.add("dead guy");
        list.add("Empire");

        MyDoublyLinkedList<String>.MyListIterator it = list.iterator();
        assertEquals("spacer", it.next());
        it.setToEnd();
        assertFalse(it.hasNext());
        assertTrue(it.hasPrevious());
        assertEquals("Empire", it.previous());
    }

    @Test
    void testIteratorAt() {
        list.add("cat");
        list.add("dog");
        list.add("lizard");
        var itAtDog = list.iteratorAt("dog");
        assertNotNull(itAtDog);
        assertTrue(itAtDog.hasNext());
        assertEquals("dog", itAtDog.next());
        assertTrue(itAtDog.hasNext());
        assertEquals("lizard", itAtDog.next());
        assertNull(list.iteratorAt("goblin"));
    }
}