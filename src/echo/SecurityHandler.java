package echo;

import java.util.Objects;

public class SecurityHandler extends ProxyHandler{
    private static final SafeTable admin = new SafeTable();
    boolean loggedIn = false;


    public SecurityHandler() {
        super();
        System.out.println("I'm being made, security");
        admin.put("jones", "abc");
        admin.put("smith", "xyz");

    }

    @Override
    protected String response(String msg) throws Exception {
        if (!loggedIn) {
            return authenticate(msg);
        }
        peer.send(msg);
        return peer.receive();
    }

    public String authenticate(String msg) {
        String[] message = msg.split(" ");
        if (message.length != 3) {
            return "Invalid Input";
        }

        String command = message[0];
        String user = message[1];
        String password = message[2];

        switch (command) {
            case "new":
                if (admin.get(user) == null) {
                    admin.put(user, password);
                    return "New Login Credentials Saved, Quitting";
                }
                else {
                    return "Account Already Exists";
                }
            case "login":
                if (admin.get(user) == null) {
                    return "Invalid Username";
                }
                else {
                    if (!Objects.equals(admin.get(user), password)) {
                        return "Wrong Password";
                    }
                    else {
                        loggedIn = true;
                        return "Logged In";
                    }
                }
            default:
                return "Invalid command";
        }
    }
}
