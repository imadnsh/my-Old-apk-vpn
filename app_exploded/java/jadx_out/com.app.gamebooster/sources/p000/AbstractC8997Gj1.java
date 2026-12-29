package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.app.gamebooster.MainActivity;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: Gj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC8997Gj1 {

    /* renamed from: a */
    public static final Object f5199a = new Object();

    /* renamed from: b */
    public static final Set f5200b = AbstractC7626li.m32280R0(new String[]{"onesignal", "mgm-local", "local-scheduled"});

    /* renamed from: c */
    public static final Set f5201c = AbstractC7626li.m32280R0(new String[]{"promotional", "system", "alert", Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH});

    /* renamed from: a */
    public static PendingIntent m2778a(Context context, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        List list;
        AbstractC10379bz0.m10865q(context, "context");
        if (m2783f(str) == null) {
            throw new IllegalArgumentException("Notification id is required.");
        }
        if (m2783f(str2) == null) {
            throw new IllegalArgumentException("Notification owner is required.");
        }
        if (!f5200b.contains(str3)) {
            throw new IllegalArgumentException("Notification source is invalid.");
        }
        if (!f5201c.contains(str4)) {
            throw new IllegalArgumentException("Notification type is invalid.");
        }
        if (m2783f(str5) == null) {
            throw new IllegalArgumentException("Notification title is required.");
        }
        if (m2783f(str6) == null) {
            throw new IllegalArgumentException("Notification body is required.");
        }
        if (!m2782e(str7)) {
            throw new IllegalArgumentException("Notification deeplink is unsafe.");
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        byte[] m2780c = m2780c("tap", str2, str);
        if (16 >= m2780c.length) {
            list = AbstractC7626li.m32277O0(m2780c);
        } else {
            ArrayList arrayList = new ArrayList(16);
            int i2 = 0;
            for (byte b : m2780c) {
                arrayList.add(Byte.valueOf(b));
                i2++;
                if (i2 == 16) {
                    break;
                }
            }
            list = arrayList;
        }
        intent.setAction("com.app.gamebooster.action.OWNED_LOCAL_NOTIFICATION_TAP:" + AbstractC8207tz.m34802X0(list, "", null, null, new SB0(20), 30));
        intent.setFlags(603979776);
        intent.putExtra("app_notification_id", str);
        intent.putExtra("app_notification_owner_user_id", str2);
        intent.putExtra("app_notification_source", str3);
        intent.putExtra("app_notification_type", str4);
        intent.putExtra("app_notification_title", str5);
        intent.putExtra("app_notification_body", str6);
        intent.putExtra("app_notification_deeplink", str7);
        intent.putExtra("app_notification_delivered_at_ms", System.currentTimeMillis());
        intent.putExtra("app_notification_installation_secret", m2781d(context));
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592);
        AbstractC10379bz0.m10864p(activity, "getActivity(...)");
        return activity;
    }

    /* renamed from: b */
    public static void m2779b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        synchronized (f5199a) {
            context.getApplicationContext().getSharedPreferences("owned_local_notification_taps", 0).edit().remove("pending_payload_v1").commit();
        }
    }

    /* renamed from: c */
    public static byte[] m2780c(String str, String str2, String str3) {
        MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
        byte[] bytes = (str + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + str2 + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + str3).getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC10379bz0.m10864p(digest, "digest(...)");
        return digest;
    }

    /* renamed from: d */
    public static String m2781d(Context context) {
        String uuid;
        synchronized (f5199a) {
            try {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("owned_local_notification_taps", 0);
                String string = sharedPreferences.getString("installation_secret_v1", null);
                if (string != null) {
                    uuid = string.length() > 0 ? string : null;
                    if (uuid == null) {
                    }
                }
                uuid = UUID.randomUUID().toString();
                sharedPreferences.edit().putString("installation_secret_v1", uuid).commit();
                AbstractC10379bz0.m10864p(uuid, "also(...)");
            } catch (Throwable th) {
                throw th;
            }
        }
        return uuid;
    }

    /* renamed from: e */
    public static boolean m2782e(String str) {
        String str2;
        String host;
        if (str.length() != 0) {
            try {
                Uri parse = Uri.parse(str);
                String scheme = parse.getScheme();
                if (scheme != null) {
                    str2 = scheme.toLowerCase(Locale.ROOT);
                    AbstractC10379bz0.m10864p(str2, "toLowerCase(...)");
                } else {
                    str2 = null;
                }
                if (AbstractC10379bz0.m10859k(str2, "app")) {
                    return E12.m1735v0(str, "app://", true);
                }
                if (!AbstractC10379bz0.m10859k(str2, "https") || (host = parse.getHost()) == null || AbstractC13814x12.m35599K0(host) || parse.getUserInfo() != null) {
                    return false;
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public static String m2783f(String str) {
        String obj;
        if (str == null || (obj = AbstractC13814x12.m35628n1(str).toString()) == null || obj.length() <= 0) {
            return null;
        }
        return obj;
    }

    /* renamed from: g */
    public static int m2784g(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "namespace");
        if (m2783f(str) == null) {
            throw new IllegalArgumentException("Notification namespace is required.");
        }
        if (m2783f(str2) == null) {
            throw new IllegalArgumentException("Notification owner is required.");
        }
        if (m2783f(str3) == null) {
            throw new IllegalArgumentException("Notification id is required.");
        }
        byte[] m2780c = m2780c(str, str2, str3);
        int i = ((m2780c[3] & 255) | ((m2780c[0] & 255) << 24) | ((m2780c[1] & 255) << 16) | ((m2780c[2] & 255) << 8)) & Integer.MAX_VALUE;
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
