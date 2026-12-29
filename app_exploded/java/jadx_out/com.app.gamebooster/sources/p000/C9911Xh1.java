package p000;

import androidx.media3.common.C1848C;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Xh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9911Xh1 {

    /* renamed from: a */
    public final C13596vj1 f17890a;

    /* renamed from: b */
    public final C13596vj1 f17891b;

    /* renamed from: c */
    public final C13596vj1 f17892c;

    /* renamed from: d */
    public final C13596vj1 f17893d;

    /* renamed from: e */
    public final C13596vj1 f17894e;

    /* renamed from: f */
    public final C13596vj1 f17895f;

    /* renamed from: g */
    public final C13596vj1 f17896g;

    /* renamed from: h */
    public final boolean f17897h;

    /* renamed from: i */
    public final C9923Xn1 f17898i;

    /* renamed from: j */
    public final C8354wD f17899j;

    /* renamed from: k */
    public final Map f17900k;

    /* renamed from: l */
    public final int f17901l;

    /* renamed from: m */
    public final int f17902m;

    /* renamed from: n */
    public final String f17903n;

    /* renamed from: o */
    public final String f17904o;

    /* renamed from: p */
    public final Integer f17905p;

    /* renamed from: q */
    public final int f17906q;

    public C9911Xh1(C13596vj1 c13596vj1, C13596vj1 c13596vj12, C13596vj1 c13596vj13, C13596vj1 c13596vj14, C13596vj1 c13596vj15, C13596vj1 c13596vj16, C13596vj1 c13596vj17, boolean z, C9923Xn1 c9923Xn1, C8354wD c8354wD, Map map, int i, int i2, String str, String str2, Integer num, int i3) {
        AbstractC10379bz0.m10865q(map, "chartValues");
        this.f17890a = c13596vj1;
        this.f17891b = c13596vj12;
        this.f17892c = c13596vj13;
        this.f17893d = c13596vj14;
        this.f17894e = c13596vj15;
        this.f17895f = c13596vj16;
        this.f17896g = c13596vj17;
        this.f17897h = z;
        this.f17898i = c9923Xn1;
        this.f17899j = c8354wD;
        this.f17900k = map;
        this.f17901l = i;
        this.f17902m = i2;
        this.f17903n = str;
        this.f17904o = str2;
        this.f17905p = num;
        this.f17906q = i3;
    }

    /* renamed from: a */
    public static C9911Xh1 m8234a(C9911Xh1 c9911Xh1, C13596vj1 c13596vj1, C13596vj1 c13596vj12, C13596vj1 c13596vj13, C13596vj1 c13596vj14, C13596vj1 c13596vj15, C13596vj1 c13596vj16, C13596vj1 c13596vj17, boolean z, C9923Xn1 c9923Xn1, C8354wD c8354wD, LinkedHashMap linkedHashMap, int i, int i2, String str, String str2, Integer num, int i3, int i4) {
        C13596vj1 c13596vj18 = (i4 & 1) != 0 ? c9911Xh1.f17890a : c13596vj1;
        C13596vj1 c13596vj19 = (i4 & 2) != 0 ? c9911Xh1.f17891b : c13596vj12;
        C13596vj1 c13596vj110 = (i4 & 4) != 0 ? c9911Xh1.f17892c : c13596vj13;
        C13596vj1 c13596vj111 = (i4 & 8) != 0 ? c9911Xh1.f17893d : c13596vj14;
        C13596vj1 c13596vj112 = (i4 & 16) != 0 ? c9911Xh1.f17894e : c13596vj15;
        C13596vj1 c13596vj113 = (i4 & 32) != 0 ? c9911Xh1.f17895f : c13596vj16;
        C13596vj1 c13596vj114 = (i4 & 64) != 0 ? c9911Xh1.f17896g : c13596vj17;
        boolean z2 = (i4 & 128) != 0 ? c9911Xh1.f17897h : z;
        C9923Xn1 c9923Xn12 = (i4 & 256) != 0 ? c9911Xh1.f17898i : c9923Xn1;
        C8354wD c8354wD2 = (i4 & 512) != 0 ? c9911Xh1.f17899j : c8354wD;
        c9911Xh1.getClass();
        Map map = (i4 & 2048) != 0 ? c9911Xh1.f17900k : linkedHashMap;
        int i5 = (i4 & 4096) != 0 ? c9911Xh1.f17901l : i;
        int i6 = (i4 & 8192) != 0 ? c9911Xh1.f17902m : i2;
        String str3 = (i4 & 16384) != 0 ? c9911Xh1.f17903n : str;
        String str4 = (i4 & 32768) != 0 ? c9911Xh1.f17904o : str2;
        Integer num2 = (i4 & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? c9911Xh1.f17905p : num;
        int i7 = (i4 & 131072) != 0 ? c9911Xh1.f17906q : i3;
        c9911Xh1.getClass();
        AbstractC10379bz0.m10865q(map, "chartValues");
        return new C9911Xh1(c13596vj18, c13596vj19, c13596vj110, c13596vj111, c13596vj112, c13596vj113, c13596vj114, z2, c9923Xn12, c8354wD2, map, i5, i6, str3, str4, num2, i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9911Xh1)) {
            return false;
        }
        C9911Xh1 c9911Xh1 = (C9911Xh1) obj;
        return this.f17890a.equals(c9911Xh1.f17890a) && this.f17891b.equals(c9911Xh1.f17891b) && this.f17892c.equals(c9911Xh1.f17892c) && this.f17893d.equals(c9911Xh1.f17893d) && this.f17894e.equals(c9911Xh1.f17894e) && this.f17895f.equals(c9911Xh1.f17895f) && this.f17896g.equals(c9911Xh1.f17896g) && this.f17897h == c9911Xh1.f17897h && this.f17898i.equals(c9911Xh1.f17898i) && this.f17899j.equals(c9911Xh1.f17899j) && AbstractC10379bz0.m10859k(this.f17900k, c9911Xh1.f17900k) && this.f17901l == c9911Xh1.f17901l && this.f17902m == c9911Xh1.f17902m && this.f17903n.equals(c9911Xh1.f17903n) && this.f17904o.equals(c9911Xh1.f17904o) && AbstractC10379bz0.m10859k(this.f17905p, c9911Xh1.f17905p) && this.f17906q == c9911Xh1.f17906q;
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(GD0.m2519a(this.f17902m, GD0.m2519a(this.f17901l, AbstractC0804Lz.m4588e(AbstractC13186t92.m34587e((this.f17899j.hashCode() + ((this.f17898i.hashCode() + AbstractC13186t92.m34587e((this.f17896g.hashCode() + ((this.f17895f.hashCode() + ((this.f17894e.hashCode() + ((this.f17893d.hashCode() + ((this.f17892c.hashCode() + ((this.f17891b.hashCode() + (this.f17890a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f17897h)) * 31)) * 31, 31, true), 31, this.f17900k), 31), 31), 31, this.f17903n), 31, this.f17904o);
        Integer num = this.f17905p;
        return Integer.hashCode(this.f17906q) + ((m34585c + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayComposeState(pingMetrics=");
        sb.append(this.f17890a);
        sb.append(", batteryTemperatureMetrics=");
        sb.append(this.f17891b);
        sb.append(", batteryLevelMetrics=");
        sb.append(this.f17892c);
        sb.append(", connectionHealthMetrics=");
        sb.append(this.f17893d);
        sb.append(", connectionDistanceMetrics=");
        sb.append(this.f17894e);
        sb.append(", ramMetrics=");
        sb.append(this.f17895f);
        sb.append(", cpuMetrics=");
        sb.append(this.f17896g);
        sb.append(", pingStarted=");
        sb.append(this.f17897h);
        sb.append(", currentPingState=");
        sb.append(this.f17898i);
        sb.append(", connectionMonitoring=");
        sb.append(this.f17899j);
        sb.append(", notifyMe=true, chartValues=");
        sb.append(this.f17900k);
        sb.append(", jitterMs=");
        sb.append(this.f17901l);
        sb.append(", spikesCount=");
        sb.append(this.f17902m);
        sb.append(", sessionDurationText=");
        sb.append(this.f17903n);
        sb.append(", clockText=");
        sb.append(this.f17904o);
        sb.append(", packetLossPercent=");
        sb.append(this.f17905p);
        sb.append(", packetLossConfidence=");
        return AbstractC0804Lz.m4590g(this.f17906q, ")", sb);
    }
}
