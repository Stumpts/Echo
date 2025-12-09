package echo;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.io.*;
import java.net.*;

public class Server {

    protected ServerSocket mySocket;
    protected int myPort;
    public static boolean DEBUG = true;
    protected Class<?> handlerType;

    public Server(int port, String handlerTypeName) {
        try {
            myPort = port;
            mySocket = new ServerSocket(myPort);
            this.handlerType = Class.forName(handlerTypeName);
        } catch(Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }


    public void listen() throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        while(true) {
            // accept a connection
            Socket incoming = mySocket.accept();
            // make handler
            RequestHandler newHandler = makeHandler(incoming);
            // start handler in its own thread
            new Thread(newHandler).start();
        }
    }

    public RequestHandler makeHandler(Socket s) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        RequestHandler handler = (RequestHandler) handlerType.getDeclaredConstructor().newInstance();
        handler.setSocket(s);
        return handler;
    }



    public static void main(String[] args) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        int port = 5555;
        //String service = "echo.RequestHandler";
        String service = "echo.MathHandler";
        if (1 <= args.length) {
            service = args[0];
        }
        if (2 <= args.length) {
            port = Integer.parseInt(args[1]);
        }
        Server server = new Server(port, service);
        server.listen();
    }
}