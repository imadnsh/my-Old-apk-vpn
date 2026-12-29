package p000;

import com.ironsource.C4933c7;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: o60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12357o60 implements InterfaceC13115sm0, InterfaceC10676dp0 {

    /* renamed from: c */
    public static final C12994s00 f53744c;

    /* renamed from: a */
    public final C7875pD f53745a;

    /* renamed from: b */
    public final C13338u60 f53746b;

    /* renamed from: o60$a */
    public static final class C7784a {
        public /* synthetic */ C7784a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7784a() {
        }
    }

    static {
        new C7784a(null);
        f53744c = C12994s00.f56619a;
    }

    public C12357o60(C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(c7875pD, "configModelStore");
        this.f53745a = c7875pD;
        this.f53746b = new C13338u60();
        PS0.m5634a("OneSignal: FeatureManager initializing from cached config features", null);
        try {
            m32943b((C7791oD) c7875pD.m32482a(), true);
        } catch (Throwable th) {
            PS0.m5635b("OneSignal: Failed to initialize feature states from cached config", th);
        }
        this.f53745a.m32484e(this);
    }

    /* renamed from: a */
    public final boolean m32942a(Z50 z50) {
        AbstractC10379bz0.m10865q(z50, "feature");
        C13338u60 c13338u60 = this.f53746b;
        c13338u60.getClass();
        return ((Boolean) c13338u60.f58198a.m35223a(new C12686q60(c13338u60, z50))).booleanValue();
    }

    /* renamed from: b */
    public final void m32943b(C7791oD c7791oD, boolean z) {
        Object invoke;
        C12994s00 c12994s00 = f53744c;
        c12994s00.getClass();
        C13338u60 c13338u60 = this.f53746b;
        List<String> sdkRemoteFeatureFlags = c7791oD.getSdkRemoteFeatureFlags();
        c13338u60.getClass();
        AbstractC10379bz0.m10865q(sdkRemoteFeatureFlags, "remoteKeys");
        C13611vo1 c13611vo1 = c13338u60.f58198a;
        C13175t60 c13175t60 = new C13175t60(sdkRemoteFeatureFlags, c12994s00, c13338u60, z);
        synchronized (c13611vo1) {
            invoke = c13175t60.invoke();
        }
        for (C8367wQ c8367wQ : (List) invoke) {
            PS0.m5636c("OneSignal: Feature " + c8367wQ.f59720a + " changed remotely to " + c8367wQ.f59721b + " but is NEXT_RUN, keeping current run value=" + c8367wQ.f59722c, null);
        }
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        String str2 = t01.f14307c;
        if (str2.equals("sdkRemoteFeatureFlags") || str2.equals("sdkRemoteFeatureFlagMetadata")) {
            PS0.m5634a("OneSignal: FeatureManager.onModelUpdated(property=" + str2 + ", tag=" + str + ')', null);
            try {
                m32943b((C7791oD) this.f53745a.m32482a(), false);
            } catch (Throwable th) {
                PS0.m5635b("OneSignal: Failed to refresh features on model update", th);
            }
        }
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        C7791oD c7791oD = (C7791oD) q01;
        AbstractC10379bz0.m10865q(c7791oD, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        PS0.m5634a("OneSignal: FeatureManager.onModelReplaced(tag=" + str + ')', null);
        if (str.equals("HYDRATE") || str.equals("NORMAL")) {
            try {
                m32943b(c7791oD, false);
            } catch (Throwable th) {
                PS0.m5635b("OneSignal: Failed to refresh features on model replace", th);
            }
        }
    }
}
