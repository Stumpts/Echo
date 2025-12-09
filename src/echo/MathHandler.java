package echo;

public class MathHandler extends RequestHandler {


    public MathHandler() {
        super();
        System.out.println("I'm being made");
    }


    protected String response(String msg) throws Exception {
        System.out.println("Doing math");
        String[] message = msg.split(" ");
        if (message.length < 3) {
            return "Invalid Input";
        }

        String operator = message[0];
        int total = Integer.parseInt(message[1]);
        switch (operator) {
            case "add":
                for (int i = 2; i < message.length; i++) {
                    total += Integer.parseInt(message[i]);
                }
                break;
            case "sub":
                for (int i = 2; i < message.length; i++) {
                    total -= Integer.parseInt(message[i]);
                }

                break;
            case "mul":
                for (int i = 2; i < message.length; i++) {
                    total *= Integer.parseInt(message[i]);
                }
                break;
            case "div":
                for (int i = 2; i < message.length; i++) {
                    total /= Integer.parseInt(message[i]);
                }
                break;
            default:
                return "Invalid operator";
        }



        return String.valueOf(total);
    }
}
