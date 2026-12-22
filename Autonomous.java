
abstract class RobotModule {

    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module Initialized");
        System.out.println("Module ID: " + moduleId);
    }

    abstract void performOperation();
}

class Navigation extends RobotModule {

    Navigation(int moduleId) {
        super(moduleId);
    }

    @Override
    void performOperation() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int moduleId) {
        super(moduleId);
    }

    @Override
    void performOperation() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int moduleId) {
        super(moduleId);
    }

    @Override
    void performOperation() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class Autonomous {
    public static void main(String[] args) {

        Navigation n = new Navigation(101);
        ObjectDetection o = new ObjectDetection(102);
        ObstacleAvoidance a = new ObstacleAvoidance(103);

        n.initialize();
        n.performOperation();

        System.out.println();

        o.initialize();
        o.performOperation();

        System.out.println();

        a.initialize();
        a.performOperation();
    }
}
