package CaseStudy5_Hospital;

import java.util.*;
import java.lang.annotation.*;

record Group(List<Facility> children) implements Facility {
    public int count(){return children.stream().mapToInt(Facility::count).sum();}
}
