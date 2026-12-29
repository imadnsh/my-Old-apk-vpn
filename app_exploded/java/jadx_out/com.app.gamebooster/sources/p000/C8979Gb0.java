package p000;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: Gb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8979Gb0 {

    /* renamed from: p */
    public static final C8979Gb0 f5107p = new C8979Gb0();

    /* renamed from: a */
    public final double f5108a;

    /* renamed from: b */
    public final String f5109b;

    /* renamed from: c */
    public final int f5110c;

    /* renamed from: d */
    public final ReadableMap f5111d;

    /* renamed from: e */
    public EnumC13023s92 f5112e;

    /* renamed from: f */
    public int f5113f;

    /* renamed from: g */
    public final String f5114g;

    /* renamed from: h */
    public final String f5115h;

    /* renamed from: i */
    public final int f5116i;

    /* renamed from: j */
    public final int f5117j;

    /* renamed from: k */
    public final EnumC13349u92 f5118k;

    /* renamed from: l */
    public final double f5119l;

    /* renamed from: m */
    public final double f5120m;

    /* renamed from: n */
    public final double f5121n;

    /* renamed from: o */
    public final boolean f5122o;

    public C8979Gb0() {
        this.f5111d = null;
        this.f5109b = "";
        this.f5110c = 1;
        this.f5112e = EnumC13023s92.Normal;
        this.f5113f = 400;
        this.f5114g = "";
        this.f5115h = "";
        this.f5116i = 1;
        this.f5117j = 1;
        this.f5118k = EnumC13349u92.None;
        this.f5122o = false;
        this.f5119l = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f5108a = 12.0d;
        this.f5120m = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f5121n = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: b */
    public static double m2738b(ReadableMap readableMap, String str, double d, double d2, double d3) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) * d : AbstractC6490eM.m29038E(d3, d, d2, readableMap.getString(str));
    }

    /* renamed from: a */
    public final void m2739a(C8979Gb0 c8979Gb0, double d) {
        long round = Math.round(d);
        if (round < 1 || round > 1000) {
            this.f5113f = c8979Gb0.f5113f;
            this.f5112e = c8979Gb0.f5112e;
        } else {
            int i = (int) round;
            this.f5113f = i;
            this.f5112e = AbstractC8925Fb0.f4386a[Math.round(i / 100.0f)];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0062, code lost:
    
        if (r12 < 900) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0078, code lost:
    
        if (r12 < 750) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8979Gb0(com.facebook.react.bridge.ReadableMap r12, p000.C8979Gb0 r13, double r14) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8979Gb0.<init>(com.facebook.react.bridge.ReadableMap, Gb0, double):void");
    }
}
