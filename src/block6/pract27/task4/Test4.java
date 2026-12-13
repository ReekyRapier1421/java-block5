package block6.pract27.task4;

import java.util.List;
import java.util.PriorityQueue;

public class Test4 {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue=new PriorityQueue<>(List.of(8, 2, 6, 9, 4, 10, 3, 5, 1, 7));
        for (int i=0; i<3; i++) {
            System.out.println(queue.remove());
        }
    }
}
