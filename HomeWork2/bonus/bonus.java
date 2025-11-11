package bonus;

//elliott hansen

//adding a node to the front and back as markers makes it to where we no longer need to check for null references
//or if the index is 0 when adding a node

/**
Partially stubbed implementation of a singly linked list,
prepped to begin transformation to a doubly linked list
@author Dr. Christopher Summa, University of New Orleans
@version 1.5.0
*/
public class bonus<AnyType> {
// instance variables
public final Node front;
public final Node back;
public int size;
// constructor
public bonus() {
this.front = new Node(null);
this.back = new Node(null);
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
        current = front.getNextNode();
        for (int i = 0; i < index; i++) {
            current = current.getNextNode();
        }
    } 
    else 
    {
        current = back.getPreviousNode();
        for (int i = size - 1; i > index; i--) {
            current = current.getPreviousNode();
        }
    }
    return current.getData();
}

// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
public void add(AnyType element) {
        Node newNode = new Node(element);
        Node prev = back.getPreviousNode();
        prev.setNextNode(newNode);
        newNode.setPreviousNode(prev);
        newNode.setNextNode(back);
        back.setPreviousNode(newNode);
        size++;
}
// If we keep around a myLastNode reference,
// we go from O(N) for EVERY ADDITION to O(1)
// AS LONG AS WE KEEP myLastNode UP TO DATE ALWAYS
// link the new node into the list (double links)
/*Node oldLast = myLastNode;
oldLast.setNextNode(theNodeToAdd);
theNodeToAdd.setPreviousNode(oldLast);
myLastNode = theNodeToAdd;
size++;
} */ 

//we no longer need this

// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
// did the same here as i did for get method
public void add(int index, AnyType element) {
    if (index < 0 || index > size) throw new IndexOutOfBoundsException();
    Node newNode = new Node(element);
   //if (size == 0) {
    //    myFirstNode = newNode;
    //    myLastNode = newNode;  no longer need to check if size is 0 because front and back nodes
    // if (index == 0) {
     //   newNode.itsNextNode = myFirstNode;
     //   myFirstNode.itsPreviousNode = newNode;
    //    myFirstNode = newNode;
    //} {
        Node next;
        if (index < size / 2) {
            next = front.getNextNode();
            for (int i = 0; i < index; i++)
                next = next.getNextNode();
        } else {
            next = back.getPreviousNode();
            for (int i = size; i > index; i--)
                next = next.getPreviousNode();
        }
        Node prev = next.getPreviousNode();
        prev.setNextNode(newNode);
        newNode.setPreviousNode(prev);
        newNode.setNextNode(next);
        next.setPreviousNode(newNode);
        size++;
}
// THIS WILL NEED TO BE MODIFIED FOR DOUBLY LINKED LIST
public AnyType remove(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        Node toRemove;
        if (index < size / 2) {
            toRemove = front.getNextNode();
            for (int i = 0; i < index; i++)
                toRemove = toRemove.getNextNode();
        } else {
            toRemove = back.getPreviousNode();
            for (int i = size - 1; i > index; i--)
                toRemove = toRemove.getPreviousNode();
        }
        Node prev = toRemove.getPreviousNode();
        Node next = toRemove.getNextNode();
        prev.setNextNode(next);
        next.setPreviousNode(prev);
        size--;
        return toRemove.getData();
    }

public MyListIterator iterator() {
return new MyListIterator();
}
// THESE WILL NEED TO BE IMPLEMENTED FOR DOUBLY LINKED LIST

// returns true if element is in the list, false otherwise
public boolean contains(AnyType element) {
    Node current = this.front.getNextNode();
    while (current != back) {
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
    Node current = this.front;
    int index = 0;
    while (current != back) {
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
    Node current = this.front.getNextNode();
    while (current != this.back) {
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
    Node current = front;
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
Node current = this.front.getNextNode();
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
        nextNode = bonus.this.front.getNextNode();
    }

    public boolean hasNext() {
        return nextNode != bonus.this.back;
    }

    public AnyType next() {
        if (nextNode == bonus.this.back) {
            throw new java.util.NoSuchElementException();
        }
        AnyType data = nextNode.getData();
        nextNode = nextNode.getNextNode();
        return data;
    }

    public boolean hasPrevious() {
        return nextNode.getPreviousNode() != front;
    }

    public AnyType previous() {
        
        if (hasPrevious() == false) {
            throw new java.util.NoSuchElementException();
            
        }
        nextNode = nextNode.getPreviousNode();
        return nextNode.getData();
    }

    public void setToEnd() {
        nextNode = bonus.this.back;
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