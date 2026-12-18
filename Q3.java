class Examination {

    double calculateResult() {
        return 0;
    }
}

class TheoryExamination extends Examination {
    double written = 80;
    double internal = 90;

    @Override
    double calculateResult() {
        return (written * 0.80) + (internal * 0.20);
    }
}

class PracticalExamination extends Examination {
    double practical = 90;
    double viva = 80;

    @Override
    double calculateResult() {
        return (practical * 0.60) + (viva * 0.40);
    }
}

class ProjectExamination extends Examination {
    double project = 85;
    double presentation = 90;

    @Override
    double calculateResult() {
        return (project * 0.70) + (presentation * 0.30);
    }
}

public class Q3 {
    public static void main(String[] args) {

        Examination[] e = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination obj : e) {
            System.out.println("Result: " + obj.calculateResult());
        }
    }
}