package p000;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import com.onesignal.common.AndroidUtils;
import java.util.ArrayList;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: ta1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13243ta1 {

    /* renamed from: a */
    public static final C13243ta1 f57823a = new C13243ta1();

    private C13243ta1() {
    }

    /* renamed from: a */
    public static boolean m34654a(Context context, String str) {
        NotificationChannel notificationChannel;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            if (!new C9571Ra1(context).f13220b.areNotificationsEnabled()) {
                return false;
            }
            if (str == null || (notificationChannel = m34658e(context).getNotificationChannel(str)) == null) {
                return true;
            }
            return notificationChannel.getImportance() != 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static N91 m34655b(JSONArray jSONArray, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(jSONArray, "jsonArray");
        int length = jSONArray.length();
        int optInt = jSONArray.optJSONObject(0).optInt("androidNotificationId");
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        JSONObject jSONObject = null;
        String str = null;
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
                if (str == null && jSONObject.has("actionId")) {
                    str = jSONObject.optString("actionId", null);
                }
                if (z) {
                    z = false;
                } else {
                    arrayList.add(new H91(jSONObject, interfaceC11817kp0));
                }
            } catch (Throwable th) {
                PS0.m5635b("Error parsing JSON item " + i + IOUtils.DIR_SEPARATOR_UNIX + length + " for callback.", th);
            }
        }
        AbstractC10379bz0.m10862n(jSONObject);
        H91 h91 = new H91(arrayList, jSONObject, optInt, interfaceC11817kp0);
        return new N91(h91, new O91(str, h91.f5522n));
    }

    /* renamed from: c */
    public static StatusBarNotification[] m34656c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        StatusBarNotification[] statusBarNotificationArr = new StatusBarNotification[0];
        try {
            StatusBarNotification[] activeNotifications = m34658e(context).getActiveNotifications();
            AbstractC10379bz0.m10864p(activeNotifications, "getActiveNotifications(...)");
            return activeNotifications;
        } catch (Throwable unused) {
            return statusBarNotificationArr;
        }
    }

    /* renamed from: d */
    public static String m34657d(H91 h91) {
        String str;
        String str2 = h91.f5513e;
        if ((str2 == null || str2.length() != 0) && ((str = h91.f5514f) == null || str.length() != 0)) {
            return h91.f5513e + " - " + h91.f5514f;
        }
        String str3 = h91.f5515g;
        if (str3 == null) {
            return "";
        }
        AbstractC10379bz0.m10862n(str3);
        String substring = str3.substring(0, Math.min(10, str3.length()));
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: e */
    public static NotificationManager m34658e(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Object systemService = context.getSystemService("notification");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    /* renamed from: f */
    public static Uri m34659f(Context context, String str) {
        int identifier;
        AbstractC10379bz0.m10865q(context, "context");
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        AndroidUtils.f38450a.getClass();
        if (AndroidUtils.m24985g(str) && (identifier = resources.getIdentifier(str, "raw", packageName)) != 0) {
            return Uri.parse("android.resource://" + packageName + IOUtils.DIR_SEPARATOR_UNIX + identifier);
        }
        int identifier2 = resources.getIdentifier("onesignal_default_sound", "raw", packageName);
        if (identifier2 == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + packageName + IOUtils.DIR_SEPARATOR_UNIX + identifier2);
    }

    /* renamed from: g */
    public static boolean m34660g(StatusBarNotification statusBarNotification) {
        AbstractC10379bz0.m10865q(statusBarNotification, "notif");
        return (statusBarNotification.getNotification().flags & 512) != 0;
    }

    /* renamed from: h */
    public static long[] m34661h(JSONObject jSONObject) {
        JSONArray jSONArray;
        AbstractC10379bz0.m10865q(jSONObject, "fcmBundle");
        try {
            Object opt = jSONObject.opt("vib_pt");
            if (opt instanceof String) {
                jSONArray = new JSONArray((String) opt);
            } else {
                AbstractC10379bz0.m10863o(opt, "null cannot be cast to non-null type org.json.JSONArray");
                jSONArray = (JSONArray) opt;
            }
            long[] jArr = new long[jSONArray.length()];
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArray.optLong(i);
            }
            return jArr;
        } catch (JSONException unused) {
            return null;
        }
    }
}
