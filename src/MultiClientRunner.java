public class MultiClientRunner {
    public static void main(String[] args) {
        for (int i = 1; i <= 6; i++) {
            final int id = i;
            new Thread(() -> {
                try {
                    ClientMain.main(new String[]{String.valueOf(id)});
                } catch (Exception e) {
                    System.out.println("Klient " + id + " blad: " + e.getMessage());
                }
            }).start();
        }
    }
}
