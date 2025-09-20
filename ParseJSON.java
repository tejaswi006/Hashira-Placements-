import org.json.JSONObject;
import java.util.*;
import java.math.BigInteger;

public class ParseJSON {
    public static void main(String[] args) {
        // JSON input (second test case)
        String json = "{\n" +
                "  \"keys\": {\"n\": 10, \"k\": 7},\n" +
                "  \"1\": {\"base\": \"6\", \"value\": \"13444211440455345511\"},\n" +
                "  \"2\": {\"base\": \"15\", \"value\": \"aed7015a346d635\"},\n" +
                "  \"3\": {\"base\": \"15\", \"value\": \"6aeeb69631c227c\"},\n" +
                "  \"4\": {\"base\": \"16\", \"value\": \"e1b5e05623d881f\"},\n" +
                "  \"5\": {\"base\": \"8\", \"value\": \"316034514573652620673\"},\n" +
                "  \"6\": {\"base\": \"3\", \"value\": \"2122212201122002221120200210011020220200\"},\n" +
                "  \"7\": {\"base\": \"3\", \"value\": \"20120221122211000100210021102001201112121\"}\n" +
                "}";

        JSONObject obj = new JSONObject(json);
        int k = obj.getJSONObject("keys").getInt("k");

        // Convert first k roots to BigInteger
        List<BigInteger> roots = new ArrayList<>();
        for (int i = 1; i <= k; i++) {
            JSONObject root = obj.getJSONObject(String.valueOf(i));
            int base = Integer.parseInt(root.getString("base"));
            String val = root.getString("value");
            BigInteger decimal = new BigInteger(val, base);
            roots.add(decimal);
        }

        // Compute constant term c = product of (-root_i)
        BigInteger constantTerm = BigInteger.ONE;
        for (BigInteger r : roots) {
            constantTerm = constantTerm.multiply(r.negate());
        }

        // Print only the constant term
        System.out.println(constantTerm);
    }
}