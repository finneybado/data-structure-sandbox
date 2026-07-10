public class LinkedList<T> {

    //fields
    private Node<T> head;
    private int size;

    // constructor
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Getters and Setters
    public Node<T> getHead() {
        return this.head;
    }

    private void setHead(Node<T> node) {
        this.head = node;
    }

    public int size() {
        return this.size;
    }

    private void incrementSize() {
        this.size++;
    }

    private void decrementSize() {
        this.size--;
    }

    // main interface
    public void insertNode(T data, int index) {
        if (index == 0) {
            if (getHead() == null) {
                this.setHead(new Node<>(data));
            }
            Node<T> temp = new Node<>(data);
            temp.setNext(head.getNext());
            setHead(temp);

            incrementSize();
        } else if (index < 0 || index >= this.size()) {
            System.out.println(">> invalid index : out of bounds ");
        } else {
            Node<T> firstTracker = getHead();
            Node<T> secondTracker = firstTracker.getNext();

            for (int i = 0; i < index; i++) {
                firstTracker = secondTracker;
                secondTracker = secondTracker.getNext();
            }

            if (secondTracker == null) {
                firstTracker.setNext(new Node(data));
            } else {
                firstTracker.setNext(new Node(data));
                firstTracker.getNext().setNext(secondTracker);
            }

            incrementSize();
        }
    }

    public void addNode(T data) {
        Node<T> tracker = getHead();

        if (tracker == null) {
            setHead(new Node(data));
        } else {
            while (tracker.getNext() != null) {
                tracker = tracker.getNext();
            }

            tracker.setNext(new Node(data));
            incrementSize();
        }
    }

    public T getNode(int index) {
        if (index < 0 || index >= size()) {
            System.out.println(">>invalid index : out of bounds");
            return null;
        } else {
            if (index == 0) {
                return getHead().getData();
            } else {
                Node<T> tracker = getHead();
                for (int i = 0; i < index; i++) {
                    tracker = tracker.getNext();
                }

                return tracker.getData();
            }
        }
    }

    public void setNode(T data, int index) {
        if (index < 0 || index >= size()) {
            System.out.println(">>invalid index : out of bounds");
        } else {
            if (index == 0) {
                Node<T> temp = getHead();
                temp.setData(data);
            } else {
                Node<T> tracker = getHead();
                for (int i = 0; i < index; i++) {
                    tracker = tracker.getNext();
                }

                tracker.setData(data);
            }
        }
    }

    public T removeNode(int index) {
        if (index >= 0 && size() > index) {
            Node<T> firstTracker = null;
            if (index == 0) {
                firstTracker = getHead();
                setHead(firstTracker.getNext());
                return firstTracker.getData();
            } else {
                Node<T> secondTracker = null;
                firstTracker = getHead();

                for (int i = 1; i < index + 1; i++) {
                    secondTracker = firstTracker;
                    firstTracker = firstTracker.getNext();
                }
                if (firstTracker.getNext() == null) {
                    secondTracker.setNext(null);
                    return firstTracker.getData();
                } else {
                    secondTracker.setNext(firstTracker.getNext());
                    firstTracker.setNext(null);
                    return firstTracker.getData();
                }
            }
        } else {
            System.out.println(">>invalid index : out of bounds");
            return null;
        }
    }

    public void display() {
        // [1]->(2)->(3)
        if (size() == 0) {
            System.out.println("[NIL]");
        } else if (size() == 1) {
            System.out.println("[" + head.getData().toString() + "]");
        } else {
            Node<T> tracker = head;
            System.out.print("[" + tracker.getData().toString() + "]");
            for (int i = 1; i < size(); i++) {
                tracker = tracker.getNext();
                System.out.print("->(" + tracker.getData().toString() + ")");
            }
        }
    }
}
