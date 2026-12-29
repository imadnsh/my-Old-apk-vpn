package p000;

import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Pair;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: t92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC13186t92 {
    /* renamed from: a */
    public static int m34583a(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown enum value: "));
        }
    }

    /* renamed from: b */
    public static int m34584b(int i, int i2, double d) {
        return (Double.hashCode(d) + i) * i2;
    }

    /* renamed from: c */
    public static int m34585c(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    /* renamed from: d */
    public static int m34586d(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    /* renamed from: e */
    public static int m34587e(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    /* renamed from: f */
    public static C2548c5 m34588f(String str, long j, TimeUnit timeUnit) {
        return C2548c5.m11994a(str, Long.valueOf(timeUnit.toMillis(j)));
    }

    /* renamed from: g */
    public static WritableMap m34589g(WritableMap writableMap, String str, String str2, String str3) {
        AbstractC10379bz0.m10864p(writableMap, str);
        WritableMap createMap = Arguments.createMap();
        createMap.putString(str2, str3);
        return createMap;
    }

    /* renamed from: h */
    public static ClassCastException m34590h(int i, ArrayList arrayList) {
        arrayList.get(i).getClass();
        return new ClassCastException();
    }

    /* renamed from: i */
    public static String m34591i(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    /* renamed from: j */
    public static String m34592j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* renamed from: k */
    public static StringBuilder m34593k(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* renamed from: l */
    public static HashMap m34594l(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, str2);
        return hashMap;
    }

    /* renamed from: m */
    public static JSONArray m34595m(String str, JSONObject jSONObject) {
        return JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
    }

    /* renamed from: n */
    public static JSONObject m34596n(C2648m5 c2648m5, String str) {
        return c2648m5.m13023a(str, new JSONObject());
    }

    /* renamed from: o */
    public static void m34597o(int i, int i2, int i3, HashMap hashMap, String str) {
        hashMap.put(str, Integer.valueOf(Color.rgb(i, i2, i3)));
    }

    /* renamed from: p */
    public static void m34598p(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    /* renamed from: q */
    public static /* synthetic */ void m34599q(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: r */
    public static void m34600r(String str, String str2, C2803p c2803p, String str3) {
        c2803p.m15050a(str3, str + str2);
    }

    /* renamed from: s */
    public static void m34601s(StringBuilder sb, String str, C2803p c2803p, String str2) {
        sb.append(str);
        c2803p.m15050a(str2, sb.toString());
    }

    /* renamed from: t */
    public static void m34602t(ArrayList arrayList, String str, String str2) {
        arrayList.add(new Pair(str, str2));
    }

    /* renamed from: u */
    public static boolean m34603u(InterfaceC7592lC interfaceC7592lC, String str, C9009Gp1 c9009Gp1, String str2, C9009Gp1 c9009Gp12) {
        AbstractC10379bz0.m10865q(interfaceC7592lC, str);
        AbstractC10379bz0.m10865q(c9009Gp1, str2);
        return interfaceC7592lC.mo3509e(c9009Gp12);
    }

    /* renamed from: v */
    public static /* synthetic */ int m34604v(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("sharp")) {
            return 1;
        }
        if (str.equals("smooth")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant com.horcrux.svg.TextProperties.TextPathMidLine.".concat(str));
    }
}
