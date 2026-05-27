package JavaBasics;

public class helloWorld {
    public helloWorld(){
        System.out.println("""
                Hello, you have called a constructor.""");
    }
    public void printHelloWorld(){
        System.out.println("Hello, Welcome to IntelliJ Idea...!");
    }
    public static void main(String[] args){
        helloWorld caller = new helloWorld();
        caller.printHelloWorld();
    }
}
