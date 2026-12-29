package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import androidx.media3.common.C1848C;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.devsupport.InspectorFlags;
import com.ironsource.C5126m4;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* renamed from: xS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8438xS {

    /* renamed from: a */
    public final SharedPreferencesOnSharedPreferenceChangeListenerC7806oS f60377a;

    /* renamed from: b */
    public final Context f60378b;

    /* renamed from: c */
    public final C1320Ts f60379c;

    /* renamed from: d */
    public final OkHttpClient f60380d;

    /* renamed from: e */
    public final C0583Ir f60381e;

    /* renamed from: f */
    public final C11151gk1 f60382f;

    /* renamed from: g */
    public final String f60383g;

    /* renamed from: h */
    public C9568Qz0 f60384h;

    /* renamed from: i */
    public CxxInspectorPackagerConnection f60385i;

    public C8438xS(SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS, Context context, C1320Ts c1320Ts) {
        AbstractC10379bz0.m10865q(context, "applicationContext");
        AbstractC10379bz0.m10865q(c1320Ts, "packagerConnectionSettings");
        this.f60377a = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS;
        this.f60378b = context;
        this.f60379c = c1320Ts;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient build = builder.connectTimeout(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS, timeUnit).readTimeout(0L, timeUnit).writeTimeout(0L, timeUnit).build();
        this.f60380d = build;
        this.f60381e = new C0583Ir(build);
        this.f60382f = new C11151gk1(build);
        String packageName = context.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        this.f60383g = packageName;
    }

    /* renamed from: a */
    public static String m35750a(C8438xS c8438xS, String str, String str2, int i) {
        EnumC8172tS[] enumC8172tSArr = EnumC8172tS.f57701a;
        if ((i & 4) != 0) {
            str2 = c8438xS.f60379c.m7123Y();
        }
        String str3 = str2;
        SharedPreferences sharedPreferences = c8438xS.f60377a.f53997b;
        boolean z = sharedPreferences.getBoolean("js_dev_mode_debug", true);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((LinkedHashMap) c8438xS.f60379c.f15041e).entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            if (str5.length() != 0) {
                sb.append(C5126m4.j.f36035c + str4 + "=" + Uri.encode(str5));
            }
        }
        return String.format(Locale.US, "http://%s/%s.%s?platform=android&dev=%s&lazy=%s&minify=%s&app=%s&modulesOnly=%s&runModule=%s", Arrays.copyOf(new Object[]{str3, str, "bundle", Boolean.valueOf(z), Boolean.valueOf(z), Boolean.valueOf(sharedPreferences.getBoolean("js_minify_debug", false)), c8438xS.f60383g, "false", "true"}, 9)) + (InspectorFlags.getFuseboxEnabled() ? "&excludeSource=true&sourcePaths=url-server" : "") + ((Object) sb);
    }

    /* renamed from: b */
    public final String m35751b() {
        String format = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{this.f60383g, Settings.Secure.getString(this.f60378b.getContentResolver(), "android_id"), InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
            messageDigest.reset();
            try {
                Charset forName = Charset.forName(Constants.ENCODING);
                AbstractC10379bz0.m10864p(forName, "forName(...)");
                byte[] bytes = format.getBytes(forName);
                AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
                byte[] digest = messageDigest.digest(bytes);
                return String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(digest[0]), Byte.valueOf(digest[1]), Byte.valueOf(digest[2]), Byte.valueOf(digest[3]), Byte.valueOf(digest[4]), Byte.valueOf(digest[5]), Byte.valueOf(digest[6]), Byte.valueOf(digest[7]), Byte.valueOf(digest[8]), Byte.valueOf(digest[9]), Byte.valueOf(digest[10]), Byte.valueOf(digest[11]), Byte.valueOf(digest[12]), Byte.valueOf(digest[13]), Byte.valueOf(digest[14]), Byte.valueOf(digest[15]), Byte.valueOf(digest[16]), Byte.valueOf(digest[17]), Byte.valueOf(digest[18]), Byte.valueOf(digest[19])}, 20));
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError("This environment doesn't support UTF-8 encoding", e);
            }
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError("Could not get standard SHA-256 algorithm", e2);
        }
    }
}
