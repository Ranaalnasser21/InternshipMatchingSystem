public abstract class Person {
    private String name;
    private String kkuId;

    public Person(String name, String kkuId) {
        this.name = name;
        this.kkuId = kkuId;
    }

    public String getName() {
        return name;
    }

    public String getKkuId() {
        return kkuId;
    }

    public abstract void display();
}