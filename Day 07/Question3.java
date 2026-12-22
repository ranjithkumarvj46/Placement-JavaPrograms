class Examination {
    double calculateResult() {
        return 0.0;
    }
}

class TheoryExamination extends Examination {
    double written = 80;
    double internal = 90;

    @Override
    double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }
}

class PracticalExamination extends Examination {
    double practical = 85;
    double viva = 90;

    @Override
    double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExamination extends Examination {
    double project = 90;
    double presentation = 80;

    @Override
    double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

// Separate classes demonstrate static method hiding.
class StaticExamBase {
    static void showType() {
        System.out.println("Static method in base class");
    }
}

class StaticExamChild extends StaticExamBase {
    static void showType() {
        System.out.println("Static method in child class");
    }
}

public class Question3 {
    public static void main(String[] args) {
        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            System.out.println("Result: " + e.calculateResult());
        }

        System.out.println("\nStatic method hiding demonstration:");
        StaticExamBase reference = new StaticExamChild();
        reference.showType(); // Base version: static methods are selected by reference type.
        StaticExamChild.showType();

        // A final instance method cannot be overridden in a child class.
        // Constructors are not inherited and therefore cannot be overridden.
    }
}

/*
ANSWERS:
1. Examination e = new TheoryExamination(); calls TheoryExamination's
   calculateResult() because overridden instance methods use runtime dispatch.
2. Static methods are hidden, not overridden. The reference type determines
   which static method call is selected.
3. A final method cannot be overridden.
4. Constructors cannot be overridden.
5. For overridden instance methods, actual object type selects the method.
   The reference type still controls which members are accessible at compile time.
*/
