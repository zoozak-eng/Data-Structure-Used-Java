
public class MainQueue {
    static void main(String[] args) {
        AssigmntQueueORD[]orders={
                new AssigmntQueueORD(1001,"Zamzam Abdi","Pizza",2,50),
                new AssigmntQueueORD(1002,"Ahmed Mohamed","Pasta",1,20),
                new AssigmntQueueORD(1003,"Amina Abdi","Rice",3,60),
                new AssigmntQueueORD(1004,"Samiro Ahmed","Prost",2,40),
                new AssigmntQueueORD(1005,"Ali Amiin","Frice",2,10.5),
                new AssigmntQueueORD(1006,"Aisha abdulahi","Sandawich",3,15.5)
        };
        Queue<AssigmntQueueORD> linkedque=new Queue<>();

        //Ku Shuida Orderada oo Dhan in Queue
        for (int i=0;i<orders.length;i++){
            linkedque.Add(orders[i]);
        }
        System.out.println("All Orders:");
        linkedque.displayAll();
        System.out.println("");
        System.out.println("First Order:");
        System.out.println(linkedque.First());
        System.out.println("");
        System.out.println("Remove First order:");
        System.out.println(linkedque.dequeue());
        System.out.println("");
        System.out.println("Remaining Order:");
        linkedque.displayAll();
        System.out.println("");
        System.out.println("Pinding Orders:");
        System.out.println(linkedque.Size());


    }
}
