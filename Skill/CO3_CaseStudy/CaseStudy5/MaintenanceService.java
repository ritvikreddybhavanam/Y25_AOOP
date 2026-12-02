package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

@DomainService class MaintenanceService {
    private final AlertPort alerts;
    MaintenanceService(AlertPort a){alerts=a;}
    void request(Equipment e){e.maintenance();alerts.send("Maintenance");}
}
