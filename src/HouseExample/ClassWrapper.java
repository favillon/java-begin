package HouseExample;

public class ClassWrapper {
    public static void main(String[] args) {
        int num = 30;
        Integer wrappedNum = Integer.valueOf(30);
        System.out.println("-----------------------------");
        System.out.println("number " + wrappedNum);
        System.out.println(wrappedNum); // This will cause a compile-time error
        System.out.println(num);

    }
}
