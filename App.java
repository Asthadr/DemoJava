class Incident {
    String incidentId;
   String applicationName;
    String priority;

    Incident(String incidentId, String applicationName, String priority) {
       this.incidentId = incidentId;    this.applicationName = applicationName;
        this.priority = priority;}

    void displayIncident() {
        System.out.println("Incident ID: " + incidentId);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Priority: " + priority);
    }
}

class ApplicationIncident extends Incident {
    String errorMessage;
    ApplicationIncident(String incidentId, String applicationName,
                        String priority, String errorMessage) {
        super(incidentId, applicationName, priority);
        this.errorMessage = errorMessage;   }

  
   void investigateApplication() {
        System.out.println("Error Name: " + errorMessage);
       System.out.println("Details: Investigating application issue.");
    }
}
class InfrastructureIncident extends Incident {
    String serverName;

    InfrastructureIncident(String incidentId, String applicationName,
                           String priority, String serverName) {
        super(incidentId, applicationName, priority);
        this.serverName = serverName; }

    void investigateServer() {
        System.out.println("Incident Name: Server Issue");
        System.out.println("Details: Investigating server - " + serverName);  }
}

public class App {
    public static void main(String[] args) {
        ApplicationIncident appInc =
                new ApplicationIncident(
                        "INC01",
                        "PaymentApp",
                        "P1",
                        "NullPointerException");

        appInc.displayIncident();
        appInc.investigateApplication();
        System.out.println();

        InfrastructureIncident infraInc =
                new InfrastructureIncident(
                        "INC002",
                        "MonitoringTool",
                        "P2",
                        "Server-01");

        infraInc.displayIncident();
        infraInc.investigateServer();
    }
}
