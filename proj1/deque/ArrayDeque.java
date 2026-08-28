package deque;

public class ArrayDeque {
    private T[] items;      // 存储元素的数组
    private int size;        // 当前元素数量
    private int nextFirst;   // 第一个元素的位置
    private int nextLast;    // 最后一个元素的下一个位置

    public ArrayDeque() {
        items = (T[]) new Object[8];  // 初始大小 8
        size = 0;
        nextFirst = 4;    // 放在中间，方便两边扩展
        nextLast = 5;
    }
}
