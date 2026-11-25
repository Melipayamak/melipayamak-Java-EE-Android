package melipayamak;

import android.os.AsyncTask;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;

import org.kobjects.base64.Base64;
import org.ksoap2.SoapEnvelope;
import org.ksoap2.SoapFault;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpResponseException;
import org.ksoap2.transport.HttpTransportSE;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.io.StringReader;
import java.sql.Date;
import java.util.Collections;


public class SoapClient {

    private static String NAMESPACE = "http://tempuri.org/";
    private static String SEND_URL = "http://api.payamak-panel.com/post/send.asmx";
    private static String RECEIVE_URL = "http://api.payamak-panel.com/post/receive.asmx";
    private static String USERS_URL = "http://api.payamak-panel.com/post/Users.asmx";
    private static String CONTACTS_URL = "http://api.payamak-panel.com/post/contacts.asmx";
    private static String ACTIONS_URL = "http://api.payamak-panel.com/post/actions.asmx";
    private static String SCHEDULE_URL = "http://api.payamak-panel.com/post/Schedule.asmx";
    private static String VOICE_URL = "http://api.payamak-panel.com/post/Voice.asmx";
    private static String NEWBULKS_URL = "https://api.payamak-panel.com/post/newbulks.asmx";
    private static String SMART_URL = "https://api.payamak-panel.com/post/Smartsms.asmx";
    private static String BLACKLIST_URL = "https://api.payamak-panel.com/post/blacklist.asmx";

    private String Username, Password;

    private static final String TAG = "melipayamak";


    //constructor
    public SoapClient(String username, String password){
        Username = username;
        Password = password;
    }


    private static SoapObject getServiceResult(String strURL, String strSoapAction, SoapObject request)
            throws XmlPullParserException, IOException {


        // Create envelope
        //Declare the version of the SOAP request
        SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        envelope.dotNet = true;

        // Set output SOAP object
        envelope.setOutputSoapObject(request);

        // Create HTTP call object
        HttpTransportSE androidHttpTransport = new HttpTransportSE(strURL);
        androidHttpTransport.debug = true;

        SoapObject response;

        // StringBuffer result = null;

        System.setProperty("http.keepAlive", "false");

        try {
            // Invoke web service
            androidHttpTransport.call(strSoapAction, envelope);

            // Get the response
            response = (SoapObject) envelope.bodyIn;
            if(response != null)
                Log.d(TAG, response.toString());


        } catch (SoapFault e) {
            Log.e(TAG, "SoapFaultException");
            throw e;
        } catch (HttpResponseException e) {
            Log.e(TAG, "HttpResponseException");
            throw e;
        } catch (XmlPullParserException e) {
            Log.e(TAG, "XmlPullParserException");
            throw e;
        } catch (IOException e) {
            Log.e(TAG, "IOException");
            throw e;
        }
        return response;
    }


