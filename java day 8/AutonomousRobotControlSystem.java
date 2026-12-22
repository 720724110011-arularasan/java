abstract class RobotModule {
    private final String moduleId;
    private boolean initialized;

    RobotModule(String moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        initialized = true;
        System.out.println(moduleId + " initialized.");
    }

    abstract void executeOperation();

    void run() {
        if (!initialized) {
            System.out.println("Initialize module " + moduleId + " first.");
            return;
        }
        executeOperation();
    }
}

class NavigationModule extends RobotModule {
    NavigationModule(String id) { super(id); }

    @Override
    void executeOperation() {
        System.out.println("Navigation module: planning and following a route.");
    }
}

class ObjectDetectionModule extends RobotModule {
    ObjectDetectionModule(String id) { super(id); }

    @Override
    void executeOperation() {
        System.out.println("Object detection module: scanning and identifying objects.");
    }
}

class ObstacleAvoidanceModule extends RobotModule {
    ObstacleAvoidanceModule(String id) { super(id); }

    @Override
    void executeOperation() {
        System.out.println("Obstacle avoidance module: detecting obstacles and changing path.");
    }
}

public class AutonomousRobotControlSystem {
    public static void main(String[] args) {
        RobotModule[] modules = {
            new NavigationModule("NAV01"),
            new ObjectDetectionModule("DET02"),
            new ObstacleAvoidanceModule("OBS03")
        };

        for (RobotModule module : modules) {
            module.initialize();
            module.run();
            System.out.println();
        }
    }
}
