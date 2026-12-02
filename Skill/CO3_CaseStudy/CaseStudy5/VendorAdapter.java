package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

class VendorAdapter implements AlertPort,Infrastructure {
    public void send(String text){System.out.println(text);}
}
