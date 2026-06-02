public abstract class Differentmethods implements interfaceTest {

    public String modelName;
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int sum = add(5, 10);
        System.out.println("The sum is: " + sum);
        finalMethod();
        staticMethod();
        Encap encap = new Encap();
        encap.setName("John");
        encap.setAge(30);
        System.out.println("Name: " + encap.getName());
        System.out.println("Age: " + encap.getAge());
    }

    public static int add(int a, int b) {
        return a + b;
    }

    // final method

    public static final void finalMethod(){
        System.out.println("This is a final method.");
    }

    public static void staticMethod() {
        System.out.println("This is a static method.");
    }
    


    //In order to use abstract method ,
    //  you need to declare class as abstract class then only you can do it

    public abstract void abstractMethod();
    public void method1() {
            // TODO Auto-generated method stub
            
    }

}

interface interfaceTest {
    void method1();
}

class Encap {

    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
