package Session10.exericse4;

import java.util.ArrayList;

public class AttendanceManager implements Manager<Student>{

    private ArrayList<Student> arrayList;

    public AttendanceManager() {
        arrayList = new ArrayList<>();
    }

    public ArrayList<Student> getArrayList() {
        return arrayList;
    }
    public boolean isEmpty (){
        return this.arrayList.isEmpty();
    }

    @Override
    public void add(Student item) {
        this.arrayList.add(item);
        System.out.println("Add user is successful");
    }

    @Override
    public void update(int index, Student item) {
        if (this.arrayList.isEmpty()) {
            System.out.println("Have no student !");
            return;
        }
        this.arrayList.set(index,item);
        System.out.println("Update is successful");

    }

    @Override
    public void delete(int index) {
        if (index<0 || index>= this.arrayList.size()){
            System.out.println("Index is not valid ! Delete is failed");
            return;
        }
        this.arrayList.remove(index);
        System.out.println("Delete is successful");

    }

    @Override
    public void display() {
        if (this.arrayList.isEmpty()) {
            System.out.println("Have no student !");
            return;
        }
        for (int i = 0; i < this.arrayList.size(); i++) {
            System.out.println(i+1+". "+this.arrayList.get(i));
        }

    }
}
