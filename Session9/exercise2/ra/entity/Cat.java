package Session9.exercise2.ra.entity;

public class Cat extends Pet{
    public Cat (){
        super();
    }
    public Cat (String petId, String petName, int petAge) {
        super(petId,petName,petAge);
    }

    @Override
    public void speak() {
        System.out.println("Mew mew");
    }
}
