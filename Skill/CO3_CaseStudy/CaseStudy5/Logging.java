package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

record Logging(AlertPort next) implements AlertPort {
    public void send(String text){
        System.out.println("Audit"); next.send(text);
    }
}
