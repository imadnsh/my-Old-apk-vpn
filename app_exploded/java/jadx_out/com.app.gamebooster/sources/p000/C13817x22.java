package p000;

import com.ironsource.C4933c7;
import com.ironsource.C5199nb;
import com.safedk.android.internal.SafeDKWebAppInterface;

/* renamed from: x22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13817x22 extends Q01 {

    /* renamed from: e */
    public volatile boolean f60102e;

    /* renamed from: x22$a */
    public static final class C8407a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8407a f60103i = new C8407a();

        public C8407a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* renamed from: x22$b */
    public static final class C8408b extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8408b f60104i = new C8408b();

        public C8408b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* renamed from: x22$c */
    public static final class C8409c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8409c f60105i = new C8409c();

        public C8409c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* renamed from: x22$d */
    public static final class C8410d extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8410d f60106i = new C8410d();

        public C8410d() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: x22$e */
    public static final class C8411e extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8411e f60107i = new C8411e();

        public C8411e() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 0;
        }
    }

    /* renamed from: x22$f */
    public static final class C8412f extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8412f f60108i = new C8412f();

        public C8412f() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    public C13817x22() {
        super(null, null, 3, null);
    }

    /* renamed from: L */
    public final void m35640L(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        Q01.m5820J(this, "appVersion", str, 12);
    }

    /* renamed from: N */
    public final void m35641N(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        Q01.m5820J(this, C4933c7.f34692f1, str, 12);
    }

    /* renamed from: O */
    public final void m35642O(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        Q01.m5820J(this, C5199nb.f36730o, str, 12);
    }

    /* renamed from: P */
    public final void m35643P(boolean z) {
        Q01.m5827y(this, "optedIn", z, 12);
    }

    /* renamed from: R */
    public final void m35644R(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        Q01.m5820J(this, "sdk", str, 12);
    }

    /* renamed from: S */
    public final void m35645S(K22 k22) {
        AbstractC10379bz0.m10865q(k22, "value");
        m5828E("status", "NORMAL", k22.toString(), false);
    }

    /* renamed from: T */
    public final void m35646T(L22 l22) {
        AbstractC10379bz0.m10865q(l22, "value");
        m5828E("type", "NORMAL", l22.toString(), false);
    }

    public final String getAddress() {
        return m5839s(SafeDKWebAppInterface.f40850j, null);
    }

    public final String getAppVersion() {
        return m5839s("appVersion", C8407a.f60103i);
    }

    public final String getCarrier() {
        return m5839s(C4933c7.f34692f1, C8408b.f60104i);
    }

    public final String getDeviceOS() {
        return m5839s(C5199nb.f36730o, C8409c.f60105i);
    }

    public final boolean getOptedIn() {
        return m5833f("optedIn", null);
    }

    public final boolean getRemoteDisableClearedByUser() {
        return this.f60102e;
    }

    public final int getRemoteDisabledReason() {
        return m5834g("remoteDisabledReason", C8411e.f60107i);
    }

    public final String getSdk() {
        return m5839s("sdk", C8412f.f60108i);
    }

    public final K22 getStatus() {
        int i = 0;
        Enum r3 = null;
        if (!this.f12146c.containsKey("status")) {
            K22 k22 = K22.SUBSCRIBED;
            m5828E("status", "NORMAL", k22 != null ? k22.toString() : null, false);
        }
        Object m5836m = m5836m("status", null);
        if (m5836m != null) {
            if (m5836m instanceof K22) {
                r3 = (Enum) m5836m;
            } else if (m5836m instanceof String) {
                Enum[] values = K22.values();
                int length = values.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Enum r5 = values[i];
                    if (AbstractC10379bz0.m10859k(r5.name(), m5836m)) {
                        r3 = r5;
                        break;
                    }
                    i++;
                }
            } else {
                r3 = (K22) m5836m;
            }
        }
        K22 k222 = (K22) r3;
        return k222 == null ? K22.SUBSCRIBED : k222;
    }

    public final L22 getType() {
        Enum r1 = null;
        Object m5836m = m5836m("type", null);
        if (m5836m != null) {
            if (m5836m instanceof L22) {
                r1 = (Enum) m5836m;
            } else if (m5836m instanceof String) {
                Enum[] values = L22.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Enum r5 = values[i];
                    if (AbstractC10379bz0.m10859k(r5.name(), m5836m)) {
                        r1 = r5;
                        break;
                    }
                    i++;
                }
            } else {
                r1 = (L22) m5836m;
            }
        }
        if (r1 != null) {
            return (L22) r1;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    public final boolean isDisabledInternally() {
        return m5833f("isDisabledInternally", C8410d.f60106i);
    }
}
