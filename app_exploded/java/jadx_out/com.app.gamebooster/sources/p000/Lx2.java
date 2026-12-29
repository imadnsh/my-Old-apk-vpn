package p000;

import com.speedchecker.android.sdk.Public.RtpResult;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Lx2 {

    /* renamed from: a */
    @JQ1("jitterMap")
    final Map<Integer, Float> f9039a;

    /* renamed from: b */
    @JQ1("receivedPackets")
    final int f9040b;

    /* renamed from: c */
    @JQ1("maxJitter")
    final long f9041c;

    /* renamed from: d */
    @JQ1("meanJitter")
    final long f9042d;

    /* renamed from: e */
    @JQ1("skew")
    final long f9043e;

    /* renamed from: f */
    @JQ1("maxDelta")
    final long f9044f;

    /* renamed from: g */
    @JQ1("outOfOrder")
    final int f9045g;

    /* renamed from: h */
    @JQ1("minSequential")
    final int f9046h;

    /* renamed from: i */
    @JQ1("maxSequential")
    final int f9047i;

    /* renamed from: j */
    @JQ1("numberOfStalls")
    final int f9048j;

    /* renamed from: k */
    @JQ1("avgStallTime")
    final long f9049k;

    /* renamed from: l */
    @JQ1("numPackets")
    final int f9050l;

    /* renamed from: m */
    @JQ1("MOS")
    final Float f9051m;

    public Lx2(long j, long j2, long j3, long j4, int i, int i2, int i3, int i4, long j5, HashMap hashMap, int i5, Float f) {
        this.f9039a = hashMap;
        this.f9041c = j;
        this.f9042d = j2;
        this.f9043e = j3;
        this.f9044f = j4;
        this.f9045g = i;
        int size = hashMap.size();
        this.f9040b = size;
        this.f9046h = Math.min(i2, size);
        this.f9047i = Math.min(i3, size);
        this.f9048j = i4;
        this.f9049k = j5;
        this.f9050l = i5;
        this.f9051m = f;
    }

    /* renamed from: a */
    public final RtpResult m4581a() {
        return new RtpResult(this.f9040b, this.f9041c, this.f9042d, this.f9045g, this.f9046h, this.f9047i, this.f9048j, this.f9049k, this.f9050l, Sw2.m6837b(this.f9051m.floatValue(), 2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RtpQoSResult{receivedPackets=");
        sb.append(this.f9040b);
        sb.append(", numPackets=");
        sb.append(this.f9050l);
        sb.append(", packetLossPercentage=");
        int i = this.f9050l;
        sb.append(i == 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (1.0f - (this.f9040b / i)) * 100.0f);
        sb.append("%, maxJitter=");
        sb.append(this.f9041c);
        sb.append(", meanJitter=");
        sb.append(this.f9042d);
        sb.append(", skew=");
        sb.append(this.f9043e);
        sb.append(", maxDelta=");
        sb.append(this.f9044f);
        sb.append(", outOfOrder=");
        sb.append(this.f9045g);
        sb.append(", minSequential=");
        sb.append(this.f9046h);
        sb.append(", maxSequential=");
        sb.append(this.f9047i);
        sb.append(", numberOfStalls=");
        sb.append(this.f9048j);
        sb.append(", avgStallTime=");
        sb.append(this.f9049k);
        sb.append(", MOS=");
        sb.append(this.f9051m);
        sb.append('}');
        return sb.toString();
    }
}
