//elliott hansen
/**
Partially stubbed implementation of a singly linked list,
prepped to begin transformation to a doubly linked list
@author Dr. Christopher Summa, University of New Orleans
@version 1.5.0
*/
public class MyDoublyLinkedList<AnyType> {
// instance variables
private Node myFirstNode;
private Node myLastNode;
private int size;
// constructor
public MyDoublyLinkedList() {
this.myFirstNode = null;
this.myLastNode = null;
this.size = 0;
}
// returns the number of elements the ArrayList has in it
// this is going to be O(1) constant time
public int size() {
return this.size;
}
// returns the element at a particular index
// because we have no choice but to start at the myFirstNode
// and, while walking through linkages, keep track of how
// many we have traversed, and stopping at index this is
// going to cost us O(N) every time we invoke it!!!
// NO BUENO!!!

//this should make it so that T worst will be O(N/2) 
public AnyType get(int index) 
{
    if (index < 0 || index >= size)
        throw new IndexOutOfBoundsException();
    Node current;
    if (index < size / 2) {
        current = myFirstNode;
        for (int i = 0; i < index; i++) {
            current = current.getNextNode();
        }
    } 
    else 
    {
        current = myLastNode;
        for (int i = size - 1; i > index; i--) {
            current = current.getPreviousNode();
        }
    }
    return current.getData();
}

// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
public void add(AnyType element) {
Node theNodeToAdd = new Node(element);
if (this.size == 0) {
this.myFirstNode = theNodeToAdd;
this.myLastNode = theNodeToAdd;
size++;
return;
}
// If we keep around a myLastNode reference,
// we go from O(N) for EVERY ADDITION to O(1)
// AS LONG AS WE KEEP myLastNode UP TO DATE ALWAYS
// link the new node into the list (double links)
Node oldLast = myLastNode;
oldLast.setNextNode(theNodeToAdd);
theNodeToAdd.setPreviousNode(oldLast);
myLastNode = theNodeToAdd;
size++;
}
// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
// did the same here as i did for get method
public void add(int index, AnyType element) {
    if (index < 0 || index > size) throw new IndexOutOfBoundsException();
    Node newNode = new Node(element);
    if (size == 0) {
        myFirstNode = newNode;
        myLastNode = newNode;
    } else if (index == 0) {
        newNode.itsNextNode = myFirstNode;
        myFirstNode.itsPreviousNode = newNode;
        myFirstNode = newNode;
    } else if (index == size) {
        myLastNode.itsNextNode = newNode;
        newNode.itsPreviousNode = myLastNode;
        myLastNode = newNode;
    } else {
        Node newNext; 
        if (index < (size >> 1)) {
            newNext = myFirstNode;
            for (int i = 0; i < index; i++) {
                newNext = newNext.itsNextNode;
            }
        } else {
            newNext = myLastNode;
            for (int i = size - 1; i > index; i--) {
                newNext = newNext.itsPreviousNode;
            }
        }
        Node newPrevious = newNext.itsPreviousNode;
        newPrevious.itsNextNode = newNode;
        newNode.itsPreviousNode = newPrevious;
        newNode.itsNextNode = newNext;
        newNext.itsPreviousNode = newNode;
    }
    size++;
}
// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
public AnyType remove(int index) {
    if (index < 0 || index >= size)
        throw new IndexOutOfBoundsException();
    Node nodeToRemove;
    if (index < (size >> 1)) {
        nodeToRemove = myFirstNode;
        for (int i = 0; i < index; i++)
            nodeToRemove = nodeToRemove.itsNextNode;
    } else {
        nodeToRemove = myLastNode;
        for (int i = size - 1; i > index; i--)
            nodeToRemove = nodeToRemove.itsPreviousNode;
    }
    Node newPrev = nodeToRemove.itsPreviousNode;
    Node newNext = nodeToRemove.itsNextNode;
    if (newPrev != null)
        newPrev.itsNextNode = newNext;
    else
        myFirstNode = newNext;
    if (newNext != null)
        newNext.itsPreviousNode = newPrev;
    else
        myLastNode = newPrev;
    size--;
    return nodeToRemove.element;
}
public MyListIterator iterator() {
return new MyListIterator();
}
// THESE WILL NEED TO BE IMPLEMENTED FOR DOUBLY LINKED LIST

// returns true if element is in the list, false otherwise
public boolean contains(AnyType element) {
    Node current = myFirstNode;
    while (current != null) {
        AnyType data = current.getData();
        if (data == null) {
            if (element == null) return true;
        } else {
            if (data.equals(element)) return true;
        }
        current = current.getNextNode();
    }
    return false;
}

// returns the index of the element if it is in the list, -1 if not found
public int indexOf(AnyType element) {
    Node current = myFirstNode;
    int index = 0;
    while (current != null) {
        AnyType data = current.getData();
        if (data == null) {
            if (element == null) return index;
        } else {
            if (data.equals(element)) return index;
        }
        current = current.getNextNode();
        index++;
    }
    return -1;
}
// returns a MyIterator at the location of the element if it is in the list
// if the element is not found returns the null reference
public MyListIterator iteratorAt(AnyType element) {
    Node current = this.myFirstNode;
    while (current != null) {
        if (current.element == null) {
            if (element == null) {
                MyListIterator thisMustbeThePlace = new MyListIterator();
                thisMustbeThePlace.nextNode = current;
                return thisMustbeThePlace;
            }
        } else {
            if (current.element.equals(element)) {
                MyListIterator thisMustbeThePlace = new MyListIterator();
                thisMustbeThePlace.nextNode = current;
                return thisMustbeThePlace;
            }
        }
        current = current.itsNextNode;
    }
    return null;
}

// destructively overwrites the element in the Node that
// represents a particular index in the linked list

public void set(int index, AnyType element) 
{
    if (index < 0 || index > size - 1) 
    {
        throw new IndexOutOfBoundsException();
    }
    Node current = myFirstNode;
    int counter = 0;
    while (counter < index) 
    {
        current = current.getNextNode();
        counter++;
    }
    current.setData(element);
}

public String toString() {
String returnVal = "";
Node current = this.myFirstNode;
if (size != 0 ) {
while (current != null ) {
AnyType d = current.getData();
returnVal += (d == null) ? "null" : d.toString();
returnVal += "\n";
current = current.getNextNode();
}
}
return returnVal;
} // end toString
// public inner class - it has meaning outside of the MyArrayList class
// ListIterator-like behaviour for the doubly-linked list
public class MyListIterator {
    private Node nextNode;

