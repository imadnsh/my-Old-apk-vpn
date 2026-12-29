package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: j60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11542j60 implements InterfaceC10839ep0, InterfaceC9810Vl0, InterfaceC10676dp0 {

    /* renamed from: f */
    public static final /* synthetic */ int f49794f = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f49795a;

    /* renamed from: b */
    public final C7875pD f49796b;

    /* renamed from: c */
    public final InterfaceC12789qm0 f49797c;

    /* renamed from: d */
    public C14217zZ1 f49798d;

    /* renamed from: e */
    public String f49799e;

    /* renamed from: j60$a */
    public static final class C7449a {
        public /* synthetic */ C7449a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7449a() {
        }
    }

    static {
        new C7449a(null);
    }

    public C11542j60(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, InterfaceC12789qm0 interfaceC12789qm0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "configModelStore");
        AbstractC10379bz0.m10865q(interfaceC12789qm0, "featureFlagsBackend");
        this.f49795a = interfaceC9864Wl0;
        this.f49796b = c7875pD;
        this.f49797c = interfaceC12789qm0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31443a(p000.C11542j60 r4, java.lang.String r5, p000.AbstractC0017AF r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof p000.C11705k60
            if (r0 == 0) goto L16
            r0 = r6
            k60 r0 = (p000.C11705k60) r0
            int r1 = r0.f50601i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f50601i = r1
            goto L1b
        L16:
            k60 r0 = new k60
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.f50599g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50601i
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            j60 r4 = r0.f50598f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L46
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p000.AbstractC13426uh0.m34954S(r6)
            qm0 r6 = r4.f49797c
            r0.f50598f = r4
            r0.f50601i = r3
            a60 r6 = (p000.C10074a60) r6
            java.lang.Object r6 = r6.m9125a(r5, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            CG1 r6 = (p000.CG1) r6
            boolean r5 = r6.f1758a
            Ti2 r0 = p000.Ti2.f14964a
            if (r5 != 0) goto L4f
            goto L81
        L4f:
            DG1 r5 = r6.f1759b
            if (r5 != 0) goto L54
            goto L81
        L54:
            java.util.List r6 = r5.f2546a
            pD r4 = r4.f49796b
            Q01 r4 = r4.m32482a()
            oD r4 = (p000.C7791oD) r4
            java.lang.String r5 = r5.f2547b
            java.util.List r1 = r4.getSdkRemoteFeatureFlags()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p000.AbstractC8207tz.m34829y1(r1)
            r2 = r6
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r2 = p000.AbstractC8207tz.m34829y1(r2)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L82
            java.lang.String r1 = r4.getSdkRemoteFeatureFlagMetadata()
            boolean r1 = p000.AbstractC10379bz0.m10859k(r5, r1)
            if (r1 == 0) goto L82
        L81:
            return r0
        L82:
            java.lang.String r1 = "sdkRemoteFeatureFlags"
            r2 = 8
            p000.Q01.m5814C(r4, r1, r6, r2)
            java.lang.String r6 = "sdkRemoteFeatureFlagMetadata"
            java.lang.String r1 = "REMOTE_FEATURE_FLAGS"
            p000.Q01.m5819I(r4, r6, r5, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11542j60.m31443a(j60, java.lang.String, AF):java.lang.Object");
    }

    /* renamed from: b */
    public final void m31444b() {
        synchronized (this) {
            try {
                String appId = ((C7791oD) this.f49796b.m32482a()).getAppId();
                if (appId.length() == 0) {
                    C14217zZ1 c14217zZ1 = this.f49798d;
                    if (c14217zZ1 != null) {
                        c14217zZ1.mo8854c(null);
                    }
                    this.f49798d = null;
                    this.f49799e = null;
                    return;
                }
                if (AbstractC10379bz0.m10859k(this.f49799e, appId)) {
                    return;
                }
                C14217zZ1 c14217zZ12 = this.f49798d;
                if (c14217zZ12 != null) {
                    c14217zZ12.mo8854c(null);
                }
                this.f49799e = appId;
                C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
                C12194n60 c12194n60 = new C12194n60(this, null);
                c8663Ae1.getClass();
                this.f49798d = C8663Ae1.m258b(c12194n60);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (AbstractC10379bz0.m10859k(t01.f14307c, RemoteConfigConstants.RequestFieldKey.APP_ID) && ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f49795a).m24995e()) {
            m31444b();
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
        LV1.m4370Z(new C12031m60(this));
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        C7791oD c7791oD = (C7791oD) q01;
        AbstractC10379bz0.m10865q(c7791oD, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if ((str.equals("HYDRATE") || str.equals("NORMAL")) && c7791oD.getAppId().length() > 0 && ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f49795a).m24995e()) {
            m31444b();
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        LV1.m4370Z(new C11868l60(this));
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f49795a).m24992b(this);
        this.f49796b.m32484e(this);
    }
}
