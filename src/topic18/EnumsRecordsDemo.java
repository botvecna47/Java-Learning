public class EnumsRecordsDemo {
    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }
    public record Point(int x, int y) {}
    public static void main(String[] args) {
        Day d = Day.MON;
        int workType = switch (d) {
            case SAT, SUN -> 2;
            default -> 1;
        };
        System.out.println("workType=" + workType);
        Point p = new Point(3, 4);
        System.out.println(p + " len2=" + (p.x()*p.x() + p.y()*p.y()));
    }
}
