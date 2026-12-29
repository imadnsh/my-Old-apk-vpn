package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: qD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7944qD implements InterfaceC10839ep0, InterfaceC10676dp0 {

    /* renamed from: a */
    public final C7875pD f55400a;

    /* renamed from: b */
    public final InterfaceC10673do0 f55401b;

    /* renamed from: c */
    public final InterfaceC11491ip0 f55402c;

    /* renamed from: qD$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C7944qD(C7875pD c7875pD, InterfaceC10673do0 interfaceC10673do0, InterfaceC11491ip0 interfaceC11491ip0) {
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC10673do0, "_paramsBackendService");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        this.f55400a = c7875pD;
        this.f55401b = interfaceC10673do0;
        this.f55402c = interfaceC11491ip0;
    }

    /* renamed from: a */
    public final void m33505a() {
        String appId = ((C7791oD) this.f55400a.m32482a()).getAppId();
        if (appId.length() == 0) {
            return;
        }
        LV1.m4384h0(new C8010rD(appId, this, null), true);
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (AbstractC10379bz0.m10859k(t01.f14307c, RemoteConfigConstants.RequestFieldKey.APP_ID)) {
            m33505a();
        }
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q((C7791oD) q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("NORMAL")) {
            m33505a();
        }
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        this.f55400a.m32484e(this);
        m33505a();
    }
}
