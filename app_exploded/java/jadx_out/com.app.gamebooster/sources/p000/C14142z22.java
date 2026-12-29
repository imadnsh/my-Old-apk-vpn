package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.K22;

/* renamed from: z22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14142z22 extends AbstractC10550d11 {

    /* renamed from: e */
    public static final C8544a f61607e = new C8544a(null);

    /* renamed from: c */
    public final C9280Lq0 f61608c;

    /* renamed from: d */
    public final C7875pD f61609d;

    /* renamed from: z22$a */
    public static final class C8544a {
        public /* synthetic */ C8544a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static Pair m36270a(C13817x22 c13817x22) {
            AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
            if (c13817x22.isDisabledInternally()) {
                return new Pair(Boolean.FALSE, K22.UNSUBSCRIBE);
            }
            K22.C0671a c0671a = K22.Companion;
            Integer valueOf = Integer.valueOf(c13817x22.getRemoteDisabledReason());
            c0671a.getClass();
            K22 m3954a = K22.C0671a.m3954a(valueOf);
            boolean z = false;
            if (m3954a == null) {
                if (c13817x22.getOptedIn()) {
                    K22 status = c13817x22.getStatus();
                    K22 k22 = K22.SUBSCRIBED;
                    if (status == k22 && c13817x22.getAddress().length() > 0) {
                        z = true;
                        m3954a = k22;
                    }
                }
                m3954a = !c13817x22.getOptedIn() ? K22.UNSUBSCRIBE : c13817x22.getStatus();
            }
            return new Pair(Boolean.valueOf(z), m3954a);
        }

        private C8544a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14142z22(C13980y22 c13980y22, InterfaceC9976Yn0 interfaceC9976Yn0, C9280Lq0 c9280Lq0, C7875pD c7875pD) {
        super(c13980y22, interfaceC9976Yn0);
        AbstractC10379bz0.m10865q(c13980y22, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "opRepo");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f61608c = c9280Lq0;
        this.f61609d = c7875pD;
    }

    @Override // p000.AbstractC10550d11
    /* renamed from: A */
    public final AbstractC9637Sf1 mo28651A(Q01 q01, String str, String str2, Object obj) {
        C13817x22 c13817x22 = (C13817x22) q01;
        f61607e.getClass();
        Pair m36270a = C8544a.m36270a(c13817x22);
        String appId = ((C7791oD) this.f61609d.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = this.f61608c;
        return new C12458ok2(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), c13817x22.getId(), c13817x22.getType(), ((Boolean) m36270a.f51157a).booleanValue(), c13817x22.getAddress(), (K22) m36270a.f51158b);
    }

    @Override // p000.AbstractC10550d11
    /* renamed from: i */
    public final C7728nH mo28652i(Q01 q01) {
        C13817x22 c13817x22 = (C13817x22) q01;
        AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
        f61607e.getClass();
        Pair m36270a = C8544a.m36270a(c13817x22);
        String appId = ((C7791oD) this.f61609d.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = this.f61608c;
        return new C7728nH(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), c13817x22.getId(), c13817x22.getType(), ((Boolean) m36270a.f51157a).booleanValue(), c13817x22.getAddress(), (K22) m36270a.f51158b);
    }

    @Override // p000.AbstractC10550d11
    /* renamed from: p */
    public final C1291TQ mo28653p(Q01 q01) {
        C13817x22 c13817x22 = (C13817x22) q01;
        AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
        String appId = ((C7791oD) this.f61609d.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = this.f61608c;
        return new C1291TQ(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), c13817x22.getId());
    }
}
