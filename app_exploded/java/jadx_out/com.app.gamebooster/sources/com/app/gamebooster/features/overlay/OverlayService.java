package com.app.gamebooster.features.overlay;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.p003ui.platform.ComposeView;
import androidx.media3.common.C1848C;
import com.app.gamebooster.MainApplication;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mmkv.MMKV;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8272uz;
import p000.AbstractC8978Ga2;
import p000.AbstractServiceC10770eO0;
import p000.C10987fk0;
import p000.C11037g02;
import p000.C11197gz2;
import p000.C11637jj1;
import p000.C12454oj1;
import p000.C13270tj1;
import p000.C13360uD1;
import p000.C13433uj1;
import p000.C13497v42;
import p000.C13759wj1;
import p000.C14081yi1;
import p000.C14217zZ1;
import p000.C8326vn;
import p000.C8352wB;
import p000.C9427Oi1;
import p000.C9869Wn1;
import p000.C9913Xi1;
import p000.EnumC12289nj1;
import p000.EnumC9766Uq0;
import p000.FL1;
import p000.FN0;
import p000.R71;
import p000.RQ1;
import p000.RunnableC13107sj1;
import p000.ViewOnLayoutChangeListenerC0586Iu;
import p000.Yo2;
import p000.Z81;
import p000.ZA0;
import p000.ZN0;
import p000.Zo2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/app/gamebooster/features/overlay/OverlayService;", "LeO0;", "<init>", "()V", "tj1", "LXi1;", "uiState", "Le40;", "presentation", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OverlayService extends AbstractServiceC10770eO0 {

    /* renamed from: t */
    public static final /* synthetic */ int f26618t = 0;

    /* renamed from: b */
    public WindowManager f26619b;

    /* renamed from: c */
    public ViewGroup f26620c;

    /* renamed from: d */
    public WindowManager.LayoutParams f26621d;

    /* renamed from: f */
    public ComposeView f26623f;

    /* renamed from: g */
    public WindowManager.LayoutParams f26624g;

    /* renamed from: h */
    public ComposeView f26625h;

    /* renamed from: i */
    public WindowManager.LayoutParams f26626i;

    /* renamed from: n */
    public boolean f26631n;

    /* renamed from: o */
    public boolean f26632o;

    /* renamed from: e */
    public final ViewOnLayoutChangeListenerC0586Iu f26622e = new ViewOnLayoutChangeListenerC0586Iu(this, 3);

    /* renamed from: j */
    public final C11037g02 f26627j = AbstractC8978Ga2.m2690d(null);

    /* renamed from: k */
    public final C13759wj1 f26628k = new C13759wj1();

    /* renamed from: l */
    public final C13497v42 f26629l = AbstractC13019s81.m34078U(new R71(3));

    /* renamed from: m */
    public final C11197gz2 f26630m = new C11197gz2(27, (byte) 0);

    /* renamed from: p */
    public String f26633p = "";

    /* renamed from: q */
    public final Handler f26634q = new Handler(Looper.getMainLooper());

    /* renamed from: r */
    public final RunnableC13107sj1 f26635r = new RunnableC13107sj1(this, 2);

    /* renamed from: s */
    public final C13433uj1 f26636s = new C13433uj1(this);

    /* renamed from: a */
    public final void m16026a() {
        WindowManager.LayoutParams layoutParams;
        int height;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        ViewGroup viewGroup = this.f26620c;
        if (viewGroup != null) {
            if (viewGroup.getParent() == null) {
                viewGroup = null;
            }
            if (viewGroup == null || (layoutParams = this.f26621d) == null) {
                return;
            }
            int width = viewGroup.getWidth();
            int height2 = viewGroup.getHeight();
            if (width == 0 || height2 == 0) {
                return;
            }
            C11197gz2 c11197gz2 = this.f26630m;
            C9913Xi1 c9913Xi1 = (C9913Xi1) ((C13360uD1) c11197gz2.f45980c).f58302a.getValue();
            int m16036k = m16036k() - width;
            if (m16036k < 0) {
                m16036k = 0;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowManager windowManager = this.f26619b;
                if (windowManager == null) {
                    AbstractC10379bz0.m10851d0("windowManager");
                    throw null;
                }
                currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                bounds = currentWindowMetrics.getBounds();
                height = bounds.height();
            } else {
                WindowManager windowManager2 = this.f26619b;
                if (windowManager2 == null) {
                    AbstractC10379bz0.m10851d0("windowManager");
                    throw null;
                }
                height = windowManager2.getDefaultDisplay().getHeight();
            }
            int i = height - height2;
            if (i < 0) {
                i = 0;
            }
            int i2 = c9913Xi1.f17925h;
            int i3 = c9913Xi1.f17926i;
            int m29587r = C10987fk0.m29587r(i2, 0, m16036k);
            int m29587r2 = C10987fk0.m29587r(i3, 0, i);
            if (m29587r != c9913Xi1.f17925h || m29587r2 != i3) {
                c11197gz2.m29964m(new C9427Oi1(m29587r, m29587r2));
            }
            if (layoutParams.x == m29587r && layoutParams.y == m29587r2) {
                return;
            }
            layoutParams.x = m29587r;
            layoutParams.y = m29587r2;
            WindowManager windowManager3 = this.f26619b;
            if (windowManager3 != null) {
                windowManager3.updateViewLayout(viewGroup, layoutParams);
            } else {
                AbstractC10379bz0.m10851d0("windowManager");
                throw null;
            }
        }
    }

    /* renamed from: b */
    public final void m16027b() {
        this.f26627j.m29681j(null);
        ComposeView composeView = this.f26625h;
        if (composeView != null && composeView.getParent() != null) {
            WindowManager windowManager = this.f26619b;
            if (windowManager == null) {
                AbstractC10379bz0.m10851d0("windowManager");
                throw null;
            }
            windowManager.removeView(composeView);
        }
        this.f26625h = null;
        this.f26626i = null;
    }

    /* renamed from: c */
    public final void m16028c() {
        ViewGroup viewGroup = this.f26620c;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.f26622e);
            if (viewGroup.getParent() != null) {
                WindowManager windowManager = this.f26619b;
                if (windowManager == null) {
                    AbstractC10379bz0.m10851d0("windowManager");
                    throw null;
                }
                windowManager.removeView(viewGroup);
            }
        }
        this.f26620c = null;
        this.f26621d = null;
    }

    /* renamed from: d */
    public final void m16029d() {
        ComposeView composeView = this.f26623f;
        if (composeView != null && composeView.getParent() != null) {
            WindowManager windowManager = this.f26619b;
            if (windowManager == null) {
                AbstractC10379bz0.m10851d0("windowManager");
                throw null;
            }
            windowManager.removeView(composeView);
        }
        this.f26623f = null;
        this.f26624g = null;
    }

    /* renamed from: e */
    public final C11637jj1 m16030e() {
        return (C11637jj1) this.f26629l.getValue();
    }

    /* renamed from: f */
    public final void m16031f() {
        this.f26634q.removeCallbacks(this.f26635r);
        m16027b();
        m16028c();
        m16029d();
        this.f26631n = false;
        if (this.f26632o) {
            m16040o();
        }
    }

    /* renamed from: g */
    public final ComposeView m16032g(C8352wB c8352wB) {
        ComposeView composeView = new ComposeView(this);
        composeView.setViewCompositionStrategy(Z81.f19047p);
        C13759wj1 c13759wj1 = this.f26628k;
        Yo2.m8700g(composeView, c13759wj1);
        Zo2.m9068c(composeView, c13759wj1);
        composeView.setContent(c8352wB);
        return composeView;
    }

    /* renamed from: h */
    public final void m16033h() {
        WindowManager.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f26620c;
        if (viewGroup != null) {
            if (viewGroup.getParent() == null) {
                viewGroup = null;
            }
            if (viewGroup == null || (layoutParams = this.f26621d) == null) {
                return;
            }
            C13270tj1 c13270tj1 = viewGroup instanceof C13270tj1 ? (C13270tj1) viewGroup : null;
            if (c13270tj1 != null) {
                c13270tj1.f57956a = m16036k();
            }
            viewGroup.requestLayout();
            WindowManager windowManager = this.f26619b;
            if (windowManager == null) {
                AbstractC10379bz0.m10851d0("windowManager");
                throw null;
            }
            windowManager.updateViewLayout(viewGroup, layoutParams);
            viewGroup.post(new RunnableC13107sj1(this, 0));
        }
    }

    /* renamed from: i */
    public final void m16034i() {
        this.f26634q.removeCallbacks(this.f26635r);
        m16035j();
    }

    /* renamed from: j */
    public final void m16035j() {
        if (this.f26631n) {
            return;
        }
        C11197gz2 c11197gz2 = this.f26630m;
        if (((C9913Xi1) ((C13360uD1) c11197gz2.f45980c).f58302a.getValue()).f17919b == EnumC9766Uq0.f15763a || ((C9913Xi1) ((C13360uD1) c11197gz2.f45980c).f58302a.getValue()).f17920c) {
            return;
        }
        this.f26634q.postDelayed(this.f26635r, C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* renamed from: k */
    public final int m16036k() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        if (Build.VERSION.SDK_INT < 30) {
            WindowManager windowManager = this.f26619b;
            if (windowManager != null) {
                return windowManager.getDefaultDisplay().getWidth();
            }
            AbstractC10379bz0.m10851d0("windowManager");
            throw null;
        }
        WindowManager windowManager2 = this.f26619b;
        if (windowManager2 == null) {
            AbstractC10379bz0.m10851d0("windowManager");
            throw null;
        }
        currentWindowMetrics = windowManager2.getCurrentWindowMetrics();
        bounds = currentWindowMetrics.getBounds();
        return bounds.width();
    }

    /* renamed from: l */
    public final void m16037l() {
        this.f26631n = true;
        m16027b();
        this.f26634q.removeCallbacks(this.f26635r);
        m16027b();
        m16028c();
        m16029d();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(Math.min(C10987fk0.m29576l0(399 * getResources().getDisplayMetrics().density), m16036k()), -2, 2038, 40, -3);
        layoutParams.gravity = 8388661;
        layoutParams.x = 0;
        layoutParams.y = C10987fk0.m29576l0(8 * getResources().getDisplayMetrics().density);
        ComposeView m16032g = m16032g(new C8352wB(new C12454oj1(this, 4), true, -1987549713));
        this.f26620c = m16032g;
        WindowManager windowManager = this.f26619b;
        if (windowManager != null) {
            windowManager.addView(m16032g, layoutParams);
        } else {
            AbstractC10379bz0.m10851d0("windowManager");
            throw null;
        }
    }

    /* renamed from: m */
    public final void m16038m() {
        this.f26631n = false;
        m16027b();
        m16029d();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2038, 56, -3);
        ComposeView m16032g = m16032g(new C8352wB(new C12454oj1(this, 3), true, -1147342316));
        this.f26624g = layoutParams;
        this.f26623f = m16032g;
        WindowManager windowManager = this.f26619b;
        if (windowManager == null) {
            AbstractC10379bz0.m10851d0("windowManager");
            throw null;
        }
        windowManager.addView(m16032g, layoutParams);
        m16028c();
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 2038, 808, -3);
        layoutParams2.gravity = 8388659;
        C9913Xi1 c9913Xi1 = (C9913Xi1) ((C13360uD1) this.f26630m.f45980c).f58302a.getValue();
        layoutParams2.x = c9913Xi1.f17925h;
        layoutParams2.y = c9913Xi1.f17926i;
        ComposeView m16032g2 = m16032g(new C8352wB(new C12454oj1(this, 1), true, -1111218658));
        C13270tj1 c13270tj1 = new C13270tj1(this);
        c13270tj1.f57956a = Integer.MAX_VALUE;
        c13270tj1.f57956a = m16036k();
        C13759wj1 c13759wj1 = this.f26628k;
        Yo2.m8700g(c13270tj1, c13759wj1);
        Zo2.m9068c(c13270tj1, c13759wj1);
        c13270tj1.addView(m16032g2);
        this.f26621d = layoutParams2;
        this.f26620c = c13270tj1;
        WindowManager windowManager2 = this.f26619b;
        if (windowManager2 == null) {
            AbstractC10379bz0.m10851d0("windowManager");
            throw null;
        }
        windowManager2.addView(c13270tj1, layoutParams2);
        c13270tj1.addOnLayoutChangeListener(this.f26622e);
        c13270tj1.post(new RunnableC13107sj1(this, 1));
        m16035j();
    }

    /* renamed from: n */
    public final void m16039n() {
        if (!((C9913Xi1) ((C13360uD1) this.f26630m.f45980c).f58302a.getValue()).f17933p) {
            m16031f();
        } else if (this.f26631n) {
            m16037l();
        } else {
            m16038m();
        }
    }

    /* renamed from: o */
    public final void m16040o() {
        MMKV.m27102b(getApplicationContext(), AbstractC0804Lz.m4593j(getApplicationContext().getFilesDir().getAbsolutePath(), "/mmkv"));
        MMKV m27103c = MMKV.m27103c();
        C9913Xi1 c9913Xi1 = (C9913Xi1) ((C13360uD1) this.f26630m.f45980c).f58302a.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("overlay_enabled", c9913Xi1.f17933p);
        List list = c9913Xi1.f17927j;
        EnumC12289nj1 enumC12289nj1 = EnumC12289nj1.f53410b;
        jSONObject.put("wifi_distance_enabled", list.contains(enumC12289nj1));
        EnumC12289nj1 enumC12289nj12 = EnumC12289nj1.f53411c;
        jSONObject.put("ping_enabled", list.contains(enumC12289nj12));
        EnumC12289nj1 enumC12289nj13 = EnumC12289nj1.f53413e;
        jSONObject.put("ram_enabled", list.contains(enumC12289nj13));
        EnumC12289nj1 enumC12289nj14 = EnumC12289nj1.f53416h;
        jSONObject.put("battery_enabled", list.contains(enumC12289nj14));
        EnumC12289nj1 enumC12289nj15 = EnumC12289nj1.f53414f;
        jSONObject.put("phone_temperature_enabled", list.contains(enumC12289nj15));
        EnumC12289nj1 enumC12289nj16 = EnumC12289nj1.f53415g;
        jSONObject.put("cpu_usage_enabled", list.contains(enumC12289nj16));
        boolean z = c9913Xi1.f17930m;
        jSONObject.put("network_monitor_enabled", z);
        String jSONObject2 = jSONObject.toString();
        AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
        m27103c.m27105a("overlay_analytics_pending_config", jSONObject2);
        Log.d("OverlayService", "writeConfigToMMKV: analytics — ".concat(jSONObject2));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("schema_version", 1);
        jSONObject3.put("active", c9913Xi1.f17933p);
        jSONObject3.put("autoHide", c9913Xi1.f17931n);
        jSONObject3.put("notifyMe", z);
        jSONObject3.put("opacityValue", c9913Xi1.f17922e);
        jSONObject3.put("overlapSizeValue", c9913Xi1.f17923f);
        jSONObject3.put("orientationState", c9913Xi1.f17932o.name());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("CONNECTION_DISTANCE", list.contains(enumC12289nj1));
        jSONObject4.put("PING", list.contains(enumC12289nj12));
        jSONObject4.put("RAM", list.contains(enumC12289nj13));
        jSONObject4.put("BATTERY", list.contains(enumC12289nj14));
        jSONObject4.put("TEMPERATURE", list.contains(enumC12289nj15));
        jSONObject4.put("CPU", list.contains(enumC12289nj16));
        jSONObject3.put("pills", jSONObject4);
        String jSONObject5 = jSONObject3.toString();
        AbstractC10379bz0.m10864p(jSONObject5, "toString(...)");
        m27103c.m27105a("overlay_pending_state_sync", jSONObject5);
        Log.d("OverlayService", "writeConfigToMMKV: state sync — ".concat(jSONObject5));
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        C13759wj1 c13759wj1 = this.f26628k;
        FL1 fl1 = c13759wj1.f59909b;
        fl1.f4170a.m2559c();
        fl1.m2255a(null);
        ZN0 zn0 = c13759wj1.f59908a;
        FN0 fn0 = FN0.f4190c;
        zn0.m8952d("setCurrentState");
        zn0.m8954f(fn0);
        FN0 fn02 = FN0.f4191d;
        zn0.m8952d("setCurrentState");
        zn0.m8954f(fn02);
        FN0 fn03 = FN0.f4192e;
        zn0.m8952d("setCurrentState");
        zn0.m8954f(fn03);
        Object systemService = getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f26619b = (WindowManager) systemService;
        boolean z = MainApplication.f26602e;
        C13433uj1 c13433uj1 = this.f26636s;
        AbstractC10379bz0.m10865q(c13433uj1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MainApplication.f26603f.add(c13433uj1);
        if (MainApplication.f26602e) {
            c13433uj1.f58625a.m16031f();
            return;
        }
        OverlayService overlayService = c13433uj1.f58625a;
        overlayService.f26630m.m29964m(C14081yi1.f61344a);
        overlayService.m16039n();
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onDestroy() {
        C8326vn c8326vn;
        super.onDestroy();
        Log.d("OverlayService", "onDestroy: stopping service");
        m16031f();
        C11637jj1 m16030e = m16030e();
        C14217zZ1 c14217zZ1 = m16030e.f50288f;
        Boolean valueOf = c14217zZ1 != null ? Boolean.valueOf(c14217zZ1.isActive()) : null;
        Set keySet = m16030e.f50287e.keySet();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC12289nj1) it.next()).name());
        }
        Log.d("OverlayMetricsManager", "stopAll: cancelling sessionStatsJob=" + valueOf + " jobs=" + arrayList);
        C14217zZ1 c14217zZ12 = m16030e.f50288f;
        if (c14217zZ12 != null) {
            c14217zZ12.mo8854c(null);
        }
        m16030e.f50288f = null;
        Iterator it2 = m16030e.f50287e.values().iterator();
        while (it2.hasNext()) {
            ((ZA0) it2.next()).mo8854c(null);
        }
        m16030e.f50287e.clear();
        try {
            WeakReference weakReference = m16030e.f50283a;
            Context context = weakReference != null ? (Context) weakReference.get() : null;
            if (context != null && (c8326vn = m16030e.f50289g) != null && c8326vn.f59338b) {
                context.unregisterReceiver(c8326vn);
                c8326vn.f59338b = false;
            }
        } catch (IllegalArgumentException e) {
            e.getStackTrace();
        }
        m16030e.f50289g = null;
        C9869Wn1 c9869Wn1 = m16030e.f50290h;
        if (c9869Wn1 != null) {
            C14217zZ1 c14217zZ13 = c9869Wn1.f17189d;
            if (c14217zZ13 != null) {
                c14217zZ13.mo8854c(null);
            }
            c9869Wn1.f17189d = null;
            c9869Wn1.f17190e = null;
        }
        m16030e.f50290h = null;
        RQ1 rq1 = m16030e.f50294l;
        C14217zZ1 c14217zZ14 = (C14217zZ1) rq1.f13112d;
        if (c14217zZ14 != null) {
            c14217zZ14.mo8854c(null);
        }
        rq1.f13112d = null;
        synchronized (m16030e.f50295m) {
            m16030e.f50296n.clear();
        }
        m16030e.f50297o = null;
        C11637jj1.m31738e();
        Log.d("OverlayMetricsManager", "stopAll: done");
        boolean z = MainApplication.f26602e;
        C13433uj1 c13433uj1 = this.f26636s;
        AbstractC10379bz0.m10865q(c13433uj1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MainApplication.f26603f.remove(c13433uj1);
        ZN0 zn0 = this.f26628k.f59908a;
        FN0 fn0 = FN0.f4188a;
        zn0.m8952d("setCurrentState");
        zn0.m8954f(fn0);
        Log.d("OverlayService", "onDestroy: done");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00de, code lost:
    
        if (r0 != null) goto L63;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.features.overlay.OverlayService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        Log.d("OverlayService", "onTaskRemoved: app removed from recents — stopping overlay service");
        m16031f();
        stopSelf();
    }
}
