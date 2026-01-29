package com.example.autowired.byconstructor;

public class Car {

    private Specifications specifications;

//    public void setSpecifications(Specifications specifications) {
//        this.specifications = specifications;
//    }


    public Car(Specifications specifications) {
        this.specifications = specifications;
    }

    public void displayDetails() {

        System.out.println(specifications.toString());
    }

}
