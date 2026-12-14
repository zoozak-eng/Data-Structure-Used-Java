
public class AssigmntQueueORD {
      int OrderId;
      String CoustName;
      String Food;
      int Quantity;
      double Price;

      AssigmntQueueORD(int id, String Name, String food, int quantity, double price){
          this.OrderId=id;
          this.CoustName=Name;
          this.Food=food;
          this.Quantity=quantity;
          this.Price=price;
      }
    @Override
     public String toString(){
         return "OrderID:"+OrderId+
                 "\nCoustmer Name:"+CoustName+
                 "\nFood:"+Food+
                 "\nQuantity:"+Quantity+
                 "\nPrice:"+Price;
    }

}

