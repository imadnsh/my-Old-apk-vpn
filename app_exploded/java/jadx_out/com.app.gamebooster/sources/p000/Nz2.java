package p000;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.net.nntp.NNTPReply;
import retrofit2.Response;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Nz2 {

    /* renamed from: a */
    public String f10567a;

    /* renamed from: b */
    public long f10568b;

    /* renamed from: c */
    public long f10569c;

    /* renamed from: d */
    public double f10570d;

    /* renamed from: e */
    public double f10571e;

    /* renamed from: f */
    public boolean f10572f;

    /* renamed from: g */
    public boolean f10573g;

    /* renamed from: h */
    public boolean f10574h;

    /* renamed from: i */
    public long f10575i;

    /* renamed from: j */
    public double f10576j;

    /* renamed from: k */
    public String f10577k;

    /* renamed from: l */
    public String f10578l;

    /* renamed from: m */
    public double f10579m;

    /* renamed from: n */
    public double f10580n;

    /* renamed from: o */
    public int f10581o;

    /* renamed from: p */
    public int f10582p;

    /* renamed from: q */
    public long f10583q;

    /* renamed from: r */
    public long f10584r;

    /* renamed from: s */
    public long f10585s;

    /* renamed from: t */
    public long f10586t;

    /* renamed from: u */
    public long f10587u;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m5086a(android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nz2.m5086a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public static String m5087b(String str, long j) {
        StringBuilder sb = new StringBuilder();
        long currentTimeMillis = System.currentTimeMillis();
        Nz2 nz2 = new Nz2();
        nz2.f10568b = 0L;
        nz2.f10569c = 0L;
        nz2.f10570d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        nz2.f10571e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        nz2.f10572f = false;
        nz2.f10573g = true;
        nz2.f10574h = false;
        nz2.f10575i = 0L;
        nz2.f10576j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        nz2.f10579m = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        nz2.f10580n = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        nz2.f10581o = 0;
        nz2.f10582p = 0;
        nz2.f10583q = 0L;
        nz2.f10584r = 0L;
        nz2.f10585s = 0L;
        nz2.f10586t = 0L;
        nz2.f10587u = 0L;
        nz2.f10567a = str;
        new Thread(new Zn2(nz2, 22)).start();
        while (nz2.f10573g && System.currentTimeMillis() - currentTimeMillis < j) {
            Thread.sleep(200L);
        }
        if (nz2.f10580n == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            nz2.f10580n = (nz2.f10568b * 8) / (System.currentTimeMillis() - (nz2.f10569c * 1.0d));
        }
        nz2.f10573g = false;
        if (nz2.f10584r == 0) {
            sb.append("|TimeBeforeFail=" + nz2.f10585s);
            sb.append("|PlayingStatus=fail");
            return sb.toString();
        }
        double max = Math.max(nz2.f10579m, nz2.f10580n);
        long j2 = (j - nz2.f10584r) - nz2.f10586t;
        StringBuilder sb2 = new StringBuilder("|OptPlayerHeight=");
        sb2.append(max > 35840.0d ? 2160 : max > 16384.0d ? 1440 : max > 8192.0d ? 1080 : max > 5120.0d ? 720 : max > 2560.0d ? Integer.valueOf(NNTPReply.AUTHENTICATION_REQUIRED) : max > 1020.0d ? 360 : max > 256.0d ? 144 : 0);
        sb.append(sb2.toString());
        sb.append("|ttfb=" + nz2.f10583q);
        sb.append("|PlayingBitRate=".concat(Sw2.m6840e(Double.parseDouble(nz2.f10577k) / 1000.0d)));
        sb.append("|VideoHeight=" + nz2.f10578l);
        sb.append("|PlayerStartDataRate=".concat(Sw2.m6840e(nz2.f10579m)));
        sb.append("|PlayerDataRate=".concat(Sw2.m6840e(nz2.f10580n)));
        sb.append("|StartTime=" + nz2.f10584r);
        sb.append("|PlayingFails=" + nz2.f10581o);
        sb.append("|BytesRead=" + nz2.f10568b);
        if (nz2.f10581o > 0) {
            sb.append("|TimeBeforeFail=" + nz2.f10585s);
            sb.append("|FailsAtRebuffer=1|PlayingStatus=fail");
            if (nz2.f10582p == 0) {
                sb.append("|rebufferEvents=1");
            } else {
                sb.append("|rebufferEvents=" + nz2.f10582p);
            }
            if (j2 >= 0) {
                sb.append("|rebufferTime=" + j2);
                long j3 = nz2.f10586t;
                if (j3 > 0) {
                    sb.append("|rebufferRate=".concat(Sw2.m6840e(j2 / j3)));
                }
            }
        } else {
            if (nz2.f10582p == 0) {
                sb.append("|rebufferTime=0");
                sb.append("|PlayingTime=" + (j - nz2.f10584r));
            } else {
                sb.append("|PlayingTime=" + nz2.f10586t);
                sb.append("|rebufferTime=" + j2);
            }
            sb.append("|rebufferEvents=" + nz2.f10582p);
            sb.append("|FailsAtRebuffer=0");
            if (nz2.f10582p > 0) {
                long j4 = nz2.f10586t;
                if (j4 > 0) {
                    sb.append("|rebufferRate=".concat(Sw2.m6840e(j2 / j4)));
                    sb.append("|PlayingStatus=success");
                }
            }
            sb.append("|rebufferRate=0");
            sb.append("|PlayingStatus=success");
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static String m5088c(Context context, String str) {
        Response m5071c;
        List list;
        long j = 20000;
        String str2 = "";
        boolean z = false;
        for (String str3 : str.split(Pattern.quote(C5626m.f40461ad))) {
            if (str3.startsWith("url=")) {
                str2 = str3.substring(4);
            }
            if (str3.startsWith("timeout=")) {
                j = Long.parseLong(str3.substring(8));
            }
            if (str3.startsWith("ignoreOperatorCheck=")) {
                z = Boolean.parseBoolean(str3.substring(20));
            }
        }
        return (z || !((m5071c = Nx2.m5071c(context)) == null || (list = (List) m5071c.body()) == null || list.isEmpty())) ? m5087b(str2, j) : "|ERROR=GetServers";
    }

    /* renamed from: d */
    public final void m5089d() {
        if (this.f10572f) {
            if (this.f10587u > 0) {
                this.f10586t += System.currentTimeMillis() - this.f10587u;
            }
            double d = this.f10586t * this.f10571e;
            this.f10576j = d;
            if (d >= this.f10568b) {
                this.f10572f = false;
                this.f10582p++;
            }
        } else if (this.f10574h) {
            if (this.f10568b - this.f10576j >= this.f10570d) {
                this.f10574h = true;
                this.f10572f = true;
            }
        } else if (this.f10568b >= this.f10570d) {
            this.f10584r = System.currentTimeMillis() - this.f10575i;
            this.f10579m = (this.f10568b * 8) / (System.currentTimeMillis() - (this.f10569c * 1.0d));
            this.f10574h = true;
            this.f10572f = true;
        }
        this.f10587u = System.currentTimeMillis();
    }
}
