package app;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.TreeSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
    
            Builder builder = new Builder();
            Executor executor = new Executor();

            ArrayList<Integer> arrayList = new ArrayList<>();
            LinkedList<Integer> linkedList = new LinkedList<>();

            builder.fillList(arrayList,500000);
            builder.fillList(linkedList, 500000);

            // O(1)
            executor.getIndex(arrayList, 250000);
            // O(n)
            executor.getIndex(linkedList,250000);


            // in the arraylist it takes O(1) to find the index, but O(n) to shift the elements to make room for the new element, so overall O(n)
            //O(n)
            executor.add(arrayList,99,250000);
            // in the linkedlist it takes O(n) to walk to the node, but O(1) to insert and make the new pointers, so overall O(n)
            // O(n)
            executor.add(linkedList,99,250000);
            
            
            //O(n)
            executor.remove(arrayList, 250000);
            //O(n)
            executor.remove(linkedList, 250000);

            // each addFirst shifts all n elements: 10000 x O(n)
            executor.addToFrontLoop(arrayList);
            // each addFirst just links a new head node: 10000 x O(1)
            executor.addToFrontLoop(linkedList);

            //sidenote: adding to the end of an ArrayList is O(1) amortized 
            // adding to a LinkedList is just O(1) since the size of the List will never have to expanded with more then 1.

//-----------------------------------------------------------------

            ArrayList<Integer> arrayList2 = new ArrayList<>();
            HashSet<Integer> hashSet = new HashSet<>();

            builder.fillList(arrayList2, 500000);
            builder.fillSet(hashSet, 500000);

            // O(n) This is best case, it will function like a O(1) since its the first ellement
            executor.contains(arrayList2,0);
            // Always O(1)
            executor.contains(hashSet,0);

            // O(n) This is worst case, it will function like a O(n) since its the last ellement
            executor.contains(arrayList2,499999);
            // Always O(1)
            executor.contains(hashSet,499999);

            // missing element are always worst case, so O(n) for the ArrayList
            executor.contains(arrayList2,1499999);
            // Always O(1)
            executor.contains(hashSet,1499999);






        //-----------------------------------------------------------------

        TreeSet<Student> treeSet = new TreeSet<>();
        HashSet<Student> hashSet2 = new HashSet<>();

        builder.fillSetWithStudents(treeSet);
        builder.fillSetWithStudents(hashSet2);

        // O(log n)
        executor.remove(treeSet,new Student("Frederik",1));
        // O(1)
        executor.remove(hashSet2,new Student("Frederik", 1));

        // O(log n)
        executor.add(treeSet, new Student("Mette", 7));
        // O(1)
        executor.add(hashSet2, new Student("Mette", 7));

        // O(log n)
        executor.find(treeSet, new Student("Mette", 7));
        // O(1)
        executor.find(hashSet2, new Student("Mette", 7));

        //-----------------------------------------------------------------

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        ArrayDeque<Integer> arrayDequeQueue = new ArrayDeque<>();
        ArrayDeque<Integer> arrayDequeStack = new ArrayDeque<>();

        builder.fillQueue(priorityQueue, 500000);
        builder.fillQueue(arrayDequeQueue, 500000);
        builder.fillQueue(arrayDequeStack, 500000);

        // O(log n) - new element is sifted up the heap
        executor.offer(priorityQueue, -1);
        // O(1) amortized - put at the tail
        executor.offer(arrayDequeQueue, -1);
        // O(1) amortized - put at the head
        executor.push(arrayDequeStack, -1);

        // O(log n) - last element moved to the root and sifted down
        executor.poll(priorityQueue);
        // O(1) - taken from the head
        executor.poll(arrayDequeQueue);
        // O(1) - taken from the head
        executor.pop(arrayDequeStack);

        // 10000 x O(log n)
        executor.offerLoop(priorityQueue);
        // 10000 x O(1)
        executor.offerLoop(arrayDequeQueue);
        // 10000 x O(1)
        executor.pushLoop(arrayDequeStack);

        // 10000 x O(log n)
        executor.pollLoop(priorityQueue);
        // 10000 x O(1)
        executor.pollLoop(arrayDequeQueue);
        // 10000 x O(1)
        executor.popLoop(arrayDequeStack);
    }
}
