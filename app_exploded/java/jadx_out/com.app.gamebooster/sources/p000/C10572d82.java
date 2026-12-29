package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: d82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10572d82 implements InterfaceC10608dO1 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC10608dO1 f43174a;

    /* renamed from: b */
    public final C8024rR f43175b;

    /* renamed from: c */
    public final C8024rR f43176c;

    public C10572d82(InterfaceC10608dO1 interfaceC10608dO1, final C10735e82 c10735e82) {
        this.f43174a = interfaceC10608dO1;
        final int i = 0;
        this.f43175b = AbstractC11621je0.m31691t(new InterfaceC13254te0() { // from class: c82
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        C10735e82 c10735e822 = c10735e82;
                        return Boolean.valueOf(c10735e822.f43847a.m4181h() < c10735e822.f43848b.m4181h());
                    default:
                        return Boolean.valueOf(c10735e82.f43847a.m4181h() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
        });
        final int i2 = 1;
        this.f43176c = AbstractC11621je0.m31691t(new InterfaceC13254te0() { // from class: c82
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        C10735e82 c10735e822 = c10735e82;
                        return Boolean.valueOf(c10735e822.f43847a.m4181h() < c10735e822.f43848b.m4181h());
                    default:
                        return Boolean.valueOf(c10735e82.f43847a.m4181h() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
        });
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: a */
    public final boolean mo2271a() {
        return this.f43174a.mo2271a();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: b */
    public final Object mo2272b(Z31 z31, Function2 function2, AbstractC0017AF abstractC0017AF) {
        return this.f43174a.mo2272b(z31, function2, abstractC0017AF);
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: c */
    public final boolean mo3054c() {
        return ((Boolean) this.f43176c.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: d */
    public final boolean mo3055d() {
        return ((Boolean) this.f43175b.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: e */
    public final float mo2273e(float f) {
        return this.f43174a.mo2273e(f);
    }
}
