package ir.mp.java.mpjava;

import android.os.AsyncTask;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import org.json.JSONObject;

public class RestClientAsync extends AsyncTask<MPRestTaskParams, Integer, String> {

    private final String SEND_EP = "https://rest.payamak-panel.com/api/SendSMS/";
    private final String SMART_EP = "https://rest.payamak-panel.com/api/SmartSMS/";
    private final String SHARED_EP = "https://rest.payamak-panel.com/api/ShareService/";
    private final String VOICE_EP = "https://rest.payamak-panel.com/api/Voice/";

    private String UserName;
    private String Password;


    public RestClientAsync(String username, String password)  {
        UserName = username;
        Password = password;
    }

    @Override
    protected String doInBackground(MPRestTaskParams... params) {
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) params[0].url.openConnection();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            conn.setRequestMethod("POST");
        } catch (ProtocolException e) {
            e.printStackTrace();
        }

        StringBuilder result = new StringBuilder();
        String line;

        try {
            conn.setDoOutput(true);
            conn.setChunkedStreamingMode(0);
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");

            //consider encoding
            OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
            // writer.write(getPostParamString(params[0].values));
            Hashtable<String, Object> values = new Hashtable<>(params[0].values);
            values.put("username", UserName);
            values.put("password", Password);

            writer.write(new JSONObject(values).toString());
            writer.flush();
            writer.close();

            //you can deserialize response as it is json
            BufferedReader r = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            while ((line = r.readLine()) != null) {
                result.append(line).append('\n');
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            conn.disconnect();
        }

        return String.valueOf(result);
    }

    // private static String getPostParamString(Hashtable<String, String> params) {
    //     if(params.size() == 0)
    //         return "";

    //     StringBuffer buf = new StringBuffer();
    //     Enumeration<String> keys = params.keys();
    //     while(keys.hasMoreElements()) {
    //         buf.append(buf.length() == 0 ? "" : "&");
    //         String key = keys.nextElement();
    //         buf.append(key).append("=").append(params.get(key));
    //     }
    //     return buf.toString();
    // }







    public void Send(String to, String from, String message, boolean isflash) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to" , to);
        values.put( "from" , from);
        values.put("text" , message);
        values.put("isFlash" , String.valueOf(isflash));

        URL url = new URL(SEND_EP + "SendSMS");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendByBaseNumber(String text, String to, long bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to" , to);
        values.put("text" , text);
        values.put("bodyId" , String.valueOf(bodyId));

        URL url = new URL(SEND_EP + "BaseServiceNumber");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetDelivery(long recid) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID" , String.valueOf(recid));

        URL url = new URL(SEND_EP + "GetDeliveries2");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }


    public void GetMessages(int location, String from, String index, int count) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Location", String.valueOf(location));
        values.put("From", from);
        values.put("Index", index);
        values.put("Count", String.valueOf(count));

        URL url = new URL(SEND_EP + "GetMessages");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetCredit() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetCredit");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetBasePrice() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetBasePrice");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetUserNumbers() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetUserNumbers");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }


    // v2
    public void SendOTP(String to, String from, String code) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("From", from);
        values.put("code", code);

        URL url = new URL(SEND_EP + "SendOTP");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendMultipleSMS(String from, String[] to, String[] text) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("From", from);
        values.put("to", to);

        URL url = new URL(SEND_EP + "SendMultipleSMS");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendSchedule(String text, String to, String from, String scheduleDate, int period) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("from", from);
        values.put("scheduleDate", scheduleDate);
        values.put("period", period);

        URL url = new URL(SEND_EP + "SendSchedule");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetSchedule(int scheduleId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("scheduleId", scheduleId);

        URL url = new URL(SEND_EP + "GetSchedule");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetDeliveries(String recID) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recID);

        URL url = new URL(SEND_EP + "GetDeliveries");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetNewDeliveries(String[] recIDs) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recIDs);

        URL url = new URL(SEND_EP + "GetNewDeliveries");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetDeliveries2(String recID) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recID", recID);

        URL url = new URL(SEND_EP + "GetDeliveries2");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetInboxCount(boolean isRead) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("isRead", isRead);

        URL url = new URL(SEND_EP + "GetInboxCount");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetCredit2() throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();

        URL url = new URL(SEND_EP + "GetCredit2");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetSmsPrice(int irancellCount, int mciCount, String from, String text) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("From", from);
        values.put("irancellCount", irancellCount);
        values.put("mciCount", mciCount);

        URL url = new URL(SEND_EP + "GetSmsPrice");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void BaseServiceNumber(String text, String to, int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("bodyId", bodyId);

        URL url = new URL(SEND_EP + "BaseServiceNumber");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void BaseServiceNumberSchedule(String text, String to, int bodyId, String scheduleDate) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);
        values.put("bodyId", bodyId);
        values.put("scheduleDate", scheduleDate);

        URL url = new URL(SEND_EP + "BaseServiceNumberSchedule");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendSmartSms(String to, String text, String from, String fromSupportOne, String fromSupportTwo) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("text", text);
        values.put("from", from);
        values.put("fromSupportOne", fromSupportOne);
        values.put("fromSupportTwo", fromSupportTwo);

        URL url = new URL(SMART_EP + "Send");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendMultipleSmartSms(String[] to, String[] text, String from, String fromSupportOne, String fromSupportTwo) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("text", text);
        values.put("from", from);
        values.put("fromSupportOne", fromSupportOne);
        values.put("fromSupportTwo", fromSupportTwo);

        URL url = new URL(SMART_EP + "SendMultiple");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetDeliveries2SmartSms(int Id) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Id", Id);

        URL url = new URL(SMART_EP + "GetDeliveries2");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetDeliveriesSmartSms(int[] ids) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("Ids", ids);

        URL url = new URL(SMART_EP + "GetDeliveries");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void AddBody(String title, String body) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);

        URL url = new URL(SHARED_EP + "AddBody");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void EditBody(String title, String body, int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);
        values.put("bodyId", bodyId);

        URL url = new URL(SHARED_EP + "EditBody");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void DeleteBody(int bodyId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("bodyId", bodyId);

        URL url = new URL(SHARED_EP + "DeleteBody");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetBodies(String keyword, int status) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("keyword", keyword);
        values.put("status", status);

        URL url = new URL(SHARED_EP + "GetBodies");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendSpeechText(String text, String to) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("text", text);
        values.put("to", to);

        URL url = new URL(VOICE_EP + "SendSpeechText");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendVoiceOtp(String to, String code) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("to", to);
        values.put("code", code);

        URL url = new URL(VOICE_EP + "SendVoiceOtp");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendSMSWithSpeechText(String smsBody, String speechBody, String from, String to) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("smsBody", smsBody);
        values.put("speechBody", speechBody);
        values.put("from", from);
        values.put("to", to);

        URL url = new URL(VOICE_EP + "SendSMSWithSpeechText");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendSMSWithSpeechTextBySchduleDate(String smsBody, String speechBody, String from, String to, String scheduleDate) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("smsBody", smsBody);
        values.put("speechBody", speechBody);
        values.put("from", from);
        values.put("to", to);
        values.put("scheduleDate", scheduleDate);

        URL url = new URL(VOICE_EP + "SendSMSWithSpeechTextBySchduleDate");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetSendSpeechTextStatus(String recId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recId", recId);

        URL url = new URL(VOICE_EP + "GetSendSpeechTextStatus");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetSendSpeechTextStatuses(String[] recIds) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recIds", recIds);

        URL url = new URL(VOICE_EP + "GetSendSpeechTextStatuses");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void GetSendSMSWithSpeechTextStatus(String recId) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("recId", recId);

        URL url = new URL(VOICE_EP + "GetSendSMSWithSpeechTextStatus");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendBulkSpeechText(String title, String body, String receivers, String DateToSend, int RepeatCount) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("body", body);
        values.put("receivers", receivers);
        values.put("DateToSend", DateToSend);
        values.put("RepeatCount", RepeatCount);

        URL url = new URL(VOICE_EP + "SendBulkSpeechText");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void SendBulkVoiceSMS(String title, int voiceFileId, String receivers, String DateToSend, int repeatCount) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("voiceFileId", voiceFileId);
        values.put("receivers", receivers);
        values.put("DateToSend", DateToSend);
        values.put("repeatCount", repeatCount);

        URL url = new URL(VOICE_EP + "SendBulkVoiceSMS");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void UploadVoiceFile(String title, String base64StringFile) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("base64StringFile", base64StringFile);

        URL url = new URL(VOICE_EP + "UploadVoiceFile");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }

    public void UploadVoiceFileByte(String title, String file) throws IOException {

        Hashtable<String, Object> values = new Hashtable<>();
        values.put("title", title);
        values.put("file", file);

        URL url = new URL(VOICE_EP + "UploadVoiceFileByte");
        execute(new MPRestTaskParams[]{new MPRestTaskParams(url, values)});
    }
}


class MPRestTaskParams{
    URL url;
    Hashtable<String, Object> values;

    MPRestTaskParams(URL _url, Hashtable<String, Object> _values){
        url = _url;
        values = _values;
    }
}