package car.example.constrctor.injection;

public class Car {

    private Specifications specifications;

    public Car(Specifications specifications) {
        this.specifications = specifications;
    }

    public void displayDetails() {

        System.out.println(specifications.toString());
    }

}
