public class ControlFlowDemo {
    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 3;
        if (n % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
        String day = "MON";
        int type = switch(day) {
            case "MON","TUE","WED","THU","FRI" -> 1;
            case "SAT","SUN" -> 2;
            default -> 0;
        };
        System.out.println("type=" + type);
        outer: for (int r=0;r<3;r++) {
            for (int c=0;c<3;c++) {
                if (r==c) continue;
                if (r+c==3) break outer;
            }
        }
    }
}