    protected SoapObject getXMLResult(String url, String soapAction, SoapObject request) {

        request.addProperty("username", Username);
        request.addProperty("password", Password);

        try {
            return getServiceResult(url, soapAction, request);
        } catch (SoapFault e) {
            e.printStackTrace();
            return null;
        } catch (HttpResponseException e) {
            e.printStackTrace();
            return null;
        } catch (XmlPullParserException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    //send webservice
    public Object SendSimpleSMS2(String to, String from, String text, boolean isFlash) {

        String METHOD_NAME = "SendSimpleSMS2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("text", text);
        request.addProperty("isflash", String.valueOf(isFlash));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendByBaseNumber(String[] text, String to, long bodyId) {

        String METHOD_NAME = "SendByBaseNumber";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>";
        //Use this to add parameters
        request.addProperty("text", _text);
        request.addProperty("to", to);
        request.addProperty("bodyId", String.valueOf(bodyId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendByBaseNumber2(String text, String to, long bodyId) {

        String METHOD_NAME = "SendByBaseNumber2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("text", text);
        request.addProperty("to", to);
        request.addProperty("bodyId", String.valueOf(bodyId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetCredit() {

        String METHOD_NAME = "GetCredit";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetDeliveries(long[] recIds) {

        String METHOD_NAME = "GetDeliveries";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _recIds = "<long>" + TextUtils.join("</long><long>", Collections.singleton(recIds)) + "</long>";
        //Use this to add parameters
        request.addProperty("recIds", _recIds);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetSmsPrice(int irancellCount, int mtnCount, String from, String text) {

        String METHOD_NAME = "GetSmsPrice";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("irancellCount", irancellCount);
        request.addProperty("mtnCount", mtnCount);
        request.addProperty("from", from);
        request.addProperty("text", text);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendSimpleSMS(String[] to, String from, String text, boolean isFlash) {

        String METHOD_NAME = "SendSimpleSMS";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", _to);
        request.addProperty("text", text);
        request.addProperty("isflash", String.valueOf(isFlash));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendSms(String to, String from, String text, boolean isFlash, String udh, long[] recIds, Base64 status) {

        String METHOD_NAME = "SendSms";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _recIds = "<long>" + TextUtils.join("</long><long>", Collections.singleton(recIds)) + "</long>";
        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("text", text);
        request.addProperty("isflash", String.valueOf(isFlash));
        request.addProperty("udh", udh);
        request.addProperty("recId", _recIds);
        request.addProperty("status", status);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object getMessages(int location, String from, int index, int count) {

        String METHOD_NAME = "getMessages";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("location", location);
        request.addProperty("index", index);
        request.addProperty("count", count);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    //receive webservice
    public Object GetMessagesReceptions(int msgId, int fromRows) {

        String METHOD_NAME = "GetMessagesReceptions";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("msgId", msgId);
        request.addProperty("fromRows", fromRows);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(RECEIVE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveMessages2(int location, String msgIds) {

        String METHOD_NAME = "RemoveMessages2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("location", location);
        request.addProperty("msgIds", msgIds);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(RECEIVE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetMessagesByDate(int location, String from, int index, int count, Date dateFrom, Date dateTo) {

        String METHOD_NAME = "GetMessagesByDate";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("location", location);
        request.addProperty("from", from);
        request.addProperty("index", index);
        request.addProperty("count", count);
        request.addProperty("dateFrom", dateFrom);
        request.addProperty("dateTo", dateTo);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(RECEIVE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUsersMessagesByDate(int location, String from, int index, int count, Date dateFrom, Date dateTo) {

        String METHOD_NAME = "GetUsersMessagesByDate";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("location", location);
        request.addProperty("from", from);
        request.addProperty("index", index);
        request.addProperty("count", count);
        request.addProperty("dateFrom", dateFrom);
        request.addProperty("dateTo", dateTo);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(RECEIVE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    //users webservice
    public Object GetUserNumbers() {

        String METHOD_NAME = "GetUserNumbers";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUserTransactions(String targetUsername, String creditType, String keyword, Date dateFrom, Date dateTo) {

        String METHOD_NAME = "GetUserTransactions";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);
        request.addProperty("creditType", creditType);
        request.addProperty("keyword", keyword);
        request.addProperty("dateFrom", dateFrom);
        request.addProperty("dateTo", dateTo);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUsers() {

        String METHOD_NAME = "GetUsers";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object HasFilter(String text) {

        String METHOD_NAME = "HasFilter";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("text", text);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveUser(String targetUsername) {

        String METHOD_NAME = "RemoveUser";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetProvinces() {

        String METHOD_NAME = "GetProvinces";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetCities(int provinceId) {

        String METHOD_NAME = "GetCities";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("provinceId", provinceId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetExpireDate() {

        String METHOD_NAME = "GetExpireDate";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddPayment(String name, String family, String bankName, String code, double amount, String cardNumber) {

        String METHOD_NAME = "AddPayment";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("name", name);
        request.addProperty("family", family);
        request.addProperty("bankName", bankName);
        request.addProperty("code", code);
        request.addProperty("amount", amount);
        request.addProperty("cardNumber", cardNumber);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AuthenticateUser() {

        String METHOD_NAME = "AuthenticateUser";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object ChangeUserCredit(double amount, String description, String targetUsername, boolean GetTax) {

        String METHOD_NAME = "ChangeUserCredit";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);
        request.addProperty("description", description);
        request.addProperty("amount", amount);
        request.addProperty("GetTax", String.valueOf(GetTax));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AuthenticateUser(String mobileNumber, String emailAddress, String targetUsername) {

        String METHOD_NAME = "AuthenticateUser";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("mobileNumber", mobileNumber);
        request.addProperty("emailAddress", emailAddress);
        request.addProperty("targetUsername", targetUsername);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUserBasePrice(String targetUsername) {

        String METHOD_NAME = "GetUserBasePrice";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUserCredit(String targetUsername) {

        String METHOD_NAME = "GetUserCredit";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUserDetails(String targetUsername) {

        String METHOD_NAME = "GetUserDetails";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetUserDetails(String targetUsername, String creditType, Date dateFrom, Date dateTo, String keyword) {

        String METHOD_NAME = "GetUserDetails";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("targetUsername", targetUsername);
        request.addProperty("creditType", creditType);
        request.addProperty("dateFrom", dateFrom);
        request.addProperty("dateTo", dateTo);
        request.addProperty("keyword", keyword);


        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    //contacts webservice
    public Object AddGroup(String groupName, String Descriptions, boolean showToChilds) {

        String METHOD_NAME = "AddGroup";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("groupName", groupName);
        request.addProperty("Descriptions", Descriptions);
        request.addProperty("showToChilds", String.valueOf(showToChilds));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object CheckMobileExistInContact(String mobileNumber) {

        String METHOD_NAME = "CheckMobileExistInContact";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("mobileNumber", mobileNumber);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetContacts(int groupId, String keyword, int from, int count) {

        String METHOD_NAME = "GetContacts";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("groupId", groupId);
        request.addProperty("keyword", keyword);
        request.addProperty("count", count);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetGroups() {

        String METHOD_NAME = "GetGroups";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveContact(String mobilenumber) {

        String METHOD_NAME = "RemoveContact";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("mobilenumber", mobilenumber);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetContactEvents(int contactId) {

        String METHOD_NAME = "GetContactEvents";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("contactId", contactId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    //actions webservice
    public Object GetBranchs(int owner) {

        String METHOD_NAME = "GetBranchs";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("owner", owner);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddBranch(int owner, String branchName) {

        String METHOD_NAME = "AddBranch";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("owner", owner);
        request.addProperty("branchName", branchName);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddNumber(int branchId, String[] mobileNumbers) {

        String METHOD_NAME = "AddNumber";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _numbers = "<string>" + TextUtils.join("</string><string>", mobileNumbers) + "</string>";
        //Use this to add parameters
        request.addProperty("branchId", branchId);
        request.addProperty("mobileNumbers", _numbers);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveBranch(int branchId) {

        String METHOD_NAME = "RemoveBranch";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("branchId", branchId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddBulk(String from, int branch, Byte bulkType, String title, String message,
                          String rangeFrom, String rangeTo, Date DateToSend, int requestCount, int rowFrom) {

        String METHOD_NAME = "AddBulk";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("branch", branch);
        request.addProperty("bulkType", bulkType);
        request.addProperty("title", title);
        request.addProperty("message", message);
        request.addProperty("rangeFrom", rangeFrom);
        request.addProperty("rangeTo", rangeTo);
        request.addProperty("DateToSend", DateToSend);
        request.addProperty("requestCount", requestCount);
        request.addProperty("rowFrom", rowFrom);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetBulkCount(int branch, String rangeFrom, String rangeTo) {

        String METHOD_NAME = "GetBulkCount";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("branch", branch);
        request.addProperty("rangeFrom", rangeFrom);
        request.addProperty("rangeTo", rangeTo);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetBulkReceptions(int bulkId, int fromRows) {

        String METHOD_NAME = "GetBulkReceptions";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("bulkId", bulkId);
        request.addProperty("fromRows", fromRows);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetBulkStatus(int bulkId, int sent, int failed, byte status) {

        String METHOD_NAME = "GetBulkStatus";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("bulkId", bulkId);
        request.addProperty("sent", sent);
        request.addProperty("failed", failed);
        request.addProperty("status", status);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetTodaySent() {

        String METHOD_NAME = "GetTodaySent";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetTotalSent() {

        String METHOD_NAME = "GetTotalSent";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveBulk(int bulkId) {

        String METHOD_NAME = "RemoveBulk";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("bulkId", bulkId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendMultipleSMS(String[] to, String from, String[] text, boolean isflash, String udh,
                                  long[] recIds) {

        String METHOD_NAME = "SendMultipleSMS";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        String _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>";
        String _recIds = "<long>" + TextUtils.join("</long><long>", Collections.singleton(recIds)) + "</long>";
        //Use this to add parameters
        request.addProperty("to", _to);
        request.addProperty("from", from);
        request.addProperty("text", _text);
        request.addProperty("isflash", String.valueOf(isflash));
        request.addProperty("udh", udh);
        request.addProperty("recId", _recIds);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object UpdateBulkDelivery(int bulkId) {

        String METHOD_NAME = "UpdateBulkDelivery";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("bulkId", bulkId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    //schedule webservice
    public Object AddSchedule(String to, String from, String text, boolean isFlash, Date scheduleDateTime,
                              String period) {

        String METHOD_NAME = "AddSchedule";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("text", text);
        request.addProperty("isflash", String.valueOf(isFlash));
        request.addProperty("scheduleDateTime", scheduleDateTime);
        request.addProperty("period", period);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddMultipleSchedule(String[] to, String from, String[] text, boolean isFlash, Date[] scheduleDateTime, String period) {

        String METHOD_NAME = "AddMultipleSchedule";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        String _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>";
        String _date = "<dateTime>" + TextUtils.join("</dateTime><dateTime>", scheduleDateTime) + "</dateTime>";
        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", _to);
        request.addProperty("text", _text);
        request.addProperty("isflash", String.valueOf(isFlash));
        request.addProperty("scheduleDateTime", _date);
        request.addProperty("period", period);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object AddNewUsance(String to, String from, String text, boolean isFlash, int countrepeat,
                               Date scheduleEndDateTime, String periodType) {

        String METHOD_NAME = "AddNewUsance";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("text", text);
        request.addProperty("isflash", String.valueOf(isFlash));
        request.addProperty("countrepeat", countrepeat);
        request.addProperty("scheduleEndDateTime", scheduleEndDateTime);
        request.addProperty("periodType", periodType);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object GetScheduleStatus(int scheduleId) {

        String METHOD_NAME = "GetScheduleStatus";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("scheduleId", scheduleId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object RemoveSchedule(int scheduleId) {

        String METHOD_NAME = "RemoveSchedule";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("scheduleId", scheduleId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }



    //voice webservice
    public Object GetSendSMSWithSpeechTextStatus(long recId) {

        String METHOD_NAME = "GetSendSMSWithSpeechTextStatus";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("recId", recId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendBulkSpeechText(String title, String body, String receivers, String DateToSend, int repeatCount) {

        String METHOD_NAME = "SendBulkSpeechText";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("title", title);
        request.addProperty("body", body);
        request.addProperty("receivers", receivers);
        request.addProperty("DateToSend", DateToSend);
        request.addProperty("repeatCount", repeatCount);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendBulkVoiceSMS(String title, int voiceFileId, String receivers, String DateToSend, int repeatCount) {

        String METHOD_NAME = "SendBulkVoiceSMS";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("title", title);
        request.addProperty("voiceFileId", voiceFileId);
        request.addProperty("receivers", receivers);
        request.addProperty("DateToSend", DateToSend);
        request.addProperty("repeatCount", repeatCount);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendSMSWithSpeechText(String smsBody, String speechBody, String from, String to) {

        String METHOD_NAME = "SendSMSWithSpeechText";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("smsBody", smsBody);
        request.addProperty("speechBody", speechBody);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object SendSMSWithSpeechTextBySchduleDate(String smsBody, String speechBody, String from, String to,
                                                     Date scheduleDate) {

        String METHOD_NAME = "SendSMSWithSpeechTextBySchduleDate";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("to", to);
        request.addProperty("smsBody", smsBody);
        request.addProperty("speechBody", speechBody);
        request.addProperty("scheduleDate", scheduleDate);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
    public Object UploadVoiceFile(String title, String base64StringFile) {

        String METHOD_NAME = "UploadVoiceFile";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        //Use this to add parameters
        request.addProperty("title", title);
        request.addProperty("base64StringFile", base64StringFile);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }


    // v2
    public Object SendByBaseNumber3(String text, String to) {

        String METHOD_NAME = "SendByBaseNumber3";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("text", text);
        request.addProperty("to", to);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendByBaseNumber4(String text, String to, int bodyId, double smsPrice) {

        String METHOD_NAME = "SendByBaseNumber4";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("text", text);
        request.addProperty("to", to);
        request.addProperty("bodyId", String.valueOf(bodyId));
        request.addProperty("smsPrice", String.valueOf(smsPrice));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendOtp2(String to, String from, String code) {

        String METHOD_NAME = "SendOtp2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("to", to);
        request.addProperty("from", from);
        request.addProperty("code", code);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendSms2(String[] to, String from, String text, boolean isflash, String udh) {

        String METHOD_NAME = "SendSms2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        //Use this to add parameters
        request.addProperty("to", _to);
        request.addProperty("from", from);
        request.addProperty("text", text);
        request.addProperty("udh", udh);
        request.addProperty("isflash", String.valueOf(isflash));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SEND_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddContact2(String groupIds, String firstname, String lastname, String gender, String corporation, String mobilenumber) {

        String METHOD_NAME = "AddContact2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("groupIds", groupIds);
        request.addProperty("firstname", firstname);
        request.addProperty("lastname", lastname);
        request.addProperty("gender", gender);
        request.addProperty("corporation", corporation);
        request.addProperty("mobilenumber", mobilenumber);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddContactEvents(int contactId, String eventName, String eventType, String eventDate) {

        String METHOD_NAME = "AddContactEvents";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("eventName", eventName);
        request.addProperty("eventType", eventType);
        request.addProperty("eventDate", eventDate);
        request.addProperty("contactId", String.valueOf(contactId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object ChangeContact2(int contactId, String mobilenumber, String firstname, String lastname, String nickname, String corporation,
        String phone, String fax, String email, String gender, int province, int city, String address, String postalCode, String descriptions,
        int contactStatus, String birthdate
    ) {

        String METHOD_NAME = "ChangeContact2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("mobilenumber", mobilenumber);
        request.addProperty("firstname", firstname);
        request.addProperty("lastname", lastname);
        request.addProperty("nickname", nickname);
        request.addProperty("corporation", corporation);
        request.addProperty("phone", phone);
        request.addProperty("fax", fax);
        request.addProperty("email", email);
        request.addProperty("gender", gender);
        request.addProperty("address", address);
        request.addProperty("postalCode", postalCode);
        request.addProperty("descriptions", descriptions);
        request.addProperty("birthdate", birthdate);
        request.addProperty("contactId", String.valueOf(contactId));
        request.addProperty("province", String.valueOf(province));
        request.addProperty("city", String.valueOf(city));
        request.addProperty("contactStatus", String.valueOf(contactStatus));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object ChangeGroup(int groupId, String groupName, String Descriptions, boolean showToChilds, String groupStatus) {

        String METHOD_NAME = "ChangeGroup";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("groupName", groupName);
        request.addProperty("Descriptions", Descriptions);
        request.addProperty("groupStatus", groupStatus);
        request.addProperty("groupId", String.valueOf(groupId));
        request.addProperty("showToChilds", String.valueOf(showToChilds));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object RemoveContact2(int contactId, int groupId) {

        String METHOD_NAME = "RemoveContact2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("contactId", String.valueOf(contactId));
        request.addProperty("groupId", String.valueOf(groupId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object RemoveGroup(int groupId) {

        String METHOD_NAME = "RemoveGroup";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("groupId", String.valueOf(groupId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(CONTACTS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetOutBoxCount() {

        String METHOD_NAME = "GetOutBoxCount";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(RECEIVE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetMultipleSMS3Deliveries(long[] ids) {

        String METHOD_NAME = "GetMultipleSMS3Deliveries";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _ids = "<long>" + TextUtils.join("</long><long>", ids) + "</long>";
        request.addProperty("Id", _ids);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetSendBulk() {

        String METHOD_NAME = "GetSendBulk";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(ACTIONS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddNewUsance(String to, String from, String text, boolean isflash, String scheduleStartDateTime, int countrepeat,
        String scheduleEndDateTime, String periodType
    ) {

        String METHOD_NAME = "AddNewUsance";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("scheduleStartDateTime", scheduleStartDateTime);
        request.addProperty("scheduleEndDateTime", scheduleEndDateTime);
        request.addProperty("periodType", periodType);
        request.addProperty("to", to);
        request.addProperty("from", from);
        request.addProperty("text", text);
        request.addProperty("countrepeat", String.valueOf(countrepeat));
        request.addProperty("isflash", String.valueOf(isflash));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddScheduleSendByBaseNumber2(String text, String to, int bodyId, String scheduleDate) {

        String METHOD_NAME = "AddScheduleSendByBaseNumber2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("scheduleDate", scheduleDate);
        request.addProperty("text", text);
        request.addProperty("to", to);
        request.addProperty("bodyId", String.valueOf(bodyId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetScheduleDetails(int scheduleId) {

        String METHOD_NAME = "GetScheduleDetails";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("scheduleId", String.valueOf(scheduleId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object RemoveScheduleList(int[] scheduleIdList) {

        String METHOD_NAME = "RemoveScheduleList";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String ids = "<int>" + TextUtils.join("</int><int>", scheduleIdList) + "</int>";
        request.addProperty("scheduleIdList", ids);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SCHEDULE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetSendSpeechTextStatus(long recId) {

        String METHOD_NAME = "GetSendSpeechTextStatus";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("recId", String.valueOf(recId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetSendSpeechTextStatuses(long[] recIds) {

        String METHOD_NAME = "GetSendSpeechTextStatuses";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String ids = "<long>" + TextUtils.join("</long><long>", recIds) + "</long>";
        request.addProperty("recIds", ids);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendSpeechText(String text, String to) {

        String METHOD_NAME = "SendSpeechText";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("text", text);
        request.addProperty("to", to);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendVoiceOtp(String code, String to) {

        String METHOD_NAME = "SendVoiceOtp";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("to", to);
        request.addProperty("code", code);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(VOICE_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddNumberBulk(String from, String title, String message, String receivers, String DateToSend) {

        String METHOD_NAME = "AddNumberBulk";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("from", from);
        request.addProperty("title", title);
        request.addProperty("message", message);
        request.addProperty("DateToSend", DateToSend);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddNumberBulk2(String[] to, String from, String body) {

        String METHOD_NAME = "AddNumberBulk2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        //Use this to add parameters
        request.addProperty("body", body);
        request.addProperty("from", from);
        request.addProperty("to", _to);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetBulkDeliveries(long[] recIds) {

        String METHOD_NAME = "GetBulkDeliveries";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _recIds = "<long>" + TextUtils.join("</long><long>", recIds) + "</long>";
        //Use this to add parameters
        request.addProperty("recIds", _recIds);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetBulkDeliveries2(String recId) {

        String METHOD_NAME = "GetBulkDeliveries2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("recId", recId);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetBulkDetails(int bulkdId) {

        String METHOD_NAME = "GetBulkDetails";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("bulkdId", String.valueOf(bulkdId));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendSmsToContact(String message, String title, String from, String groupId, String dateToSend) {

        String METHOD_NAME = "SendSmsToContact";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("message", message);
        request.addProperty("title", title);
        request.addProperty("from", from);
        request.addProperty("groupId", groupId);
        request.addProperty("dateToSend", dateToSend);
        

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(NEWBULKS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetSmartSMSDeliveries(long[] ids) {

        String METHOD_NAME = "GetSmartSMSDeliveries";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _ids = "<long>" + TextUtils.join("</long><long>", ids) + "</long>";
        //Use this to add parameters
        request.addProperty("Id", _ids);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SMART_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetSmartSMSDetails(long id) {

        String METHOD_NAME = "GetSmartSMSDetails";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("Id", String.valueOf(id));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SMART_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendMultipleSmartSMS(String[] text, String[] to, String from, String fromSupportOne, String fromSupportTwo) {

        String METHOD_NAME = "SendMultipleSmartSMS";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _text = "<string>" + TextUtils.join("</string><string>", text) + "</string>";
        String _to = "<string>" + TextUtils.join("</string><string>", to) + "</string>";
        //Use this to add parameters
        request.addProperty("from", from);
        request.addProperty("fromSupportOne", fromSupportOne);
        request.addProperty("fromSupportTwo", fromSupportTwo);
        request.addProperty("text", _text);
        request.addProperty("to", _to);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SMART_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object SendSmartSMS(String text, String to, String from, String fromSupportOne, String fromSupportTwo) {

        String METHOD_NAME = "SendSmartSMS";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("from", from);
        request.addProperty("fromSupportOne", fromSupportOne);
        request.addProperty("fromSupportTwo", fromSupportTwo);
        request.addProperty("text", text);
        request.addProperty("to", to);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(SMART_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddBlackList(String number, int _type) {

        String METHOD_NAME = "AddBlackList";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        request.addProperty("number", number);
        request.addProperty("type", String.valueOf(_type));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object AddMobile(int listId, int _type, String[] mobileNumbers, boolean addBySms) {

        String METHOD_NAME = "AddMobile";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String _numbers = "<string>" + TextUtils.join("</string><string>", mobileNumbers) + "</string>";
        //Use this to add parameters
        request.addProperty("mobileNumbers", _numbers);
        request.addProperty("listId", String.valueOf(listId));
        request.addProperty("type", String.valueOf(_type));
        request.addProperty("addBySms", String.valueOf(addBySms));

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetBlackLists() {

        String METHOD_NAME = "GetBlackLists";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(BLACKLIST_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetEnExpireDate() {

        String METHOD_NAME = "GetEnExpireDate";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }

    public Object GetUserCredit2() {

        String METHOD_NAME = "GetUserCredit2";
        SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);

        String SOAP_ACTION = NAMESPACE + METHOD_NAME;
        SoapObject response = getXMLResult(USERS_URL, SOAP_ACTION, request);

        return response == null ? null : response.getProperty(0);
    }
}