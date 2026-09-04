package deque;

import java.util.Comparator;

public class MaxArrayDeque<T> extends ArrayDeque<T> {

    private Comparator<T> comp;


    public MaxArrayDeque() {
        super();

    }

    public MaxArrayDeque(Comparator<T> c) {
        super();
        this.comp = c;

    }
    public T max(Comparator<T> c){
        if(this.isEmpty()){
            return null;
        }
        T maxItem = this.get(0);
        for(int i = 1;i<this.size();i++){
            T curr = this.get(i);
            if (c.compare(curr, maxItem) > 0){
                maxItem = curr;
            }
        }
        return maxItem;
    }
    public T max() {
        return max(this.comp);
    }

    public static void main(String[] args) {
        Comparator<Integer> c = (a, b) -> a - b;

        MaxArrayDeque<Integer> d = new MaxArrayDeque<>(c);
        d.addLast(5);
        d.addLast(100);
        d.addLast(42);

        System.out.println(d.max());       // 期望 100
        System.out.println(d.max(c));      // 期望 100

        Comparator<Integer> byOnes = (a, b) -> (a % 10) - (b % 10);
        System.out.println(d.max(byOnes)); // 期望 42
    }
}