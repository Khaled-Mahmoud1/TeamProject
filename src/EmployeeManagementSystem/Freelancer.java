package EmployeeManagementSystem;

class Freelancer extends Employee {

    private final int projects;
    private final double ratePerProject;

    public Freelancer(int id, String name, int projects, double ratePerProject) {
        super(id, name, 0);

        if (projects < 0 || ratePerProject < 0) {
            throw new IllegalArgumentException("Invalid freelancer data");
        }

        this.projects = projects;
        this.ratePerProject = ratePerProject;
    }

    public int getProjects() {
        return projects;
    }

    public double getRatePerProject() {
        return ratePerProject;
    }

    @Override
    public double calculateSalary() {
        return projects * ratePerProject;
    }

    @Override
    public String toString() {
        return "Freelancer {" +
                "ID=" + getId() +
                ", Name='" + getName() + '\'' +
                ", Projects=" + projects +
                ", RatePerProject=" + ratePerProject +
                ", Salary=" + calculateSalary() +
                '}';
    }

}


