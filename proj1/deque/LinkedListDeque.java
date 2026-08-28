package deque;

import java.util.Iterator;

public class LinkedListDeque<T> implements Iterable<T> {
    private class Node{
        T item;
        Node next;
        Node pre;
        Node(T item){
            this.item=item;
            this.pre=null;
            this.next=null;
        }
    }
    private Node head;
    private int size;
    public LinkedListDeque(){
        head = new Node(null);
        head.next=head;
        head.pre=head;
        size=0;
    }
    public void addFirst(T item){
        Node newNode = new Node(item);
        newNode.next=head.next;
        newNode.pre=head;
        head.next.pre=newNode;
        head.next=newNode;
        size++;
    }
    public void addLast(T item){
        Node newNode = new Node(item);
        newNode.next=head;
        newNode.pre=head.pre;
        head.pre.next=newNode;
        head.pre=newNode;
        size++;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public int size(){
        return size;
    }
    public void printDeque(){
        Node cur=head.next;
        while(cur!=head){
            System.out.print(cur.item + " ");
            cur=cur.next;
        }
        System.out.println();
    }
    public T removeFirst(){
        if(isEmpty()){
            return null;
        }
        Node first = head.next;
        head.next=first.next;
        first.next.pre=head;
        size--;
        return first.item;
    }
    public T removeLast(){
        if(isEmpty()){
            return null;
        }
        Node last = head.pre;
        head.pre=last.pre;
        last.pre.next=head;
        size--;
        return last.item;
    }
    public T get(int index){
        if (index<0||index>=size) {
            return null;
        }
        Node cur=head.next;
        if(index==0){
            return cur.item;
        }
        for(int i =0;i<index;i++){
            cur=cur.next;
        }
        return cur.item;
    }
    public Iterator<T> iterator() {
        return new DequeIterator();
    }

    private class DequeIterator implements Iterator<T> {
        private Node current;

        DequeIterator() {
            current = head.next;  // 从第一个元素开始
        }

        public boolean hasNext() {
            return current != head;  // 没回到 head 说明还有元素
        }

        public T next() {
            T item = current.item;
            current = current.next;  // 移动到下一个
            return item;
        }
    }
    public boolean equals(Object o) {
        if (!(o instanceof LinkedListDeque)) {
            return false;
        }
        LinkedListDeque<T> other = (LinkedListDeque<T>) o;
        if (size != other.size) {
            return false;
        }
        Node cur = head.next;
        Node otherCur = other.head.next;  // ← 获取对方的第一个节点
        while (cur != head) {
            if (!cur.item.equals(otherCur.item)) {  // ← 用 equals() 比较
                return false;
            }
            cur = cur.next;
            otherCur = otherCur.next;
        }
        return true;
    }
    public T getRecursive(int index) {
        return getRecursiveHelper(head.next, index);
    }

    private T getRecursiveHelper(Node node, int index) {
        if (index == 0) {
            return node.item;
        }
        return getRecursiveHelper(node.next, index - 1);  // 传下一个节点，index-1
    }
}
