package com.ironsource;

import android.content.Context;
import android.os.Handler;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC5033h9;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC10379bz0;
import p000.C12564pN0;
import p000.C13542vN0;
import p000.C14192zN0;
import p000.Zx2;

/* renamed from: com.ironsource.cg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4942cg {

    /* renamed from: a */
    private final InterfaceC5033h9.a f34803a;

    /* renamed from: b */
    private final WeakReference<TestSuiteActivity> f34804b;

    /* renamed from: c */
    private final Handler f34805c;

    /* renamed from: d */
    private final AtomicReference<LevelPlayBannerAdView> f34806d;

    /* renamed from: e */
    private final AtomicReference<C13542vN0> f34807e;

    /* renamed from: f */
    private final AtomicReference<C14192zN0> f34808f;

    public C4942cg(TestSuiteActivity testSuiteActivity, Handler handler) {
        AbstractC10379bz0.m10865q(testSuiteActivity, "activity");
        AbstractC10379bz0.m10865q(handler, "handler");
        this.f34803a = C4957dc.f34873x.m21535a().mo20165d();
        this.f34804b = new WeakReference<>(testSuiteActivity);
        this.f34805c = handler;
        this.f34806d = new AtomicReference<>();
        this.f34807e = new AtomicReference<>();
        this.f34808f = new AtomicReference<>();
    }

    /* renamed from: a */
    public final void m21340a(C5097kg c5097kg, String str, int i, int i2) {
        AbstractC10379bz0.m10865q(c5097kg, "loadAdConfig");
        AbstractC10379bz0.m10865q(str, "description");
        m21338a();
        TestSuiteActivity m21334b = m21334b();
        if (m21334b == null) {
            return;
        }
        this.f34803a.mo21910a(c5097kg);
        m21332a(c5097kg);
        LevelPlayAdSize m23180b = C5204ng.f36792a.m23180b(str, i, i2);
        AbstractC10379bz0.m10865q(m23180b, C5126m4.i.f35945R);
        C12564pN0 c12564pN0 = new C12564pN0(m23180b, null);
        AtomicReference<LevelPlayBannerAdView> atomicReference = this.f34806d;
        String m22214b = c5097kg.m22214b();
        if (m22214b == null) {
            m22214b = "";
        }
        LevelPlayBannerAdView levelPlayBannerAdView = new LevelPlayBannerAdView(m21334b, m22214b, c12564pN0);
        levelPlayBannerAdView.setBannerListener(new C4961dg());
        C3638Ta c3638Ta = levelPlayBannerAdView.f41401a;
        c3638Ta.m19770j();
        c3638Ta.m19769i();
        atomicReference.set(levelPlayBannerAdView);
    }

    /* renamed from: b */
    public final void m21341b(C5097kg c5097kg) {
        AbstractC10379bz0.m10865q(c5097kg, "loadAdConfig");
        this.f34803a.mo21910a(c5097kg);
        m21332a(c5097kg);
        AtomicReference<C13542vN0> atomicReference = this.f34807e;
        String m22214b = c5097kg.m22214b();
        if (m22214b == null) {
            m22214b = "";
        }
        C13542vN0 c13542vN0 = new C13542vN0(m22214b);
        C5040hg c5040hg = new C5040hg();
        C5275rb c5275rb = c13542vN0.f59022a;
        c5275rb.m23573a(c5040hg);
        c5275rb.m23576d();
        atomicReference.set(c13542vN0);
    }

    /* renamed from: e */
    public final void m21345e() {
        TestSuiteActivity m21334b = m21334b();
        if (m21334b == null) {
            return;
        }
        C13542vN0 c13542vN0 = this.f34807e.get();
        c13542vN0.getClass();
        c13542vN0.f59022a.m23571a(m21334b, null);
    }

    /* renamed from: f */
    public final void m21346f() {
        TestSuiteActivity m21334b = m21334b();
        if (m21334b == null) {
            return;
        }
        C14192zN0 c14192zN0 = this.f34808f.get();
        c14192zN0.getClass();
        c14192zN0.f61800a.m18130a(m21334b, null);
    }

    /* renamed from: c */
    public final boolean m21343c() {
        C13542vN0 c13542vN0 = this.f34807e.get();
        if (c13542vN0 != null) {
            return c13542vN0.f59022a.m23575c();
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m21344d() {
        C14192zN0 c14192zN0 = this.f34808f.get();
        if (c14192zN0 != null) {
            return c14192zN0.f61800a.m18132b();
        }
        return false;
    }

    /* renamed from: c */
    public final void m21342c(C5097kg c5097kg) {
        AbstractC10379bz0.m10865q(c5097kg, "loadAdConfig");
        this.f34803a.mo21910a(c5097kg);
        m21332a(c5097kg);
        AtomicReference<C14192zN0> atomicReference = this.f34808f;
        String m22214b = c5097kg.m22214b();
        if (m22214b == null) {
            m22214b = "";
        }
        C14192zN0 c14192zN0 = new C14192zN0(m22214b);
        C5261qg c5261qg = new C5261qg();
        C3352Db c3352Db = c14192zN0.f61800a;
        c3352Db.m18129a(c5261qg);
        c3352Db.m18133c();
        atomicReference.set(c14192zN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m21335b(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        testSuiteActivity.getContainer().removeView(levelPlayBannerAdView);
    }

    /* renamed from: b */
    private final TestSuiteActivity m21334b() {
        return this.f34804b.get();
    }

    /* renamed from: a */
    public final void m21339a(double d) {
        LevelPlayBannerAdView levelPlayBannerAdView;
        TestSuiteActivity m21334b = m21334b();
        if (m21334b == null || (levelPlayBannerAdView = this.f34806d.get()) == null || levelPlayBannerAdView.getParent() != null) {
            return;
        }
        this.f34805c.post(new Zx2(m21334b, levelPlayBannerAdView, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21333a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        testSuiteActivity.getContainer().addView(levelPlayBannerAdView, C5334sg.f37810a.m24187a((Context) testSuiteActivity));
    }

    /* renamed from: a */
    public final void m21338a() {
        LevelPlayBannerAdView andSet;
        TestSuiteActivity m21334b = m21334b();
        if (m21334b == null || (andSet = this.f34806d.getAndSet(null)) == null) {
            return;
        }
        andSet.f41401a.m19763b();
        this.f34805c.post(new Zx2(m21334b, andSet, 0));
    }

    /* renamed from: a */
    private final void m21332a(C5097kg c5097kg) {
        String m22212a = c5097kg.m22212a();
        if (m22212a != null) {
            C5141c.m22536c().m22552a(c5097kg.m22215c(), m22212a);
        } else {
            IronLog.INTERNAL.verbose("applyTestMode: adNetworkName is null");
        }
    }
}
