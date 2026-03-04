public class Car {
    private String model;
    private int miles;
    public Car (String model, int miles){
        this.model = model;
        this.miles = miles;
    }

    @Override
    public String toString() {
        return model+" "+miles+"mi";
    }
    public static void main(String[] args){
        Car car1 = new Car("Durango", 23000);
        System.out.println(car1);
    }
}
