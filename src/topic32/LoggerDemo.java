import java.util.logging.*;

public class LoggerDemo {
    private static final Logger LOG = Logger.getLogger(LoggerDemo.class.getName());
    public static void main(String[] args) {
        LOG.setLevel(Level.FINE);
        LOG.info("Starting");
        LOG.fine(() -> "Detail: " + Math.random());
        try {
            int x = 10/0;
            System.out.println(x);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Divide error", e);
        }
    }
}
