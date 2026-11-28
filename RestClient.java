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

    private final String SEND_EP = "https://rest.payamak-panel.com/api/SendSMS/";
    private final String SMART_EP = "https://rest.payamak-panel.com/api/SmartSMS/";
    private final String SHARED_EP = "https://rest.payamak-panel.com/api/ShareService/";
    private final String VOICE_EP = "https://rest.payamak-panel.com/api/Voice/";

    private String UserName;
    private String Password;


    public RestClient(String username, String password)  {
        UserName = username;
        Password = password;
    }

    private String makeRequest(URL url, Hashtable<String, Object> values) throws IOException {

        values.put("username", UserName);
        values.put("password", Password);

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
        values.put("to" , to);
        values.put( "from" , from);
        values.put("text" , message);
        values.put("isFlash" , isflash);

        URL url = new URL(SEND_EP + "SendSMS");
        return makeRequest(url, values);
    }

    public String SendByBaseNumber(String text, String to, long bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to" , to);
        values.put("text" , text);
        values.put("bodyId" , bodyId);

        URL url = new URL(SEND_EP + "BaseServiceNumber");
        return makeRequest(url, values);
    }

    public String GetDelivery(long recid) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID" , recid);

        URL url = new URL(SEND_EP + "GetDeliveries2");
        return makeRequest(url, values);
    }


    public String GetMessages(int location, String from, String index, int count) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Location", location);
        values.put("From", from);
        values.put("Index", index);
        values.put("Count", count);

        URL url = new URL(SEND_EP + "GetMessages");
        return makeRequest(url, values);
    }

    public String GetCredit() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetCredit");
        return makeRequest(url, values);
    }

    public String GetBasePrice() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetBasePrice");
        return makeRequest(url, values);
    }

    public String GetUserNumbers() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetUserNumbers");
        return makeRequest(url, values);
    }

    // v2
    public String SendOTP(String to, String from, String code) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("From", from);
        values.put("code", code);

        URL url = new URL(SEND_EP + "SendOTP");
        return makeRequest(url, values);
    }

    public String SendMultipleSMS(String from, String[] to, String[] text) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("From", from);
        values.put("to", to);

        URL url = new URL(SEND_EP + "SendMultipleSMS");
        return makeRequest(url, values);
    }

    public String SendSchedule(String text, String to, String from, String scheduleDate, int period) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("from", from);
        values.put("scheduleDate", scheduleDate);
        values.put("period", period);

        URL url = new URL(SEND_EP + "SendSchedule");
        return makeRequest(url, values);
    }

    public String GetSchedule(int scheduleId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("scheduleId", scheduleId);

        URL url = new URL(SEND_EP + "GetSchedule");
        return makeRequest(url, values);
    }

    public String GetDeliveries(String recID) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recID);

        URL url = new URL(SEND_EP + "GetDeliveries");
        return makeRequest(url, values);
    }

    public String GetNewDeliveries(String[] recIDs) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recIDs);

        URL url = new URL(SEND_EP + "GetNewDeliveries");
        return makeRequest(url, values);
    }

    public String GetDeliveries2(String recID) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recID);

        URL url = new URL(SEND_EP + "GetDeliveries2");
        return makeRequest(url, values);
    }

    public String GetInboxCount(boolean isRead) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("isRead", isRead);

        URL url = new URL(SEND_EP + "GetInboxCount");
        return makeRequest(url, values);
    }

    public String GetCredit2() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetCredit2");
        return makeRequest(url, values);
    }

    public String GetSmsPrice(int irancellCount, int mciCount, String from, String text) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("From", from);
        values.put("irancellCount", irancellCount);
        values.put("mciCount", mciCount);

        URL url = new URL(SEND_EP + "GetSmsPrice");
        return makeRequest(url, values);
    }

    public String BaseServiceNumber(String text, String to, int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("bodyId", bodyId);

        URL url = new URL(SEND_EP + "BaseServiceNumber");
        return makeRequest(url, values);
    }

    public String BaseServiceNumberSchedule(String text, String to, int bodyId, String scheduleDate) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("bodyId", bodyId);
        values.put("scheduleDate", scheduleDate);

        URL url = new URL(SEND_EP + "BaseServiceNumberSchedule");
        return makeRequest(url, values);
    }

    public String SendSmartSms(String to, String text, String from, String fromSupportOne, String fromSupportTwo) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("text", text);
        values.put("from", from);
        values.put("fromSupportOne", fromSupportOne);
        values.put("fromSupportTwo", fromSupportTwo);

        URL url = new URL(SMART_EP + "Send");
        return makeRequest(url, values);
    }

    public String SendMultipleSmartSms(String[] to, String[] text, String from, String fromSupportOne, String fromSupportTwo) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("text", text);
        values.put("from", from);
        values.put("fromSupportOne", fromSupportOne);
        values.put("fromSupportTwo", fromSupportTwo);

        URL url = new URL(SMART_EP + "SendMultiple");
        return makeRequest(url, values);
    }

    public String GetDeliveries2SmartSms(int Id) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Id", Id);

        URL url = new URL(SMART_EP + "GetDeliveries2");
        return makeRequest(url, values);
    }

    public String GetDeliveriesSmartSms(int[] ids) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Ids", ids);

        URL url = new URL(SMART_EP + "GetDeliveries");
        return makeRequest(url, values);
    }

    public String AddBody(String title, String body) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);

        URL url = new URL(SHARED_EP + "AddBody");
        return makeRequest(url, values);
    }

    public String EditBody(String title, String body, int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);
        values.put("bodyId", bodyId);

        URL url = new URL(SHARED_EP + "EditBody");
        return makeRequest(url, values);
    }

    public String DeleteBody(int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("bodyId", bodyId);

        URL url = new URL(SHARED_EP + "DeleteBody");
        return makeRequest(url, values);
    }

    public String GetBodies(String keyword, int status) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("keyword", keyword);
        values.put("status", status);

        URL url = new URL(SHARED_EP + "GetBodies");
        return makeRequest(url, values);
    }

    public String SendSpeechText(String text, String to) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);

        URL url = new URL(VOICE_EP + "SendSpeechText");
        return makeRequest(url, values);
    }

    public String SendVoiceOtp(String to, String code) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("code", code);

        URL url = new URL(VOICE_EP + "SendVoiceOtp");
        return makeRequest(url, values);
    }

    public String SendSMSWithSpeechText(String smsBody, String speechBody, String from, String to) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("smsBody", smsBody);
        values.put("speechBody", speechBody);
        values.put("from", from);
        values.put("to", to);

        URL url = new URL(VOICE_EP + "SendSMSWithSpeechText");
        return makeRequest(url, values);
    }

    public String SendSMSWithSpeechTextBySchduleDate(String smsBody, String speechBody, String from, String to, String scheduleDate) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("smsBody", smsBody);
        values.put("speechBody", speechBody);
        values.put("from", from);
        values.put("to", to);
        values.put("scheduleDate", scheduleDate);

        URL url = new URL(VOICE_EP + "SendSMSWithSpeechTextBySchduleDate");
        return makeRequest(url, values);
    }

    public String GetSendSpeechTextStatus(String recId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recId", recId);

        URL url = new URL(VOICE_EP + "GetSendSpeechTextStatus");
        return makeRequest(url, values);
    }

    public String GetSendSpeechTextStatuses(String[] recIds) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recIds", recIds);

        URL url = new URL(VOICE_EP + "GetSendSpeechTextStatuses");
        return makeRequest(url, values);
    }

    public String GetSendSMSWithSpeechTextStatus(String recId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recId", recId);

        URL url = new URL(VOICE_EP + "GetSendSMSWithSpeechTextStatus");
        return makeRequest(url, values);
    }

    public String SendBulkSpeechText(String title, String body, String receivers, String DateToSend, int RepeatCount) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);
        values.put("receivers", receivers);
        values.put("DateToSend", DateToSend);
        values.put("RepeatCount", RepeatCount);

        URL url = new URL(VOICE_EP + "SendBulkSpeechText");
        return makeRequest(url, values);
    }

    public String SendBulkVoiceSMS(String title, int voiceFileId, String receivers, String DateToSend, int repeatCount) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("voiceFileId", voiceFileId);
        values.put("receivers", receivers);
        values.put("DateToSend", DateToSend);
        values.put("repeatCount", repeatCount);

        URL url = new URL(VOICE_EP + "SendBulkVoiceSMS");
        return makeRequest(url, values);
    }

    public String UploadVoiceFile(String title, String base64StringFile) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("base64StringFile", base64StringFile);

        URL url = new URL(VOICE_EP + "UploadVoiceFile");
        return makeRequest(url, values);
    }

    public String UploadVoiceFileByte(String title, String file) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("file", file);

        URL url = new URL(VOICE_EP + "UploadVoiceFileByte");
        return makeRequest(url, values);
    }

}

