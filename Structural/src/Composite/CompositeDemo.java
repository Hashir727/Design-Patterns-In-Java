package Composite;

//Component: Common interface (Employee) for both leaf and composite.
//Leaf: Individual objects (Developer, Manager) that implement the component.
//Composite: Group of components (Team) that can contain both leaf and other composites.
//Client: Works uniformly with leaves and composites.
//Composite Pattern (1 line): Lets you treat individual objects and groups of objects uniformly in a tree structure.
//When to use: Use it when you have hierarchical/tree structures and want clients to treat single objects and composites the same way.
public class CompositeDemo {
    public static void main(String[] args) {
        Developer dev1 = new Developer("Hashir", "Software Engineer");
        Developer dev2 = new Developer("Hassan", "DevOps Engineer");
        Manager manager = new Manager("Habib", "Project Manager");

        Team devTeam = new Team();
        devTeam.addEmployee(dev1);
        devTeam.addEmployee(dev2);

        Team projectTeam = new Team();
        projectTeam.addEmployee(devTeam);
        projectTeam.addEmployee(manager);

        // Show details of all employees
        projectTeam.showDetails();
    }
}
