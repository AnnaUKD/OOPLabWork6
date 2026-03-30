public class Employee extends Reader {
    public Employee(String name) {
        super(name);
    }

    @Override
    public int getMaxBooks() {
        return 3;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }
}