package echo;

public class CacheHandler extends ProxyHandler{

    private static final SafeTable cache = new SafeTable();

    public CacheHandler() {
        super();
    }

    @Override
    protected String response(String msg) throws Exception{
        String recall = cache.get(msg);
        if (recall == null) {
            System.out.println("I've never seen this before");
            peer.send(msg); // regular proceeedings
            String response = peer.receive();
            cache.put(msg, response);
            return response;
        }
        else {
            System.out.println("I've seen this before");
            return recall;
        }
    }





}
