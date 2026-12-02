public class test1 {
    public static void main(String[] args) {
        Dog<Integer> d = new Dog<>(123, 234);
        d.Fuck(213);
    }
}
class Dog<E>{
    E name;
    E age;

    public Dog(E name, E age) {
        this.name = name;
        this.age = age;
    }

    public void Fuck(E a) {
        System.out.println("FUCK " + a);
    }

}
