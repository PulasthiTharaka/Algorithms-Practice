package queue;

public class QueueDemo {

    public static void main(String[] args) {

        // Share transactions between two terminals: even IDs and odd IDs
        int[] transactionIds = {101, 102, 103, 104, 105};
        LinearQueue transactions = new LinearQueue(transactionIds.length);
        LinearQueue evenQueue = new LinearQueue(transactionIds.length);
        LinearQueue oddQueue = new LinearQueue(transactionIds.length);

        for (int id : transactionIds) {
            transactions.insert(id);
        }

        while (!transactions.isEmpty()) {
            int id = transactions.remove();
            if (id % 2 == 0) {
                evenQueue.insert(id);
            } else {
                oddQueue.insert(id);
            }
        }

        System.out.println("PC 1");
        while (!evenQueue.isEmpty()) {
            System.out.println("Transaction ID : " + evenQueue.remove());
        }

        System.out.println("PC 2");
        while (!oddQueue.isEmpty()) {
            System.out.println("Transaction ID : " + oddQueue.remove());
        }

        // A circular queue reuses the slots freed at the front
        CircularQueue circular = new CircularQueue(3);
        circular.insert(1);
        circular.insert(2);
        circular.insert(3);
        circular.insert(4);   // rejected: the queue is full
        circular.remove();
        circular.insert(4);   // accepted: wraps around to the first slot

        System.out.println("Circular queue");
        while (!circular.isEmpty()) {
            System.out.println(circular.remove());
        }
    }
}
