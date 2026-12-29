package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;

/* renamed from: Mq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9334Mq0 extends AbstractC12252nV1 {

    /* renamed from: c */
    public final C7875pD f9679c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9334Mq0(C9280Lq0 c9280Lq0, InterfaceC9976Yn0 interfaceC9976Yn0, C7875pD c7875pD) {
        super(c9280Lq0, interfaceC9976Yn0);
        AbstractC10379bz0.m10865q(c9280Lq0, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "opRepo");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f9679c = c7875pD;
    }

    @Override // p000.AbstractC12252nV1
    /* renamed from: g */
    public final void mo4829g(Q01 q01) {
        AbstractC10379bz0.m10865q((C9226Kq0) q01, C4933c7.f34604B);
    }

    @Override // p000.AbstractC12252nV1
    /* renamed from: i */
    public final AbstractC9637Sf1 mo4830i(Q01 q01, String str, String str2, Object obj) {
        C9226Kq0 c9226Kq0 = (C9226Kq0) q01;
        C7875pD c7875pD = this.f9679c;
        return (obj == null || !(obj instanceof String)) ? new C1163RQ(((C7791oD) c7875pD.m32482a()).getAppId(), c9226Kq0.getOnesignalId(), c9226Kq0.getExternalId(), str2) : new ZR1(((C7791oD) c7875pD.m32482a()).getAppId(), c9226Kq0.getOnesignalId(), c9226Kq0.getExternalId(), str2, (String) obj);
    }
}
