package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: bW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10297bW1 {

    /* renamed from: a */
    public final int f21835a;

    /* renamed from: b */
    public final C1986bz f21836b;

    /* renamed from: c */
    public final C9217Kl1 f21837c;

    /* renamed from: d */
    public Function1 f21838d;

    /* renamed from: e */
    public final float[] f21839e;

    /* renamed from: f */
    public final C9271Ll1 f21840f;

    /* renamed from: g */
    public boolean f21841g;

    /* renamed from: h */
    public final C9217Kl1 f21842h;

    /* renamed from: i */
    public final C9217Kl1 f21843i;

    /* renamed from: j */
    public final C9433Ol1 f21844j;

    /* renamed from: k */
    public final C7684ma f21845k;

    /* renamed from: l */
    public final C9217Kl1 f21846l;

    /* renamed from: m */
    public final C9217Kl1 f21847m;

    /* renamed from: n */
    public final C10134aW1 f21848n;

    /* renamed from: o */
    public final C11048g41 f21849o;

    public C10297bW1(float f, int i, C1986bz c1986bz) {
        float[] fArr;
        this.f21835a = i;
        this.f21836b = c1986bz;
        this.f21837c = new C9217Kl1(f);
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.f21839e = fArr;
        this.f21840f = new C9271Ll1(0);
        this.f21842h = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f21843i = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f21844j = AbstractC11621je0.m31648I(Boolean.FALSE);
        this.f21845k = new C7684ma(this, 25);
        C1986bz c1986bz2 = this.f21836b;
        float f2 = c1986bz2.f22177a;
        float f3 = c1986bz2.f22178b - f2;
        this.f21846l = new C9217Kl1(AbstractC6490eM.m29056a0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, C10987fk0.m29585q(f3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (f - f2) / f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f)));
        this.f21847m = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f21848n = new C10134aW1(this);
        this.f21849o = new C11048g41();
    }

    /* renamed from: a */
    public final void m10661a(float f) {
        float m4510h = this.f21840f.m4510h();
        C9217Kl1 c9217Kl1 = this.f21843i;
        float f2 = 2;
        float max = Math.max(m4510h - (c9217Kl1.m4181h() / f2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float min = Math.min(c9217Kl1.m4181h() / f2, max);
        C9217Kl1 c9217Kl12 = this.f21846l;
        float m4181h = c9217Kl12.m4181h() + f;
        C9217Kl1 c9217Kl13 = this.f21847m;
        c9217Kl12.m4182i(c9217Kl13.m4181h() + m4181h);
        c9217Kl13.m4182i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float m8631d = YV1.m8631d(c9217Kl12.m4181h(), this.f21839e, min, max);
        C1986bz c1986bz = this.f21836b;
        float f3 = max - min;
        float m29056a0 = AbstractC6490eM.m29056a0(c1986bz.f22177a, c1986bz.f22178b, C10987fk0.m29585q(f3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (m8631d - min) / f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f));
        if (m29056a0 == this.f21837c.m4181h()) {
            return;
        }
        Function1 function1 = this.f21838d;
        if (function1 != null) {
            function1.invoke(Float.valueOf(m29056a0));
        } else {
            m10662b(m29056a0);
        }
    }

    /* renamed from: b */
    public final void m10662b(float f) {
        C1986bz c1986bz = this.f21836b;
        float f2 = c1986bz.f22177a;
        float f3 = c1986bz.f22178b;
        this.f21837c.m4182i(YV1.m8631d(C10987fk0.m29585q(f, f2, f3), this.f21839e, f2, f3));
    }
}
