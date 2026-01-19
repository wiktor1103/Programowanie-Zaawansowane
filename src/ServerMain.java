import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class ServerMain {
    private static final int PORT = 5000;
    private static final int MAX_CLIENTS = 3;

    private static final AtomicInteger activeClients = new AtomicInteger(0);
    private static final Map<String, Object> mapa = new HashMap<>();

    public static void main(String[] args) throws Exception {
        initData();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serwer startuje na porcie " + PORT);

            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> handleClient(socket)).start();
            }
        }
    }

    private static void initData() {
        mapa.put("kot_1", new Kot("Mruczek", 2));
        mapa.put("kot_2", new Kot("Filemon", 5));
        mapa.put("kot_3", new Kot("Klakier", 1));
        mapa.put("kot_4", new Kot("Luna", 3));

        mapa.put("pies_1", new Pies("Burek", "kundel"));
        mapa.put("pies_2", new Pies("Azor", "owczarek"));
        mapa.put("pies_3", new Pies("Fafik", "beagle"));
        mapa.put("pies_4", new Pies("Rex", "labrador"));

        mapa.put("osoba_1", new Osoba("Jan", 1001));
        mapa.put("osoba_2", new Osoba("Anna", 1002));
        mapa.put("osoba_3", new Osoba("Ola", 1003));
        mapa.put("osoba_4", new Osoba("Kuba", 1004));
    }

    private static void handleClient(Socket socket) {
        int clientId = -1;

        try (Socket s = socket;
             ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(s.getInputStream())) {

            clientId = in.readInt();

            if (activeClients.get() >= MAX_CLIENTS) {
                out.writeObject("REFUSED");
                out.flush();
                System.out.println("Odrzucono klienta id=" + clientId + " (limit MAX_CLIENTS)");
                return;
            }

            activeClients.incrementAndGet();
            out.writeObject("OK");
            out.flush();
            System.out.println("Przyjeto klienta id=" + clientId + " (aktywni=" + activeClients.get() + ")");

            while (true) {
                Object reqObj = in.readObject();
                if (!(reqObj instanceof String)) break;

                String requestedClass = (String) reqObj;
                if ("END".equalsIgnoreCase(requestedClass)) break;

                randomDelay();

                Object response = buildResponse(requestedClass);
                out.writeObject(response);
                out.flush();

                System.out.println("Wyslano do klienta id=" + clientId + " obiekty dla: " + requestedClass);
            }

        } catch (Exception e) {
            System.out.println("Blad przy kliencie id=" + clientId + ": " + e.getMessage());
        } finally {
            if (clientId != -1 && activeClients.get() > 0) {
                activeClients.decrementAndGet();
                System.out.println("Koniec obslugi klienta id=" + clientId + " (aktywni=" + activeClients.get() + ")");
            }
        }
    }

    private static Object buildResponse(String requestedClass) {
        String pref = requestedClass.toLowerCase() + "_";
        List<Object> list = new ArrayList<>();

        for (Map.Entry<String, Object> e : mapa.entrySet()) {
            if (e.getKey().startsWith(pref)) {
                list.add(e.getValue());
            }
        }

        if (list.isEmpty()) {
            return new Date();
        }

        return list;
    }

    private static void randomDelay() {
        try {
            int ms = ThreadLocalRandom.current().nextInt(200, 1001);
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }
    }
}
