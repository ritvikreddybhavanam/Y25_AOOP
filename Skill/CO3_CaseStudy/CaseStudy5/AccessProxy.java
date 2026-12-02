package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

record AccessProxy(AlertPort next,boolean allowed) implements AlertPort {
    public void send(String text){
        if(!allowed) throw new SecurityException(); next.send(text);
    }
}
