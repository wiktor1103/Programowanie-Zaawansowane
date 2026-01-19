import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class ClientMain {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;

    public static void main(String[] args) throws Exception {
        int id = 1;
        if (args.length > 0) id = Integer.parseInt(args[0]);

        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeInt(id);
            out.flush();

            String status = (String) in.readObject();
            System.out.println("Klient " + id + " status: " + status);

            if (!"OK".equals(status)) return;

            String[] requests = {"Kot", "Pies", "NieMa", "Osoba", "Kot"};

            for (String r : requests) {
                out.writeObject(r);
                out.flush();

                Object obj = in.readObject();
                handleResponse(id, r, obj);
            }

            out.writeObject("END");
            out.flush();
        }
    }

    private static void handleResponse(int id, String requested, Object obj) {
        if ("Kot".equalsIgnoreCase(requested)) {
            try {
                @SuppressWarnings("unchecked")
                List<Kot> list = (List<Kot>) obj;
                list.stream().forEach(x -> System.out.println("Klient " + id + ": " + x));
            } catch (ClassCastException e) {
                System.out.println("Klient " + id + ": nie da sie zrzutowac odpowiedzi na List<Kot>");
            }
            return;
        }

        if ("Pies".equalsIgnoreCase(requested)) {
            try {
                @SuppressWarnings("unchecked")
                List<Pies> list = (List<Pies>) obj;
                list.stream().forEach(x -> System.out.println("Klient " + id + ": " + x));
            } catch (ClassCastException e) {
                System.out.println("Klient " + id + ": nie da sie zrzutowac odpowiedzi na List<Pies>");
            }
            return;
        }

        if ("Osoba".equalsIgnoreCase(requested)) {
            try {
                @SuppressWarnings("unchecked")
                List<Osoba> list = (List<Osoba>) obj;
                list.stream().forEach(x -> System.out.println("Klient " + id + ": " + x));
            } catch (ClassCastException e) {
                System.out.println("Klient " + id + ": nie da sie zrzutowac odpowiedzi na List<Osoba>");
            }
            return;
        }

        try {
            @SuppressWarnings("unchecked")
            List<Object> list = (List<Object>) obj;
            list.stream().forEach(x -> System.out.println("Klient " + id + ": " + x));
        } catch (ClassCastException e) {
            System.out.println("Klient " + id + ": prosilem o '" + requested + "', ale serwer odeslal inny typ obiektu");
        }
    }
}
