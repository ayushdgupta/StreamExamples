public class Employee {

    private String name;
    private String department;
    private Long salary;
    private Long empId;

    public Employee() {
        // default
    }

    public Employee(String name, String department, Long salary, Long empId) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    @Override
    public String toString() {
        return "{" +
                "\"name\" : \"" + name + "\", " +
                "\"department\" : \"" + department + "\"" +
                ", salary=" + salary +
                ", empId=" + empId +
                '}';
    }
}
