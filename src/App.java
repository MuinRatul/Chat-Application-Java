public class App {
    public static void main(String[] args) {

        Server server = new Server("Ratul");
        server.createServer();
        Client client = new Client("Muin Hossain");
        client.joinServer();
    }
}
