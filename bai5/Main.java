package bai5;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        Comparator<Patient> priorityComparator = (p1, p2) -> {
            if (p1.severity != p2.severity) {
                return Integer.compare(p1.severity, p2.severity);
            } else {
                return Integer.compare(p1.arrivalTime, p2.arrivalTime);
            }
        };

        Set<Patient> queue = new TreeSet<>(priorityComparator);

        queue.add(new Patient("Bệnh nhân A", 3, 800));
        queue.add(new Patient("Bệnh nhân B", 1, 815));
        queue.add(new Patient("Bệnh nhân C", 1, 805));

        System.out.println("Thứ tự xử lý cấp cứu:");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}