package p000;

import android.content.Context;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class B00 {

    /* renamed from: c */
    public static final A00 f741c = new A00();

    /* renamed from: d */
    public static final List f742d;

    /* renamed from: e */
    public static final List f743e;

    /* renamed from: f */
    public static final ArrayList f744f;

    /* renamed from: g */
    public static final ArrayList f745g;

    /* renamed from: h */
    public static final ArrayList f746h;

    /* renamed from: i */
    public static final List f747i;

    /* renamed from: j */
    public static final List f748j;

    /* renamed from: a */
    public final Context f749a;

    /* renamed from: b */
    public final Function1 f750b;

    static {
        List m7484S = Uv2.m7484S("nox", "ldplayer", "tencent", "bluestacks");
        f742d = m7484S;
        f743e = Uv2.m7484S("generic", "unknown");
        List list = m7484S;
        f744f = AbstractC8207tz.m34810f1(list, Uv2.m7484S("google_sdk", "Emulator", "Android SDK built for x86"));
        f745g = AbstractC8207tz.m34810f1(list, Uv2.m7483R("Genymotion"));
        f746h = AbstractC8207tz.m34810f1(list, Uv2.m7484S("goldfish", "ranchu", "vbox86"));
        f747i = Uv2.m7484S("generic", "tencent");
        f748j = Uv2.m7484S("sdk", "vbox86p", "bluestacks");
    }

    public B00(ReactApplicationContext reactApplicationContext) {
        C1391V c1391v = new C1391V(1, f741c, A00.class, "readSystemProperty", "readSystemProperty(Ljava/lang/String;)Ljava/lang/String;", 0, 5);
        this.f749a = reactApplicationContext;
        this.f750b = c1391v;
    }

    /* renamed from: a */
    public static boolean m421a() {
        return A00.m18a(Build.FINGERPRINT, f743e) || A00.m18a(Build.MODEL, f744f) || A00.m18a(Build.MANUFACTURER, f745g) || A00.m18a(Build.HARDWARE, f746h) || A00.m18a(Build.BRAND, f747i) || A00.m18a(Build.PRODUCT, f748j);
    }
}
