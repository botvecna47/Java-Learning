public class StringsDemo {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.length());
        System.out.println(s.substring(1, 3));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i).append(",");
        System.out.println(sb.toString());
    }
}
