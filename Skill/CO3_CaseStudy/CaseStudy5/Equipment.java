package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

class Equipment {
    boolean available=true;
    void maintenance(){
        if(!available) throw new IllegalStateException();
        available=false;
    }
}
