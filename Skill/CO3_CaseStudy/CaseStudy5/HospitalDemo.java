package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

public class HospitalDemo {
    static void verify(Class<?> type){
        if(type.isAnnotationPresent(DomainService.class))
            for(var f:type.getDeclaredFields())
                if(Infrastructure.class.isAssignableFrom(f.getType()))
                    throw new AssertionError("Infrastructure dependency");
    }
    public static void main(String[] args){
        verify(MaintenanceService.class);
        var e=new Equipment();
        new MaintenanceService(new AccessProxy(
            new Logging(new VendorAdapter()),true)).request(e);
        if(e.available) throw new AssertionError();
        System.out.println("Design check passed");
    }
}
