class A extends B{
    public static void main(String[] args){
        B b=new A();
        b.Vehicle="car";
        b.speed=100;
        System.out.println(b.getSpeed());
        System.out.println(b.getVehicle());
        b.move();
    }
}
