package p000;

import android.content.Context;
import android.location.Location;
import android.net.TrafficStats;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tz2 {

    /* renamed from: r */
    public static Tz2 f15109r;

    /* renamed from: a */
    public Thread f15110a = null;

    /* renamed from: b */
    public Thread f15111b = null;

    /* renamed from: c */
    public Config f15112c = null;

    /* renamed from: d */
    public Context f15113d = null;

    /* renamed from: e */
    public Location f15114e = null;

    /* renamed from: f */
    public volatile double f15115f = -1.0d;

    /* renamed from: g */
    public volatile double f15116g = -1.0d;

    /* renamed from: h */
    public volatile ArrayList f15117h = new ArrayList();

    /* renamed from: i */
    public volatile ArrayList f15118i = new ArrayList();

    /* renamed from: j */
    public volatile boolean f15119j = false;

    /* renamed from: k */
    public volatile ArrayList f15120k = new ArrayList();

    /* renamed from: l */
    public volatile ArrayList f15121l = new ArrayList();

    /* renamed from: m */
    public volatile boolean f15122m = false;

    /* renamed from: n */
    public long f15123n = 0;

    /* renamed from: o */
    public long f15124o = 0;

    /* renamed from: p */
    public long f15125p = 0;

    /* renamed from: q */
    public long f15126q = 0;

    /* renamed from: a */
    public static double m7206a(Tz2 tz2, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += ((Double) it.next()).doubleValue();
            }
            double size = d / arrayList.size();
            if (size >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return size;
            }
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: b */
    public static Tz2 m7207b() {
        if (f15109r == null) {
            synchronized (Tz2.class) {
                try {
                    if (f15109r == null) {
                        f15109r = new Tz2();
                    }
                } finally {
                }
            }
        }
        return f15109r;
    }

    /* renamed from: c */
    public static boolean m7208c(double d, String str) {
        if (d >= 0.064d || !("GPRS".contentEquals(str) || "EDGE".contentEquals(str) || "CDMA".contentEquals(str) || "1xRTT".contentEquals(str) || "IDEN".contentEquals(str) || "GSM".contentEquals(str))) {
            return (d < 0.128d && ("UMTS".contentEquals(str) || "EVDO_0".contentEquals(str) || "EVDO_A".contentEquals(str) || "HSUPA".contentEquals(str) || "HSDPA".contentEquals(str) || "EVDO_B".contentEquals(str) || "EHRPD".contentEquals(str) || "HSPAP".contentEquals(str) || "HSPA".contentEquals(str) || "TD_SCDMA".contentEquals(str))) || d < 0.384d;
        }
        return true;
    }

    /* renamed from: d */
    public final synchronized void m7209d() {
        this.f15119j = false;
        this.f15117h.clear();
        this.f15118i.clear();
    }

    /* renamed from: e */
    public final synchronized ArrayList m7210e() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f15117h);
        this.f15117h.clear();
        return arrayList;
    }

    /* renamed from: f */
    public final synchronized ArrayList m7211f() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f15118i);
        this.f15118i.clear();
        return arrayList;
    }

    /* renamed from: g */
    public final void m7212g() {
        try {
            this.f15123n = TrafficStats.getTotalRxBytes();
            this.f15124o = TrafficStats.getTotalTxBytes();
            this.f15125p = TrafficStats.getMobileRxBytes();
            this.f15126q = TrafficStats.getMobileTxBytes();
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }
}
