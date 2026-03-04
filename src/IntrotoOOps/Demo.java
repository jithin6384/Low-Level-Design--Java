package IntrotoOOps;

public class Demo {
//    static String device;
//    String brand;
//    int price;
//    String name;
//
//    Demo(String brand, int price, String name){
//        this.brand = brand;
//        this.price = price;
//        this.name = name;
//    }
//
//    public static void show(Demo obj){
//        System.out.println("name : "  + obj.name + " brand :" + obj.brand + " price :" + obj.price );
//    }
   public static void main(String[] args){
//        Demo obj1 = new Demo("Apple", 1200, "smartphone");
//        Demo.device = "Mobile";
//        Demo obj2 = new Demo("SamSung", 1000, "smartphone");
//        Demo.show(obj1);
//        Demo.show(obj2);

          Calc cal = new AdvCalc();
          cal.n1 = 34;
          cal.n2 = 43;

       System.out.println(cal.sum());
    }
}