    public MyListIterator() {
        nextNode = myFirstNode;
    }

    public boolean hasNext() {
        return nextNode != null;
    }

    public AnyType next() {
        if (nextNode == null) {
            throw new java.util.NoSuchElementException();
        }
        AnyType data = nextNode.getData();
        nextNode = nextNode.getNextNode();
        return data;
    }

    public boolean hasPrevious() {
        if (nextNode == null) return myLastNode != null;
        return nextNode.getPreviousNode() != null;
    }

    public AnyType previous() {
        Node prev;
        if (nextNode == null) {
            prev = myLastNode;
        } else {
            prev = nextNode.getPreviousNode();
        }
        if (prev == null) {
            throw new java.util.NoSuchElementException();
        }
        nextNode = prev;
        return prev.getData();
    }

    public void setToEnd() {
        nextNode = null;
    }

}
private class Node {
// instance variables (obviously needs to be modified)
private AnyType element;
private Node itsNextNode;
private Node itsPreviousNode;
public Node(AnyType element) {
this.element = element;
this.itsNextNode = null;
this.itsPreviousNode = null;
}
public Node getNextNode() 
    {
        return this.itsNextNode;
    }

public Node getPreviousNode() 
    {
        return this.itsPreviousNode;
    }

public AnyType getData() 
    {
        return this.element;
    }
public void setData(AnyType element) {
this.element = element;
}
public void setNextNode(Node next) 
    {
        this.itsNextNode = next;
    }

public void setPreviousNode(Node previous) 
    {
        this.itsPreviousNode = previous;
    }


} // end class Node
} // end class MyDoubleLinkedList