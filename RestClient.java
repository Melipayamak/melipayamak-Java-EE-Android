package ir.mp.java.mpjava;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import org.json.JSONObject;

public class RestClient {

    private final String endpoint = "https://rest.payamak-panel.com/api/SendSMS/";

    private final String sendOp = "SendSMS";
    private final String sendByBaseNumber="BaseServiceNumber";
    private final String getDeliveryOp = "GetDeliveries2";
    private final String getMessagesOp = "GetMessages";
    private final String getCreditOp = "GetCredit";
    private final String getBasePriceOp = "GetBasePrice";
    private final String getUserNumbersOp = "GetUserNumbers";

    private String UserName;
    private String Password;


    public RestClient(String username, String password)  {
        UserName = username;
        Password = password;
    }

    private String makeRequest(URL url, Hashtable<String, Object> values) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");

        StringBuilder result = new StringBuilder();
        String line;

        try {
            conn.setDoOutput(true);
            conn.setChunkedStreamingMode(0);
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            //consider encoding
            OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
            // writer.write(getPostParamString(values));
            writer.write(new JSONObject(values).toString());
            writer.flush();
            writer.close();

            //you can deserialize response as it is json
            BufferedReader r = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            while ((line = r.readLine()) != null) {
                result.append(line).append('\n');
            }

        } finally {
            conn.disconnect();
        }

        return String.valueOf(result);
    }

    // private static String getPostParamString(Hashtable<String, Object> params) {
    //     if(params.size() == 0)
    //         return "";

    //     StringBuffer buf = new StringBuffer();
    //     Enumeration<String> keys = params.keys();
    //     while(keys.hasMoreElements()) {
    //         buf.append(buf.length() == 0 ? "" : "&");
    //         String key = keys.nextElement();
    //         buf.append(key).append("=").append(String.valueOf(params.get(key)));
    //     }
    //     return buf.toString();
    // }







    public String Send(String to, String from, String message, boolean isflash) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);
        values.put("to" , to);
        values.put( "from" , from);
        values.put("text" , message);
        values.put("isFlash" , isflash);

        URL url = new URL(endpoint + sendOp);
        return makeRequest(url, values);
    }

    public String SendByBaseNumber(String text, String to, long bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);
        values.put("to" , to);
        values.put("text" , text);
        values.put("bodyId" , bodyId);

        URL url = new URL(endpoint + sendByBaseNumber);
        return makeRequest(url, values);
    }

    public String GetDelivery(long recid) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);
        values.put("recID" , recid);

        URL url = new URL(endpoint + getDeliveryOp);
        return makeRequest(url, values);
    }


    public String GetMessages(int location, String from, String index, int count) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);
        values.put("Location", location);
        values.put("From", from);
        values.put("Index", index);
        values.put("Count", count);

        URL url = new URL(endpoint + getMessagesOp);
        return makeRequest(url, values);
    }

    public String GetCredit() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);

        URL url = new URL(endpoint + getCreditOp);
        return makeRequest(url, values);
    }

    public String GetBasePrice() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);

        URL url = new URL(endpoint + getBasePriceOp);
        return makeRequest(url, values);
    }

    public String GetUserNumbers() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("username", UserName);
        values.put("password", Password);

        URL url = new URL(endpoint + getUserNumbersOp);
        return makeRequest(url, values);
    }

}

