package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: t50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13172t50 extends Q01 {

    /* renamed from: t50$a */
    public static final class C8146a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8146a f57534i = new C8146a();

        public C8146a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    }

    /* renamed from: t50$b */
    public static final class C8147b extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8147b f57535i = new C8147b();

        public C8147b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    }

    /* renamed from: t50$c */
    public static final class C8148c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8148c f57536i = new C8148c();

        public C8148c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13172t50(Q01 q01, String str) {
        super(q01, str);
        AbstractC10379bz0.m10865q(q01, "parentModel");
        AbstractC10379bz0.m10865q(str, "parentProperty");
    }

    public final String getApiKey() {
        return (String) m5836m("apiKey", C8146a.f57534i);
    }

    public final String getAppId() {
        return (String) m5836m(RemoteConfigConstants.RequestFieldKey.APP_ID, C8147b.f57535i);
    }

    public final String getProjectId() {
        return (String) m5836m("projectId", C8148c.f57536i);
    }
}
