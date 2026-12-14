
class EmpatyQueueExaption extends RuntimeException{
    public EmpatyQueueExaption(){
        super("Queue Is Empty");
    }
}
public class Queue <E> {
     Node Front;
     Node Rear;
     int Size;

     Queue(){
         Front=null;
         Rear=null;
         Size=0;
     }

    class Node{
        E data;
        Node next;

        Node(E data){
            this.data=data;
            this.next=null;
        }
    }
    public void Add(E data){
        Node NQ=new Node(data);

        if (Cheekid()){
            Front=NQ;

        }else {
           Rear.next=NQ;
        }
        Rear=NQ;
        Size++;
    }

    public E dequeue() throws EmpatyQueueExaption {
        if (Cheekid()){
            throw new EmpatyQueueExaption();
        }
        E data=(E) Front.data;
        Front=Front.next;

        Size--;
        if (Cheekid()){
            Rear=null;
        }
        return data;
    }
    public E First() throws EmpatyQueueExaption{
        if (Cheekid()){
           throw new EmpatyQueueExaption();
        }
        return(E) Front.data;
    }
    Boolean Cheekid(){
        return Size==0;
    }
    public int Size(){
        return Size;
    }
    public void displayAll() throws EmpatyQueueExaption{
        if (Cheekid()){
            throw new EmpatyQueueExaption();

        }
        Node current=Front;

        while (current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
