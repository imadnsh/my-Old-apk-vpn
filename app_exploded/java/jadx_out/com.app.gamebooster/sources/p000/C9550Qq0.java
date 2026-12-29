package p000;

import com.ironsource.C4933c7;

/* renamed from: Qq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9550Qq0 implements InterfaceC10839ep0, InterfaceC10676dp0 {

    /* renamed from: a */
    public final InterfaceC13115sm0 f12709a;

    /* renamed from: b */
    public final C7875pD f12710b;

    /* renamed from: c */
    public final Object f12711c;

    /* renamed from: d */
    public C10813eg1 f12712d;

    public C9550Qq0(InterfaceC13115sm0 interfaceC13115sm0, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(interfaceC13115sm0, "featureManager");
        AbstractC10379bz0.m10865q(c7875pD, "configModelStore");
        this.f12709a = interfaceC13115sm0;
        this.f12710b = c7875pD;
        this.f12711c = new Object();
    }

    /* renamed from: a */
    public final boolean m6102a() {
        return ((C7791oD) this.f12710b.m32482a()).getUseIdentityVerification$com_onesignal_core() == ND0.REQUIRED;
    }

    /* renamed from: b */
    public final boolean m6103b() {
        return ((C12357o60) this.f12709a).m32942a(Z50.SDK_IDENTITY_VERIFICATION) || m6102a();
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        C10813eg1 c10813eg1;
        C7791oD c7791oD = (C7791oD) q01;
        AbstractC10379bz0.m10865q(c7791oD, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("HYDRATE")) {
            synchronized (this.f12711c) {
                c10813eg1 = this.f12712d;
            }
            if (c10813eg1 != null) {
                c10813eg1.invoke(Boolean.valueOf(c7791oD.getUseIdentityVerification$com_onesignal_core() == ND0.REQUIRED));
            }
        }
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        this.f12710b.m32484e(this);
    }
}
