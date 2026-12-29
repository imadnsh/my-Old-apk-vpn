package p000;

import android.app.Activity;
import android.os.Bundle;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.runtime.ReactHostImpl;

/* renamed from: hz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C11359hz1 {

    /* renamed from: a */
    public final Activity f46740a;

    /* renamed from: b */
    public EB1 f46741b;

    /* renamed from: c */
    public final Bundle f46742c;

    /* renamed from: d */
    public final CU1 f46743d;

    /* renamed from: e */
    public final UA1 f46744e;

    /* renamed from: f */
    public final InterfaceC9029Gz1 f46745f;

    /* renamed from: g */
    public InterfaceC11724kC1 f46746g;

    /* renamed from: h */
    public final boolean f46747h;

    public C11359hz1(Activity activity, InterfaceC9029Gz1 interfaceC9029Gz1, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f46747h = AbstractC1676ZI.m8941t();
        this.f46740a = activity;
        this.f46742c = bundle;
        this.f46743d = new CU1();
        this.f46745f = interfaceC9029Gz1;
    }

    /* renamed from: a */
    public EB1 mo30153a() {
        EB1 eb1 = new EB1(this.f46740a);
        eb1.setIsFabric(this.f46747h);
        return eb1;
    }

    /* renamed from: b */
    public final InterfaceC0096BS m30154b() {
        C12207nA1 m7287a;
        if (AbstractC1676ZI.m8939r()) {
            InterfaceC9029Gz1 interfaceC9029Gz1 = this.f46745f;
            if ((interfaceC9029Gz1 != null ? ((ReactHostImpl) interfaceC9029Gz1).f26810h : null) != null) {
                if (interfaceC9029Gz1 != null) {
                    return ((ReactHostImpl) interfaceC9029Gz1).f26810h;
                }
                return null;
            }
        }
        UA1 ua1 = this.f46744e;
        if (ua1 != null && ua1.m7291e()) {
            if ((ua1 != null ? ua1.m7287a() : null) != null && ua1 != null && (m7287a = ua1.m7287a()) != null) {
                return m7287a.f52979i;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final C12207nA1 m30155c() {
        UA1 ua1 = this.f46744e;
        if (ua1 == null) {
            throw new IllegalStateException("Cannot get ReactInstanceManager without a ReactNativeHost.");
        }
        C12207nA1 m7287a = ua1.m7287a();
        AbstractC10379bz0.m10864p(m7287a, "getReactInstanceManager(...)");
        return m7287a;
    }

    /* renamed from: d */
    public final void m30156d(String str) {
        Bundle bundle = this.f46742c;
        AbstractC10379bz0.m10865q(str, "appKey");
        if (AbstractC1676ZI.m8939r()) {
            InterfaceC9029Gz1 interfaceC9029Gz1 = this.f46745f;
            if (this.f46746g == null && interfaceC9029Gz1 != null) {
                Activity activity = this.f46740a;
                AbstractC10379bz0.m10865q(activity, "context");
                C11887lC1 c11887lC1 = new C11887lC1(activity, str, bundle);
                C12050mC1 c12050mC1 = new C12050mC1(activity, c11887lC1);
                c12050mC1.setShouldLogContentAppeared(true);
                c11887lC1.m32160b(c12050mC1);
                c11887lC1.m32159a((ReactHostImpl) interfaceC9029Gz1);
                this.f46746g = c11887lC1;
            }
            InterfaceC11724kC1 interfaceC11724kC1 = this.f46746g;
            if (interfaceC11724kC1 != null) {
                ((C11887lC1) interfaceC11724kC1).m32162d();
                return;
            }
            return;
        }
        if (this.f46741b != null) {
            throw new IllegalStateException("Cannot loadApp while app is already running.");
        }
        EB1 mo30153a = mo30153a();
        this.f46741b = mo30153a;
        UA1 ua1 = this.f46744e;
        if (ua1 != null) {
            C12207nA1 m7287a = ua1.m7287a();
            mo30153a.getClass();
            AbstractC13263th0.m34717h("startReactApplication");
            try {
                UiThreadUtil.assertOnUiThread();
                R81.m6235l(mo30153a.f3200a == null, "This root view has already been attached to a catalyst instance manager");
                mo30153a.f3200a = m7287a;
                mo30153a.f3201b = str;
                mo30153a.f3202c = bundle;
                m7287a.getClass();
                AbstractC13498v50.m35056b(C12207nA1.f52970A, "ReactInstanceManager.createReactContextInBackground()");
                UiThreadUtil.assertOnUiThread();
                if (!m7287a.f52989s) {
                    m7287a.f52989s = true;
                    m7287a.m32607k();
                }
                if (((JA1) AbstractC1676ZI.f19141f).enableEagerRootViewAttachment()) {
                    if (!mo30153a.f3210k) {
                        DisplayMetrics displayMetrics = mo30153a.getContext().getResources().getDisplayMetrics();
                        mo30153a.f3211l = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
                        mo30153a.f3212m = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
                    }
                    mo30153a.m1804c();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    /* renamed from: e */
    public final void m30157e() {
        InterfaceC0096BS m30154b = m30154b();
        if (m30154b == null) {
            return;
        }
        if (!(m30154b instanceof C13040sG1)) {
            m30154b.mo622u();
            return;
        }
        if (!AbstractC1676ZI.m8939r()) {
            UiThreadUtil.runOnUiThread(new RunnableC12416oV0(this, 29));
            return;
        }
        InterfaceC9029Gz1 interfaceC9029Gz1 = this.f46745f;
        if (interfaceC9029Gz1 != null) {
            ((ReactHostImpl) interfaceC9029Gz1).m16227j("ReactDelegate.reload()");
        }
    }

    public C11359hz1(Activity activity, UA1 ua1, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC1676ZI.m8941t();
        this.f46747h = z;
        this.f46740a = activity;
        this.f46742c = bundle;
        this.f46743d = new CU1();
        this.f46744e = ua1;
    }
}
