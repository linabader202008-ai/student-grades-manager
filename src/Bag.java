public class Bag<T> {
    private Object[] items;
    private int size;
    private int capacity;

    public Bag(int capacity) {
        this.capacity = capacity;
        this.items = new Object[capacity];
        this.size = 0;
    }

    public void add(T item) {
        if (size < capacity) {
            this.items[size] = item;
            size++;
        } else {
            System.out.print("Sorry Bag is Full");
        }
    }

    public boolean contains(T item) {
        return indexOf(item) >= 0;
    }

    public int frequencyOf(T item) {
        int frequency = 0;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                if (java.util.Objects.equals(items[i], item)) {
                    frequency++;
                }
            }
        }
        return frequency;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return this.size;
    }

    public void remove(T item) {
        if (!isEmpty()) {
            int index = indexOf(item);
            if (index == -1) {
                System.out.print("Item not found in the bag");
            } else {
                for (int i = index; i < size - 1; i++) {
                    this.items[i] = this.items[i + 1];
                }
                items[--size] = null;
            }
        } else {
            System.out.print("Bag is empty");
        }
    }

    public int indexOf(T item) {
        for (int i = 0; i < size; i++) {
            if (java.util.Objects.equals(items[i], item)) {
                return i;
            }
        }
        return -1;
    }
}
