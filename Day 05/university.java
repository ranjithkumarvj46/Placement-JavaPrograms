
class Institution {
    Institution() {
        System.out.println("Institution created");
    }

    void cleanup() {
        System.out.println("Institution cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College created");
    }

    void cleanup() {
        System.out.println("College cleaned");
        super.cleanup();
    }
}

class Department extends College {
    Department() {
        System.out.println("Department created");
    }

    void cleanup() {
        System.out.println("Department cleaned");
        super.cleanup();
    }
}

public class Main {
    public static void main(String[] args) {
        Department d = new Department();

        System.out.println("\nCleanup:");

        d.cleanup();
        d = null;
    }
}

/*
Build order:
Institution -> College -> Department

Cleanup order:
Department -> College -> Institution

Reason:
Construction starts from the parent class because child classes
depend on parent initialization.

Cleanup happens in reverse order so that the child resources
are cleaned before the parent resources they depend on.

Java does not guarantee automatic destructor execution.
Here cleanup() is explicitly called to demonstrate the order.
*/
