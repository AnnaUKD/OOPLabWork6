import java.util.ArrayList;
import java.util.List;

public class Library {
    private String name;
    private String address;
    private int foundedYear;
    private List<Department> departments = new ArrayList<>();

    public Library(String name, String address, int foundedYear) {
        this.name = name;
        this.address = address;
        this.foundedYear = foundedYear;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Department> getDepartments() { return departments; }

    @Override
    public String toString() {
        return "Бібліотека \"" + name + "\", адреса: " + address + ", заснована: " + foundedYear;
    }
}