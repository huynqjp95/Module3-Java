package Session9.exercise2.ra.entity;

public class Dog extends Pet{

    public Dog (){
        super(); //không cần viết củng được java tự chèn super() ở trong {}
    };
    public Dog (String petId, String petName, int petAge) {
        super(petId,petName,petAge);
    }

    @Override
    public void speak() {
        System.out.println("Woof woof");
    }
}
