package Session5.exercise2;

public class exercise2 {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello, Java World!");

        System.out.println("Chuỗi ban đầu: "+str);
        System.out.println("Chuỗi sau khi xóa: "+str.delete(5,10));

        String str1 = "World";
        String str2 = "Universe";
        int index = str.indexOf(str1);
        str.replace(index,index+str1.length(),str2);
        System.out.println("Chuỗi sau khi thay thế: "+str);
    }
}
