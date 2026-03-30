import java.util.ArrayList;
import java.util.List;

public class Library {
    private String name;
    private String address;
    private int foundedYear;
    private List<Department> departments = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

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
    public List<Department> getDepartments() {
        return departments;
    }

    public void addReader(Reader reader) {
        readers.add(reader);
        System.out.println("Читача \"" + reader + "\" додано до бібліотеки");
    }

    public void removeReader(Reader reader) {
        readers.remove(reader);
        System.out.println("Читача \"" + reader + "\" видалено з бібліотеки");
    }

    public List<Reader> getReaders() {
        return readers;
    }

    @Override
    public String toString() {
        return "Бібліотека \"" + name + "\", адреса: " + address + ", заснована: " + foundedYear;
    }
}