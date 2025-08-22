import org.json.JSONObject;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Main {

    // Function to decode value from given base
    private static BigInteger decodeValue(String value, int base) {
        return new BigInteger(value, base);  // works for any size
    }

    // Function to apply Lagrange interpolation and return P(0) = constant c
    private static double lagrangeInterpolation(List<Object[]> points, int k) {
        double c = 0.0;

        for (int i = 0; i < k; i++) {
            long xi = (long) points.get(i)[0];
            BigInteger yi = (BigInteger) points.get(i)[1];

            double term = yi.doubleValue(); // start with yi
            for (int j = 0; j < k; j++) {
                if (i != j) {
                    long xj = (long) points.get(j)[0];
                    term *= (0.0 - xj) / (xi - xj); // product part
                }
            }
            c += term;
        }
        return c;
    }

    public static void main(String[] args) {
        try {
            // choose input file (default: input.json)
            String filename = args.length > 0 ? args[0] : "input.json";
            String content = new String(Files.readAllBytes(Paths.get(filename)));

            // Parse JSON
            JSONObject obj = new JSONObject(content);
            JSONObject keys = obj.getJSONObject("keys");

            int n = keys.getInt("n");
            int k = keys.getInt("k");

            // Store decoded points (x as long, y as BigInteger)
            List<Object[]> points = new ArrayList<>();

            for (String key : obj.keySet()) {
                if (key.equals("keys")) continue; // skip "keys" object

                JSONObject root = obj.getJSONObject(key);
                int base = Integer.parseInt(root.getString("base"));
                String value = root.getString("value");

                BigInteger y = decodeValue(value, base);
                long x = Long.parseLong(key);

                points.add(new Object[]{x, y});
            }

            // Sort by x just in case
            points.sort(Comparator.comparingLong(a -> (long) a[0]));

            // Use first k points for interpolation
            double c = lagrangeInterpolation(points, k);

            // Print the constant (rounded)
            System.out.println("Constant c = " + Math.round(c));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


// import org.json.JSONObject;
// import org.json.JSONException;

// import java.math.BigInteger;

// import java.nio.file.Files;
// import java.nio.file.Paths;
// import java.util.*;

// public class Main {

//     // Function to decode value from given base
//     private static BigInteger decodeValue(String value, int base) {
//         return new BigInteger(value, base);  // works for any size
//     }


//     // Function to apply Lagrange interpolation and return P(0) = constant c
//     private static double lagrangeInterpolation(List<long[]> points, int k) {
//         double c = 0.0;

//         for (int i = 0; i < k; i++) {
//             long xi = points.get(i)[0];
//             long yi = points.get(i)[1];

//             double term = yi; // start with yi
//             for (int j = 0; j < k; j++) {
//                 if (i != j) {
//                     long xj = points.get(j)[0];
//                     term *= (0.0 - xj) * 1.0 / (xi - xj); // product part
//                 }
//             }
//             c += term;
//         }
//         return c;
//     }

//     public static void main(String[] args) {
//         try {
//             // 1. Read JSON file into a string
//             String content = new String(Files.readAllBytes(Paths.get("input2.json")));

//             // 2. Parse JSON
//             JSONObject obj = new JSONObject(content);
//             JSONObject keys = obj.getJSONObject("keys");

//             int n = keys.getInt("n");
//             int k = keys.getInt("k");

//             // 3. Store decoded points
//             List<long[]> points = new ArrayList<>();

//             for (String key : obj.keySet()) {
//                 if (key.equals("keys")) continue; // skip "keys" object

//                 JSONObject root = obj.getJSONObject(key);
//                 int base = Integer.parseInt(root.getString("base"));
//                 String value = root.getString("value");

//                 long y = decodeValue(value, base);
//                 long x = Long.parseLong(key); // key is x

//                 points.add(new long[]{x, y});
//             }

//             // Sort by x just in case
//             points.sort(Comparator.comparingLong(a -> a[0]));

//             // 4. Use first k points for interpolation
//             double c = lagrangeInterpolation(points, k);

//             // 5. Print the constant
//             System.out.println("Constant c = " + Math.round(c));

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }
