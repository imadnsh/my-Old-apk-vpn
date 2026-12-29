package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HN1 implements InterfaceC10608dO1 {

    /* renamed from: j */
    public static final PH1 f5678j = new PH1(new ML1(28), new NL1(12));

    /* renamed from: a */
    public final C9271Ll1 f5679a;

    /* renamed from: f */
    public float f5684f;

    /* renamed from: h */
    public final C8024rR f5686h;

    /* renamed from: i */
    public final C8024rR f5687i;

    /* renamed from: b */
    public final C9271Ll1 f5680b = new C9271Ll1(0);

    /* renamed from: c */
    public final C9271Ll1 f5681c = new C9271Ll1(0);

    /* renamed from: d */
    public final C13167t31 f5682d = new C13167t31();

    /* renamed from: e */
    public final C9271Ll1 f5683e = new C9271Ll1(Integer.MAX_VALUE);

    /* renamed from: g */
    public final C0354FP f5685g = new C0354FP(new C11599jV0(this, 24));

    public HN1(int i) {
        this.f5679a = new C9271Ll1(i);
        final int i2 = 0;
        this.f5686h = AbstractC11621je0.m31691t(new InterfaceC13254te0(this) { // from class: GN1

            /* renamed from: b */
            public final /* synthetic */ HN1 f4927b;

            {
                this.f4927b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        HN1 hn1 = this.f4927b;
                        return Boolean.valueOf(hn1.f5679a.m4510h() < hn1.f5683e.m4510h());
                    default:
                        return Boolean.valueOf(this.f4927b.f5679a.m4510h() > 0);
                }
            }
        });
        final int i3 = 1;
        this.f5687i = AbstractC11621je0.m31691t(new InterfaceC13254te0(this) { // from class: GN1

            /* renamed from: b */
            public final /* synthetic */ HN1 f4927b;

            {
                this.f4927b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        HN1 hn1 = this.f4927b;
                        return Boolean.valueOf(hn1.f5679a.m4510h() < hn1.f5683e.m4510h());
                    default:
                        return Boolean.valueOf(this.f4927b.f5679a.m4510h() > 0);
                }
            }
        });
    }

    /* renamed from: f */
    public static Object m3080f(HN1 hn1, int i, InterfaceC8489yF interfaceC8489yF) {
        Object m8927f = AbstractC1676ZI.m8927f(hn1, i - hn1.f5679a.m4510h(), new MY1(null, 7), (AbstractC0017AF) interfaceC8489yF);
        return m8927f == EnumC1281TG.f14601a ? m8927f : Ti2.f14964a;
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: a */
    public final boolean mo2271a() {
        return this.f5685g.mo2271a();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: b */
    public final Object mo2272b(Z31 z31, Function2 function2, AbstractC0017AF abstractC0017AF) {
        Object mo2272b = this.f5685g.mo2272b(z31, function2, abstractC0017AF);
        return mo2272b == EnumC1281TG.f14601a ? mo2272b : Ti2.f14964a;
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: c */
    public final boolean mo3054c() {
        return ((Boolean) this.f5687i.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: d */
    public final boolean mo3055d() {
        return ((Boolean) this.f5686h.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: e */
    public final float mo2273e(float f) {
        return this.f5685g.mo2273e(f);
    }
}
