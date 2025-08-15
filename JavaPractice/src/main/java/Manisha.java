public class Manisha {
    public static void main(String[] args)
    {
        Bicycle bi=new Bicycle();
        bi.changeGear(1);
        bi.speedUp(4);
        bi.applyBrakes(3);

        System.out.println("Bicycle present state: ");
        bi.printStates();

        Bike bike=new Bike();
        bike.changeGear(1);
        bike.speedUp(7);
        bike.applyBrakes(2);

        System.out.println("Bike present state: ");
        bike.printStates();
    }
}
