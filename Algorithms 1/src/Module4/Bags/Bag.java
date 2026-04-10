//package Module4.Bags;
//
//import Module4.Stacks.GenericLLStacks;
//
//import java.util.Iterator;
//
//public class Bag<T> implements Iterable<T> {
//    int size;
//    private class Bags{
//        T item;
//
//        public Bags(T item) {
//            this.item = item;
//        }
//    }
//    T first;
//    T last;
//
//    public Iterator<T> iterator() {
//        return new ListIterable();
//    }
//    private class ListIterable implements Iterator<T>{
//        private Bags temp = (Bags)first;
//        public boolean hasNext() {
//            return temp != null;
//        }
//
//        public T next() {
//            T item = first.item;
//            temp = temp.next;
//            return item;
//        }
//    }
//
//    void add(T item){
//        Bags bag = new Bags(item);
//        bag.item = item;
//        size++;
//    }
//
//}
