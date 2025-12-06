public class Greeter {
    private String prefix;

    public Greeter() {
        this.prefix = "Hello";
    }

    public Greeter(String prefix) {
        this.prefix = prefix;
    }

    public String greet(String name) {
        return prefix + ", " + name + "!";
    }

    public void greetPrint(String name) {
        System.out.println(greet(name));
    }
}
