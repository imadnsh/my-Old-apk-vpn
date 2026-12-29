package p000;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: v60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13501v60 implements InterfaceC13278tm0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f58843a;

    /* renamed from: b */
    public final C7875pD f58844b;

    /* renamed from: c */
    public final C13497v42 f58845c;

    /* renamed from: d */
    public final AtomicBoolean f58846d;

    /* renamed from: v60$a */
    public static final class C8281a extends EI0 implements InterfaceC13254te0 {
        public C8281a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) C13501v60.this.f58843a).f38468e;
            AbstractC10379bz0.m10862n(context);
            return new C8419x9(context);
        }
    }

    public C13501v60(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f58843a = interfaceC9864Wl0;
        this.f58844b = c7875pD;
        this.f58845c = AbstractC13019s81.m34078U(new C8281a());
        this.f58846d = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public final String m35078a() {
        try {
            C7791oD c7791oD = (C7791oD) this.f58844b.m32482a();
            boolean isInitializedWithRemote = c7791oD.isInitializedWithRemote();
            String appId = c7791oD.getAppId();
            String dashboardSenderAppId = c7791oD.getDashboardSenderAppId();
            String googleProjectNumber = c7791oD.getGoogleProjectNumber();
            AbstractC10379bz0.m10865q(appId, RemoteConfigConstants.RequestFieldKey.APP_ID);
            if (!isInitializedWithRemote || !AbstractC10379bz0.m10859k(dashboardSenderAppId, appId)) {
                googleProjectNumber = null;
            }
            String m35323a = ((C8419x9) this.f58845c.getValue()).m35656a(googleProjectNumber).m35323a();
            if (!this.f58846d.compareAndSet(false, true)) {
                return m35323a;
            }
            PS0.m5634a("HttpClient: OneSignal-Fid-Env " + m35323a, null);
            return m35323a;
        } catch (Throwable th) {
            PS0.m5634a("HttpClient: OneSignal-Fid-Env probe failed", th);
            return "";
        }
    }
}
