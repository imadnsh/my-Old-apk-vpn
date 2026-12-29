package com.safedk.android.analytics;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.services.core.fid.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinBridge {

    /* renamed from: A */
    private static final String f38598A = "ad_review_creative_id";

    /* renamed from: R */
    private static Context f38615R = null;

    /* renamed from: a */
    public static final String f38617a = "SafeDK";

    /* renamed from: b */
    public static final String f38618b = "v1/events";

    /* renamed from: c */
    public static final String f38619c = "v1/image_uploaded";

    /* renamed from: d */
    public static final String f38620d = "v1/resolved";

    /* renamed from: e */
    public static final String f38621e = "v1/file_uploaded";

    /* renamed from: f */
    public static final String f38622f = "v1/vf_uploaded";

    /* renamed from: g */
    public static final String f38623g = "platform";

    /* renamed from: h */
    public static final String f38624h = "package";

    /* renamed from: i */
    public static final String f38625i = "android";

    /* renamed from: j */
    public static final String f38626j = "body";

    /* renamed from: l */
    private static final String f38628l = "AppLovinBridge";

    /* renamed from: m */
    private static final String f38629m = "max_ad_events";

    /* renamed from: n */
    private static final String f38630n = "safedk_init";

    /* renamed from: o */
    private static final String f38631o = "send_http_request";

    /* renamed from: p */
    private static final String f38632p = "receive_http_response";

    /* renamed from: q */
    private static final String f38633q = "safedk_ad_info";

    /* renamed from: r */
    private static final String f38634r = "max_revenue_events";

    /* renamed from: s */
    private static final String f38635s = "url";

    /* renamed from: t */
    private static final String f38636t = "backup_url";

    /* renamed from: u */
    private static final String f38637u = "post_body";

    /* renamed from: v */
    private static final String f38638v = "report";

    /* renamed from: w */
    private static final String f38639w = "metadata";

    /* renamed from: x */
    private static final String f38640x = "events";

    /* renamed from: y */
    private static final String f38641y = "public";

    /* renamed from: z */
    private static final String f38642z = "private";

    /* renamed from: B */
    private static String f38599B = "https://edge.safedk.com/v1/events";

    /* renamed from: C */
    private static String f38600C = "https://edge.safedk.com/v1/events";

    /* renamed from: D */
    private static String f38601D = "https://edge.safedk.com/v1/image_uploaded";

    /* renamed from: E */
    private static String f38602E = "https://edge.safedk.com/v1/image_uploaded";

    /* renamed from: F */
    private static String f38603F = "https://edge.safedk.com/v1/vf_uploaded";

    /* renamed from: G */
    private static String f38604G = "https://edge.safedk.com/v1/vf_uploaded";

    /* renamed from: H */
    private static String f38605H = "https://edge.safedk.com/v1/resolved";

    /* renamed from: I */
    private static String f38606I = "https://edge.safedk.com/v1/resolved";

    /* renamed from: J */
    private static String f38607J = "https://edge.safedk.com/v1/file_uploaded";

    /* renamed from: K */
    private static String f38608K = "https://edge.safedk.com/v1/file_uploaded";

    /* renamed from: L */
    private static final String[] f38609L = {"platform"};

    /* renamed from: M */
    private static final String[] f38610M = {"sdk_uuid", "impression_id", "ad_format_type", "timestamp"};

    /* renamed from: N */
    private static final String[] f38611N = {FileUploadManager.f38892c};

    /* renamed from: O */
    private static final String[] f38612O = {"file"};

    /* renamed from: P */
    private static final String[] f38613P = {FileUploadManager.f38891b};

    /* renamed from: Q */
    private static final HashMap<String, ArrayList<InterfaceC5522b>> f38614Q = new HashMap<>();

    /* renamed from: S */
    private static AppLovinCommunicator f38616S = null;

    /* renamed from: k */
    static AppLovinCommunicatorSubscriber f38627k = new AppLovinCommunicatorSubscriber() { // from class: com.safedk.android.analytics.AppLovinBridge.1
        @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
        public void onMessageReceived(AppLovinCommunicatorMessage message) {
            Logger.m26788d(AppLovinBridge.f38628l, "Response received ", message.getMessageData(), ", topic=", message.getTopic(), ", url=", message.getMessageData().getString("url"));
            Bundle messageData = message.getMessageData();
            String string = message.getMessageData().getString("url");
            if (string.endsWith(AppLovinBridge.f38618b)) {
                AppLovinBridge.m25194b(AppLovinBridge.f38618b, messageData.getBundle("body"));
            } else if (string.endsWith(AppLovinBridge.f38619c)) {
                AppLovinBridge.m25194b(AppLovinBridge.f38619c, messageData.getBundle("body"));
            } else if (string.endsWith(AppLovinBridge.f38620d)) {
                AppLovinBridge.m25194b(AppLovinBridge.f38620d, messageData.getBundle("body"));
            }
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorEntity
        public String getCommunicatorId() {
            return AppLovinBridge.f38617a;
        }
    };

    public static void init(Context context) {
        f38615R = context;
        registerToReceiveResponse(f38627k);
    }

    public static void receiveEdgeUrls(String url, String backupUrl) {
        Logger.m26788d(f38628l, "receive edge urls, url=", url, ", backupUrl=", backupUrl);
        if (!TextUtils.isEmpty(url)) {
            f38599B = url + "/" + f38618b;
            Logger.m26788d(f38628l, "receive edge urls, BrandSafetyReportUrl updated to ", f38599B);
            f38601D = url + "/" + f38619c;
            Logger.m26788d(f38628l, "receive edge urls, ImageUploadedUrl updated to ", f38601D);
            f38605H = url + "/" + f38620d;
            Logger.m26788d(f38628l, "receive edge urls, ResolvedUrl updated to ", f38605H);
            f38607J = url + "/" + f38621e;
            Logger.m26788d(f38628l, "receive edge urls, FileUploadedUrl updated to ", f38607J);
            f38603F = url + "/" + f38622f;
            Logger.m26788d(f38628l, "receive edge urls, VideoFrameUploadedUrl updated to ", f38603F);
        }
        if (!TextUtils.isEmpty(backupUrl)) {
            f38600C = backupUrl + "/" + f38618b;
            Logger.m26788d(f38628l, "Backup BrandSafetyReportUrl updated to ", f38600C);
            f38602E = backupUrl + "/" + f38619c;
            Logger.m26788d(f38628l, "Backup ImageUploadedUrl updated to ", f38602E);
            f38606I = backupUrl + "/" + f38620d;
            Logger.m26788d(f38628l, "Backup ResolvedUrl updated to ", f38606I);
            f38608K = backupUrl + "/" + f38621e;
            Logger.m26788d(f38628l, "Backup FileUploadUrl updated to ", f38608K);
            f38604G = backupUrl + "/" + f38622f;
            Logger.m26788d(f38628l, "Backup VideoFrameUploadedUrl updated to ", f38604G);
        }
    }

    public static AppLovinCommunicator getApplovinCommunicator() {
        if (f38616S != null) {
            return f38616S;
        }
        Object obj = null;
        try {
            Logger.m26788d(f38628l, "get communicator: current applovin sdk is: ", AppLovinSdk.VERSION);
            Class<?> cls = Class.forName("com.applovin.communicator.AppLovinCommunicator");
            try {
                f38616S = (AppLovinCommunicator) cls.getMethod(Constants.GET_INSTANCE, Context.class).invoke(null, f38615R);
                obj = "Context";
            } catch (Throwable th) {
                f38616S = (AppLovinCommunicator) cls.getMethod(Constants.GET_INSTANCE, new Class[0]).invoke(null, new Object[0]);
                obj = "empty";
            }
        } catch (Throwable th2) {
            Logger.m26788d(f38628l, "Failed to initialize AppLovinCommunicator", th2);
        }
        Logger.m26788d(f38628l, "get communicator: returned: ", f38616S, " with overload: ", obj);
        return f38616S;
    }

    /* renamed from: a */
    static void m25191a(ArrayList<Bundle> arrayList, AppLovinCommunicatorPublisher appLovinCommunicatorPublisher) {
        Logger.printFullVerboseLog(f38628l, "report stats events start ", Integer.valueOf(arrayList.size()), " events. edgeUrl=", f38599B, ", events : ", arrayList);
        Bundle bundle = new Bundle();
        bundle.putString("url", f38599B);
        bundle.putString(f38636t, f38600C);
        Bundle bundle2 = new Bundle();
        Bundle m26658b = SafeDK.getInstance().m25150x().m26658b();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        Iterator<Bundle> it = arrayList.iterator();
        while (it.hasNext()) {
            Bundle next = it.next();
            if (("impression".equals(next.getString(StatsEvent.f40761z)) && m25193a(next, f38610M, "stats event")) || !m25192a(next)) {
                Logger.m26788d(f38628l, "report stats events, skipping event with missing fields.");
            } else {
                Bundle bundle3 = new Bundle(next);
                bundle3.remove("event_id");
                arrayList2.add(bundle3);
            }
        }
        if (arrayList2.isEmpty() || m25193a(m26658b, f38609L, f38639w)) {
            Logger.m26788d(f38628l, "report stats events not completed. there are missing fields.");
            return;
        }
        bundle2.putBundle(f38639w, m26658b);
        bundle2.putParcelableArrayList("events", arrayList2);
        Bundle bundle4 = new Bundle();
        bundle4.putBundle("report", bundle2);
        bundle.putBundle(f38637u, bundle4);
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle, f38631o, appLovinCommunicatorPublisher);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "could not get communicator");
        } else {
            Logger.m26788d(f38628l, "publishing message with ", Integer.valueOf(arrayList.size()), " events");
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    public static Bundle initHttpRequestBundle(String httpRequestUrl, String httpRequestBackupUrl, Bundle data) {
        Bundle bundle = new Bundle();
        bundle.putString("url", httpRequestUrl);
        bundle.putString(f38636t, httpRequestBackupUrl);
        bundle.putBundle(f38637u, data);
        return bundle;
    }

    public static void reportImageUploadEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.m26788d(f38628l, "report image upload event start. Data=", data);
        Bundle m26658b = SafeDK.getInstance().m25150x().m26658b();
        data.putBundle(f38639w, m26658b);
        if (m25193a(data, f38611N, "image uploaded") || m25193a(m26658b, f38609L, f38639w)) {
            Logger.m26788d(f38628l, "report image upload event not completed. there are missing fields.");
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(initHttpRequestBundle(f38601D, f38602E, data), f38631o, callback);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "could not get communicator");
        } else {
            Logger.m26788d(f38628l, "publishing message. body=", data);
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    public static void reportVideoFrameUploadEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.m26788d(f38628l, "report video frame upload event - start. Data=", data);
        data.putBundle(f38639w, SafeDK.getInstance().m25150x().m26658b());
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(initHttpRequestBundle(f38603F, f38604G, data), f38631o, callback);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "report video frame upload event - could not get communicator");
        } else {
            Logger.m26788d(f38628l, "report video frame upload event - publishing message. body=", data);
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    public static void reportFileUploadEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.m26788d(f38628l, "report File upload event start. Data=", data);
        data.putString("sdk_key", SafeDK.getInstance().m25150x().m26657a());
        Bundle m26658b = SafeDK.getInstance().m25150x().m26658b();
        data.putBundle(f38639w, m26658b);
        if (m25193a(data, f38612O, "file uploaded") || m25193a(m26658b, f38609L, f38639w)) {
            Logger.m26788d(f38628l, "report File upload event not completed. there are missing fields.");
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(initHttpRequestBundle(f38607J, f38608K, data), f38631o, callback);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "could not get communicator");
        } else {
            Logger.m26788d(f38628l, "publishing message. body=", data);
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    public static void reportClickUrlResolvedEvent(Bundle data, AppLovinCommunicatorPublisher callback) {
        Logger.m26788d(f38628l, "report click url resolved event start");
        Bundle m26658b = SafeDK.getInstance().m25150x().m26658b();
        data.putBundle(f38639w, m26658b);
        if (m25193a(data, f38613P, "resolved") || m25193a(m26658b, f38609L, f38639w)) {
            Logger.m26788d(f38628l, "report image upload event not completed. there are missing fields.");
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(initHttpRequestBundle(f38605H, f38606I, data), f38631o, callback);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "could not get communicator");
        } else {
            Logger.m26788d(f38628l, "publishing message. body=", data);
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    public static void reportMaxCreativeId(Bundle appLovinMaxBundle, String creativeId, AppLovinCommunicatorPublisher callback) {
        Logger.m26788d(f38628l, "report max creative ID start, creative ID=", creativeId, ", appLovin max bundle=", appLovinMaxBundle.toString());
        Bundle bundle = new Bundle();
        bundle.putString(f38598A, creativeId);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(f38641y, bundle);
        bundle2.putBundle(f38642z, appLovinMaxBundle);
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = new AppLovinCommunicatorMessage(bundle2, f38633q, callback);
        AppLovinCommunicator applovinCommunicator = getApplovinCommunicator();
        if (applovinCommunicator == null) {
            Logger.m26788d(f38628l, "could not get communicator");
        } else {
            Logger.m26788d(f38628l, "report max creative ID, publishing message. body=", bundle2);
            applovinCommunicator.getMessagingService().publish(appLovinCommunicatorMessage);
        }
    }

    /* renamed from: a */
    private static boolean m25192a(Bundle bundle) {
        return SdksMapping.getSdkPackageByPackageUUID(bundle.getString("sdk_uuid")) != null;
    }

    /* renamed from: a */
    private static boolean m25193a(Bundle bundle, String[] strArr, String str) {
        if (strArr != null) {
            HashSet hashSet = new HashSet();
            for (String str2 : strArr) {
                if (!bundle.containsKey(str2)) {
                    hashSet.add(str2);
                } else {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && TextUtils.isEmpty((String) obj)) {
                        hashSet.add(str2);
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                Logger.m26788d(f38628l, "missing fields in ", str, " data: ", hashSet);
                return true;
            }
        }
        return false;
    }

    public static void registerToReceiveMaxEvents(AppLovinCommunicatorSubscriber subscriber) {
        m25189a(subscriber, f38629m);
    }

    public static void registerToReceiveResponse(AppLovinCommunicatorSubscriber subscriber) {
        m25189a(subscriber, f38632p);
    }

    public static void registerToReceiveSafeDKSettings(AppLovinCommunicatorSubscriber subscriber) {
        m25189a(subscriber, f38630n);
    }

    public static void registerToReceiveMaxRevenueEvents(AppLovinCommunicatorSubscriber subscriber) {
        m25189a(subscriber, f38634r);
    }

    /* renamed from: a */
    private static void m25189a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        if (getApplovinCommunicator() != null) {
            getApplovinCommunicator().subscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
        } else {
            Logger.m26788d(f38628l, "could not register - communicator is null");
        }
    }

    public static void registerListener(String requestName, InterfaceC5522b listener) {
        try {
            Logger.m26788d(f38628l, "register listener started, request name=", requestName);
            if (!f38614Q.containsKey(requestName)) {
                Logger.m26788d(f38628l, "register listener, listener list created for request name=", requestName);
                f38614Q.put(requestName, new ArrayList<>());
            }
            ArrayList<InterfaceC5522b> arrayList = f38614Q.get(requestName);
            Logger.m26788d(f38628l, "register listener, listener added for request name=", requestName, ",", listener);
            arrayList.add(listener);
        } catch (Throwable th) {
            Logger.m26790e(f38628l, "register listener failed. request name:", requestName, ", listener: ", listener, th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25194b(String str, Bundle bundle) {
        try {
            Logger.m26788d(f38628l, "notify listeners started, request name=", str, ", data=", bundle);
            ArrayList<InterfaceC5522b> arrayList = f38614Q.get(str);
            if (arrayList != null) {
                Iterator<InterfaceC5522b> it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC5522b next = it.next();
                    Logger.m26788d(f38628l, "Invoking handler for request name '", str, "', Bundle : ", bundle);
                    next.mo25234a(str, bundle);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f38628l, "Failed to read response", th);
        }
    }
}
