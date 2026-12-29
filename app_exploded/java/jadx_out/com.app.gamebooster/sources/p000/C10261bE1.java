package p000;

import java.util.Iterator;

/* renamed from: bE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10261bE1 extends AbstractC12669q01 {

    /* renamed from: a */
    public final C7875pD f21718a;

    /* renamed from: b */
    public final C13980y22 f21719b;

    /* renamed from: c */
    public final C13497v42 f21720c;

    /* renamed from: bE1$a */
    public static final class C1939a extends EI0 implements InterfaceC13254te0 {
        public C1939a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            Object obj;
            Iterator it = C10261bE1.this.f21719b.m10931f().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((C13817x22) obj).getType() == L22.PUSH) {
                    break;
                }
            }
            return (C13817x22) obj;
        }
    }

    public C10261bE1(C7875pD c7875pD, C13980y22 c13980y22) {
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionModelStore");
        this.f21718a = c7875pD;
        this.f21719b = c13980y22;
        this.f21720c = AbstractC13019s81.m34078U(new C1939a());
    }

    @Override // p000.AbstractC12669q01
    /* renamed from: a */
    public final boolean mo10631a() {
        return ((C7791oD) this.f21718a.m32482a()).getPushSubscriptionId() == null && ((C13817x22) this.f21720c.getValue()) != null;
    }

    @Override // p000.AbstractC12669q01
    /* renamed from: b */
    public final void mo10632b() {
        C7791oD c7791oD = (C7791oD) this.f21718a.m32482a();
        C13817x22 c13817x22 = (C13817x22) this.f21720c.getValue();
        c7791oD.m32955L(c13817x22 != null ? c13817x22.getId() : null);
    }
}
