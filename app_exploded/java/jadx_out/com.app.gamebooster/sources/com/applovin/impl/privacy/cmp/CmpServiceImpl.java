package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2643m0;
import com.applovin.impl.privacy.cmp.C2725a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class CmpServiceImpl implements AppLovinCmpService, C2725a.a {

    /* renamed from: a */
    private final C2782l f25244a;

    /* renamed from: e */
    private AppLovinCmpError f25248e;

    /* renamed from: f */
    private InterfaceC2723e f25249f;

    /* renamed from: g */
    private InterfaceC2724f f25250g;

    /* renamed from: c */
    private final Object f25246c = new Object();

    /* renamed from: d */
    private EnumC2722d f25247d = EnumC2722d.NONE;

    /* renamed from: b */
    private final C2725a f25245b = m13725c();

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a */
    public class C2719a implements InterfaceC2723e {

        /* renamed from: a */
        final /* synthetic */ AppLovinCmpService.OnCompletedListener f25251a;

        /* renamed from: b */
        final /* synthetic */ Activity f25252b;

        /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a$a */
        public class a implements InterfaceC2724f {
            public a() {
            }

            @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC2724f
            /* renamed from: a */
            public void mo11510a(AppLovinCmpError appLovinCmpError) {
                C2719a.this.f25251a.onCompleted(appLovinCmpError);
            }
        }

        public C2719a(AppLovinCmpService.OnCompletedListener onCompletedListener, Activity activity) {
            this.f25251a = onCompletedListener;
            this.f25252b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC2723e
        /* renamed from: a */
        public void mo11509a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                this.f25251a.onCompleted(appLovinCmpError);
            } else {
                CmpServiceImpl.this.showCmp(this.f25252b, new a());
            }
        }
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$b */
    public class RunnableC2720b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f25255a;

        public RunnableC2720b(Activity activity) {
            this.f25255a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f25245b.m13752b(this.f25255a, CmpServiceImpl.this.m13718a(), CmpServiceImpl.this);
        }
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$c */
    public class RunnableC2721c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f25257a;

        public RunnableC2721c(Activity activity) {
            this.f25257a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f25245b.m13750a(this.f25257a, CmpServiceImpl.this.m13718a(), CmpServiceImpl.this);
        }
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$d */
    public enum EnumC2722d {
        NONE,
        LOADING,
        COMPLETED
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$e */
    public interface InterfaceC2723e {
        /* renamed from: a */
        void mo11509a(AppLovinCmpError appLovinCmpError);
    }

    /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$f */
    public interface InterfaceC2724f {
        /* renamed from: a */
        void mo11510a(AppLovinCmpError appLovinCmpError);
    }

    public CmpServiceImpl(C2782l c2782l) {
        this.f25244a = c2782l;
    }

    /* renamed from: c */
    private C2725a m13725c() {
        if (AbstractC2817t7.m15187a("com.google.android.ump.ConsentForm")) {
            return new C2725a(this.f25244a);
        }
        if (!this.f25244a.m14717y().m15416j()) {
            return null;
        }
        C2803p.m15046h("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://support.axon.ai/en/max/android/overview/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    }

    /* renamed from: d */
    private void m13726d() {
        if (hasSupportedCmp()) {
            this.f25245b.m13753c();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public boolean hasSupportedCmp() {
        return this.f25245b != null;
    }

    public void loadCmp(Activity activity, InterfaceC2723e interfaceC2723e) {
        m13720a(activity, interfaceC2723e);
    }

    @Override // com.applovin.impl.privacy.cmp.C2725a.a
    public void onFlowHidden(Bundle bundle) {
        m13724b((AppLovinCmpError) null);
        m13723b();
    }

    @Override // com.applovin.impl.privacy.cmp.C2725a.a
    public void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl) {
        m13723b();
        synchronized (this.f25246c) {
            try {
                if (this.f25249f == null) {
                    this.f25247d = EnumC2722d.COMPLETED;
                    this.f25248e = cmpErrorImpl;
                } else {
                    this.f25247d = EnumC2722d.NONE;
                    m13721a(cmpErrorImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.privacy.cmp.C2725a.a
    public void onFlowLoaded(Bundle bundle) {
        synchronized (this.f25246c) {
            try {
                if (this.f25249f == null) {
                    this.f25247d = EnumC2722d.COMPLETED;
                } else {
                    this.f25247d = EnumC2722d.NONE;
                    m13721a((AppLovinCmpError) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.privacy.cmp.C2725a.a
    public void onFlowShowFailed(CmpErrorImpl cmpErrorImpl) {
        m13724b(cmpErrorImpl);
        m13723b();
    }

    public void preloadCmp(Activity activity) {
        m13720a(activity, null);
    }

    public void showCmp(Activity activity, InterfaceC2724f interfaceC2724f) {
        RunnableC2720b runnableC2720b = new RunnableC2720b(activity);
        this.f25250g = interfaceC2724f;
        if (this.f25245b.m13755e()) {
            AppLovinSdkUtils.runOnUiThread(runnableC2720b);
        } else {
            runnableC2720b.run();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public void showCmpForExistingUser(Activity activity, AppLovinCmpService.OnCompletedListener onCompletedListener) {
        this.f25244a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25244a.m14635Q().m15050a("AppLovinCmpService", "showCmpForExistingUser(activity=" + activity + ", completedListener=" + onCompletedListener + ")");
        }
        if (!this.f25244a.m14717y().m15416j()) {
            C2803p.m15046h("AppLovinCmpService", "Unable to show CMP for existing user. Please enable the consent flow.");
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "Consent flow is not enabled"));
        } else if (!hasSupportedCmp()) {
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        } else {
            m13726d();
            loadCmp(activity, new C2719a(onCompletedListener, activity));
        }
    }

    public String toString() {
        return "[CmpService]";
    }

    /* renamed from: a */
    private void m13721a(AppLovinCmpError appLovinCmpError) {
        InterfaceC2723e interfaceC2723e = this.f25249f;
        if (interfaceC2723e == null) {
            return;
        }
        interfaceC2723e.mo11509a(appLovinCmpError);
        this.f25249f = null;
        this.f25248e = null;
    }

    /* renamed from: b */
    private void m13724b(AppLovinCmpError appLovinCmpError) {
        InterfaceC2724f interfaceC2724f = this.f25250g;
        if (interfaceC2724f == null) {
            return;
        }
        interfaceC2724f.mo11510a(appLovinCmpError);
        this.f25250g = null;
    }

    /* renamed from: b */
    private void m13723b() {
        C2725a c2725a = this.f25245b;
        if (c2725a == null) {
            return;
        }
        c2725a.m13749a();
    }

    /* renamed from: a */
    private void m13720a(Activity activity, InterfaceC2723e interfaceC2723e) {
        boolean z;
        if (!hasSupportedCmp()) {
            if (interfaceC2723e != null) {
                interfaceC2723e.mo11509a(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
                return;
            }
            return;
        }
        synchronized (this.f25246c) {
            if (interfaceC2723e != null) {
                try {
                    this.f25249f = interfaceC2723e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            EnumC2722d enumC2722d = this.f25247d;
            EnumC2722d enumC2722d2 = EnumC2722d.NONE;
            if (enumC2722d == enumC2722d2) {
                this.f25247d = EnumC2722d.LOADING;
                z = false;
            } else {
                if (enumC2722d == EnumC2722d.LOADING) {
                    return;
                }
                this.f25247d = enumC2722d2;
                z = true;
            }
            if (z) {
                m13721a(this.f25248e);
                return;
            }
            RunnableC2721c runnableC2721c = new RunnableC2721c(activity);
            if (this.f25245b.m13754d()) {
                AppLovinSdkUtils.runOnUiThread(runnableC2721c);
            } else {
                runnableC2721c.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2643m0 m13718a() {
        return new C2643m0(this.f25244a.m14717y().m15410d());
    }
}
