package p000;

import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IY1 extends AbstractC1500Wc {

    /* renamed from: e */
    public long f6447e;

    /* renamed from: f */
    public boolean f6448f;

    /* renamed from: g */
    public double f6449g;

    /* renamed from: h */
    public double f6450h;

    /* renamed from: i */
    public double f6451i;

    /* renamed from: j */
    public double f6452j;

    /* renamed from: k */
    public boolean f6453k;

    /* renamed from: l */
    public final HY1 f6454l;

    /* renamed from: m */
    public double f6455m;

    /* renamed from: n */
    public double f6456n;

    /* renamed from: o */
    public double f6457o;

    /* renamed from: p */
    public double f6458p;

    /* renamed from: q */
    public double f6459q;

    /* renamed from: r */
    public int f6460r;

    /* renamed from: s */
    public int f6461s;

    /* renamed from: t */
    public double f6462t;

    public IY1(ReadableMap readableMap) {
        AbstractC10379bz0.m10865q(readableMap, "config");
        HY1 hy1 = new HY1();
        hy1.f5847a = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        hy1.f5848b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f6454l = hy1;
        hy1.f5848b = readableMap.getDouble("initialVelocity");
        mo3602a(readableMap);
    }

    @Override // p000.AbstractC1500Wc
    /* renamed from: a */
    public final void mo3602a(ReadableMap readableMap) {
        AbstractC10379bz0.m10865q(readableMap, "config");
        this.f6449g = readableMap.getDouble("stiffness");
        this.f6450h = readableMap.getDouble("damping");
        this.f6451i = readableMap.getDouble("mass");
        this.f6452j = this.f6454l.f5848b;
        this.f6456n = readableMap.getDouble("toValue");
        this.f6457o = readableMap.getDouble("restSpeedThreshold");
        this.f6458p = readableMap.getDouble("restDisplacementThreshold");
        this.f6453k = readableMap.getBoolean("overshootClamping");
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.f6460r = i;
        this.f17043a = i == 0;
        this.f6461s = 0;
        this.f6459q = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f6448f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0120, code lost:
    
        if (r7.f5847a > r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x012a, code lost:
    
        if (r7.f5847a < r8) goto L35;
     */
    @Override // p000.AbstractC1500Wc
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3603b(long r27) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IY1.mo3603b(long):void");
    }

    /* renamed from: c */
    public final boolean m3604c() {
        HY1 hy1 = this.f6454l;
        if (Math.abs(hy1.f5848b) <= this.f6457o) {
            return Math.abs(this.f6456n - hy1.f5847a) <= this.f6458p || this.f6449g == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return false;
    }
}
