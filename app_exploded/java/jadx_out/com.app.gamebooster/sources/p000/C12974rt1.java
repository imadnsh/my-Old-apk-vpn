package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;

/* renamed from: rt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12974rt1 extends AbstractC12252nV1 {

    /* renamed from: c */
    public final C7875pD f56514c;

    /* renamed from: d */
    public final C9280Lq0 f56515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12974rt1(C12811qt1 c12811qt1, InterfaceC9976Yn0 interfaceC9976Yn0, C7875pD c7875pD, C9280Lq0 c9280Lq0) {
        super(c12811qt1, interfaceC9976Yn0);
        AbstractC10379bz0.m10865q(c12811qt1, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "opRepo");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        this.f56514c = c7875pD;
        this.f56515d = c9280Lq0;
    }

    @Override // p000.AbstractC12252nV1
    /* renamed from: g */
    public final void mo4829g(Q01 q01) {
        AbstractC10379bz0.m10865q((C12648pt1) q01, C4933c7.f34604B);
    }

    @Override // p000.AbstractC12252nV1
    /* renamed from: i */
    public final AbstractC9637Sf1 mo4830i(Q01 q01, String str, String str2, Object obj) {
        C12648pt1 c12648pt1 = (C12648pt1) q01;
        if (E12.m1735v0(str, "locationTimestamp", false) || E12.m1735v0(str, "locationBackground", false) || E12.m1735v0(str, "locationType", false) || E12.m1735v0(str, "locationAccuracy", false)) {
            return null;
        }
        String externalId = ((C9226Kq0) this.f56515d.m32482a()).getExternalId();
        boolean m1735v0 = E12.m1735v0(str, "tags", false);
        C7875pD c7875pD = this.f56514c;
        return m1735v0 ? (obj == null || !(obj instanceof String)) ? new C1487WQ(((C7791oD) c7875pD.m32482a()).getAppId(), c12648pt1.getOnesignalId(), externalId, str2) : new C11105gS1(((C7791oD) c7875pD.m32482a()).getAppId(), c12648pt1.getOnesignalId(), externalId, str2, (String) obj) : new C10616dS1(((C7791oD) c7875pD.m32482a()).getAppId(), c12648pt1.getOnesignalId(), externalId, str2, obj);
    }
}
