package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2574f1;
import com.applovin.impl.C2691n1;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.RunnableC8319vg;
import p000.ViewOnClickListenerC7924pv;
import p000.Zy2;

/* renamed from: com.applovin.impl.f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2574f1 implements C2691n1.a {

    /* renamed from: m */
    private static WeakReference f24073m;

    /* renamed from: n */
    private static final AtomicBoolean f24074n = new AtomicBoolean();

    /* renamed from: a */
    private final C2782l f24075a;

    /* renamed from: b */
    private final Context f24076b;

    /* renamed from: c */
    private final Map f24077c;

    /* renamed from: e */
    private final C2564e1 f24079e;

    /* renamed from: g */
    private C2691n1 f24081g;

    /* renamed from: h */
    private C2650m7 f24082h;

    /* renamed from: i */
    private int f24083i;

    /* renamed from: j */
    private boolean f24084j;

    /* renamed from: k */
    private long f24085k;

    /* renamed from: l */
    private boolean f24086l;

    /* renamed from: d */
    private final Object f24078d = new Object();

    /* renamed from: f */
    private WeakReference f24080f = new WeakReference(null);

    /* renamed from: com.applovin.impl.f1$a */
    public class a extends LinkedHashMap {
        public a(int i) {
            super(i);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > 10;
        }
    }

    /* renamed from: com.applovin.impl.f1$b */
    public class b extends AbstractC2532b {
        public b() {
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                C2803p.m15045g("AppLovinSdk", "Started Creative Debugger");
                if (!C2574f1.this.m12214h() || C2574f1.f24073m.get() != activity) {
                    MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity) activity;
                    WeakReference unused = C2574f1.f24073m = new WeakReference(maxCreativeDebuggerActivity);
                    maxCreativeDebuggerActivity.m12051a(C2574f1.this.f24079e, C2574f1.this.f24075a.m14679e());
                }
                C2574f1.f24074n.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                C2803p.m15045g("AppLovinSdk", "Creative Debugger destroyed");
                WeakReference unused = C2574f1.f24073m = null;
            }
        }
    }

    /* renamed from: com.applovin.impl.f1$c */
    public class c implements AbstractC2552d.b {

        /* renamed from: a */
        final /* synthetic */ Object f24089a;

        public c(Object obj) {
            this.f24089a = obj;
        }

        @Override // com.applovin.impl.AbstractC2552d.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo1803a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
            maxCreativeDebuggerDisplayedAdActivity.m13688a(new C2738r1(this.f24089a, C2574f1.this.f24075a.m14626J().m15025b()), C2574f1.this.f24075a);
            C2574f1.f24074n.set(false);
        }
    }

    public C2574f1(C2782l c2782l) {
        this.f24075a = c2782l;
        Context m14609p = C2782l.m14609p();
        this.f24076b = m14609p;
        this.f24077c = new a(10);
        this.f24079e = new C2564e1(m14609p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m12217j() {
        this.f24083i = 0;
    }

    /* renamed from: m */
    private void m12218m() {
        this.f24075a.m14679e().m11863a(new b());
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: k */
    public void m12226k() {
        C2691n1 c2691n1 = this.f24081g;
        if (c2691n1 != null) {
            c2691n1.m13505b();
        }
    }

    /* renamed from: l */
    public void m12227l() {
        if (m12225g()) {
            this.f24084j = ((Boolean) this.f24075a.m14652a(C2548c5.f23774q1)).booleanValue();
            if (this.f24081g == null) {
                this.f24081g = new C2691n1(this.f24075a, this);
            }
            this.f24081g.m13504a();
        }
    }

    /* renamed from: n */
    public void m12228n() {
        ArrayList arrayList;
        if (m12214h() || !f24074n.compareAndSet(false, true)) {
            C2803p.m15046h("AppLovinSdk", "Creative Debugger is already showing");
            return;
        }
        Object m15021a = this.f24075a.m14626J().m15021a();
        if (m15021a != null) {
            m12209e(m15021a);
            return;
        }
        synchronized (this.f24078d) {
            arrayList = new ArrayList(this.f24077c.values());
        }
        Collections.reverse(arrayList);
        this.f24079e.m12127a(arrayList, this.f24075a);
        if (!this.f24086l) {
            m12218m();
            this.f24086l = true;
        }
        C2803p.m15045g("AppLovinSdk", "Starting Creative Debugger...");
        AbstractC2552d.m12026a(this.f24076b, MaxCreativeDebuggerActivity.class);
    }

    /* renamed from: e */
    private void m12209e(Object obj) {
        C2803p.m15045g("AppLovinSdk", "Starting Creative Debugger for current fullscreen ad...");
        AbstractC2552d.m12027a(this.f24076b, MaxCreativeDebuggerDisplayedAdActivity.class, this.f24075a.m14679e(), new c(obj));
    }

    /* renamed from: f */
    private Drawable m12210f() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb(5, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 170));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m12214h() {
        WeakReference weakReference = f24073m;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m12215i() {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.f24085k);
        if (this.f24085k == 0 || seconds < 10) {
            return;
        }
        this.f24075a.m14617E().m12563a(C2595h2.f24293d, "showingMediationDebuggerFromHoldingCreativeDebuggerButton");
        this.f24075a.m14649Y0();
    }

    @Override // com.applovin.impl.C2691n1.a
    /* renamed from: b */
    public void mo12223b() {
        if (this.f24083i == 0) {
            this.f24082h = C2650m7.m13035a(TimeUnit.SECONDS.toMillis(3L), this.f24075a, new Zy2(this, 0));
        }
        int i = this.f24083i;
        if (i % 2 == 0) {
            this.f24083i = i + 1;
        }
    }

    /* renamed from: g */
    public boolean m12225g() {
        return ((Boolean) this.f24075a.m14652a(C2548c5.f23765p1)).booleanValue() && this.f24075a.m14700p0().isCreativeDebuggerEnabled();
    }

    /* renamed from: c */
    private boolean m12204c(Object obj) {
        MaxAdFormat format;
        if (obj instanceof AbstractC2770b) {
            format = ((AbstractC2770b) obj).getAdZone().m15265d();
        } else {
            format = obj instanceof AbstractC2546c3 ? ((AbstractC2546c3) obj).getFormat() : null;
        }
        return format != null && format.isFullscreenAd();
    }

    /* renamed from: d */
    public void m12224d(Object obj) {
        if (m12225g() && obj != null) {
            if (!AbstractC2501a4.m11540a(obj) || m12204c(obj)) {
                String m12200b = m12200b(obj);
                synchronized (this.f24078d) {
                    try {
                        C2738r1 c2738r1 = (C2738r1) this.f24077c.get(m12200b);
                        if (c2738r1 != null) {
                            c2738r1.m13932a(obj);
                        } else {
                            this.f24077c.put(m12200b, new C2738r1(obj, System.currentTimeMillis()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m12207e() {
        if (m12225g() && this.f24080f.get() == null && !m12214h()) {
            Activity m11864b = this.f24075a.m14679e().m11864b();
            if (m11864b == null) {
                this.f24075a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24075a.m14635Q().m15053b("AppLovinSdk", "Failed to display Creative Debugger button");
                }
            } else {
                View findViewById = m11864b.findViewById(R.id.content);
                if (findViewById instanceof FrameLayout) {
                    final FrameLayout frameLayout = (FrameLayout) findViewById;
                    final View m12191a = m12191a(frameLayout, m11864b);
                    frameLayout.addView(m12191a);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    alphaAnimation.setDuration(150L);
                    m12191a.startAnimation(alphaAnimation);
                    ViewTreeObserver viewTreeObserver = findViewById.getViewTreeObserver();
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: Yy2
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            C2574f1.this.m12194a(m12191a, frameLayout);
                        }
                    };
                    viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                    AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC8319vg(this, m12191a, frameLayout, viewTreeObserver, onGlobalLayoutListener, 7), TimeUnit.SECONDS.toMillis(5L));
                    this.f24080f = new WeakReference(m12191a);
                }
            }
        }
    }

    @Override // com.applovin.impl.C2691n1.a
    /* renamed from: a */
    public void mo12220a() {
        int i = this.f24083i;
        if (i % 2 == 1) {
            this.f24083i = i + 1;
        }
        if (this.f24083i / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread(new Zy2(this, 1));
            this.f24083i = 0;
            this.f24082h.m13046a();
        }
    }

    /* renamed from: b */
    private void m12201b(View view, FrameLayout frameLayout) {
        if (this.f24084j) {
            view.setOnTouchListener(null);
            this.f24085k = 0L;
        }
        frameLayout.removeView(view);
        this.f24080f = new WeakReference(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12194a(View view, FrameLayout frameLayout) {
        if (view.getParent() != null || this.f24080f.get() == null) {
            return;
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12195a(View view, FrameLayout frameLayout, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (this.f24085k > 0 && this.f24084j) {
            view.setVisibility(4);
        } else {
            m12201b(view, frameLayout);
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* renamed from: b */
    public String m12222b(C2738r1 c2738r1) {
        AbstractC2770b m13934c = c2738r1.m13934c();
        AbstractC2546c3 m13936e = c2738r1.m13936e();
        if (m13934c == null) {
            if (m13936e != null) {
                return m13936e.m11920E();
            }
            return null;
        }
        return "json_v3!" + Base64.encodeToString(m13934c.getOriginalFullResponse().toString().getBytes(), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, android.widget.ImageButton, android.widget.ImageView] */
    /* renamed from: a */
    private View m12191a(final FrameLayout frameLayout, Activity activity) {
        Button button;
        int dpToPx = AppLovinSdkUtils.dpToPx(activity, 40);
        int i = dpToPx / 10;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPx, dpToPx, 8388629);
        layoutParams.setMargins(i, i, i, i);
        try {
            ?? imageButton = new ImageButton(activity);
            imageButton.setImageDrawable(activity.getResources().getDrawable(C2912R.drawable.applovin_ic_white_small));
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setPadding(i, i, i, i * 2);
            button = imageButton;
        } catch (Throwable unused) {
            Button button2 = new Button(activity);
            button2.setText("ⓘ");
            button2.setTextColor(-1);
            button2.setAllCaps(false);
            button2.setTextSize(2, 20.0f);
            button2.setPadding(0, 0, 0, 0);
            button = button2;
        }
        button.setLayoutParams(layoutParams);
        button.setBackground(m12210f());
        if (this.f24084j) {
            button.setOnTouchListener(new View.OnTouchListener() { // from class: az2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean m12197a;
                    m12197a = C2574f1.this.m12197a(frameLayout, view, motionEvent);
                    return m12197a;
                }
            });
        } else {
            button.setOnClickListener(new ViewOnClickListenerC7924pv(this, 21));
        }
        button.setElevation(AppLovinSdkUtils.dpToPx(activity, 5));
        return button;
    }

    /* renamed from: b */
    private String m12200b(Object obj) {
        String m11934T;
        if (obj instanceof AbstractC2770b) {
            m11934T = ((AbstractC2770b) obj).getMediationServeId();
        } else {
            m11934T = obj instanceof AbstractC2546c3 ? ((AbstractC2546c3) obj).m11934T() : null;
        }
        return StringUtils.isValidString(m11934T) ? m11934T : UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m12197a(FrameLayout frameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f24085k = SystemClock.elapsedRealtime();
            AppLovinSdkUtils.runOnUiThreadDelayed(new Zy2(this, 2), TimeUnit.SECONDS.toMillis(10L));
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return true;
        }
        if (view.getVisibility() == 0) {
            this.f24085k = 0L;
            m12228n();
            return true;
        }
        m12201b(view, frameLayout);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12193a(View view) {
        m12228n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.Serializable, java.lang.Object[]] */
    /* renamed from: a */
    public void m12221a(C2738r1 c2738r1, Context context, boolean z) {
        String m12219a = m12219a(c2738r1);
        C2868z2 c2868z2 = new C2868z2();
        if (z) {
            c2868z2.m15848b("Please describe the issue you had with this ad:\n\n\n\n");
        }
        c2868z2.m15848b(m12219a);
        String m12222b = m12222b(c2738r1);
        if (m12222b != null) {
            c2868z2.m15844a("\nBid Response:\n");
            c2868z2.m15844a(m12222b);
        }
        String str = c2738r1.m13934c() != null ? "AppLovin Ad Report" : "MAX Ad Report";
        Intent createChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TEXT", c2868z2.toString()).setPackage(null), "Share Ad Report");
        if (z) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")).putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TEXT", c2868z2.toString()).setPackage("com.google.android.gm");
                String str2 = this.f24075a.m14700p0().getExtraParameters().get("creative_debugger_email_recipients");
                if (StringUtils.isValidString(str2)) {
                    intent.putExtra("android.intent.extra.EMAIL", (Serializable) CollectionUtils.explode(str2).toArray());
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            } catch (ActivityNotFoundException unused) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, createChooser);
                return;
            }
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, createChooser);
    }

    /* renamed from: a */
    public String m12219a(C2738r1 c2738r1) {
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15848b("Ad Info:\n");
        AbstractC2546c3 m13936e = c2738r1.m13936e();
        AbstractC2770b m13934c = c2738r1.m13934c();
        if (m13936e != null) {
            c2868z2.m15841a(m13936e);
        } else if (m13934c != null) {
            c2868z2.m15845a(AndroidInitializeBoldSDK.MSG_NETWORK, "APPLOVIN").m15842a(m13934c).m15847b(m13934c);
        }
        c2868z2.m15843a(this.f24075a);
        c2868z2.m15845a("Epoch Timestamp (ms)", Long.valueOf(c2738r1.m13933b()));
        C2868z2 c2868z22 = new C2868z2();
        Map m14794H = this.f24075a.m14612B().m14794H();
        C2868z2 m15845a = c2868z22.m15845a("Platform", "fireos".equals(m14794H.get("platform")) ? "Fire OS" : C5126m4.f35738d).m15845a("OS Version", Build.VERSION.RELEASE);
        StringBuilder m35725k = AbstractC8432xM.m35725k(Build.BRAND, " ", Build.MODEL, " (", Build.DEVICE);
        m35725k.append(")");
        m15845a.m15845a("Device", m35725k.toString()).m15845a("App Package Name", this.f24076b.getPackageName()).m15845a("App Version", m14794H.get("app_version")).m15845a("App Version Code", m14794H.get("app_version_code")).m15845a("User ID", this.f24075a.m14718y0().m14133e() != null ? this.f24075a.m14718y0().m14133e() : "None");
        c2868z2.m15844a("\nApp Info:").m15844a(c2868z22.toString());
        C2868z2 c2868z23 = new C2868z2();
        c2868z23.m15845a("AppLovin SDK Version", AppLovinSdk.VERSION).m15845a("Plugin Version", this.f24075a.m14652a(C2548c5.f23578T3)).m15845a("AppLovin Random Token", this.f24075a.m14690j0()).m15845a("Ad Review Version", C2612j.m12675b()).m15839a(m12190a(c2738r1.m13931a())).m15845a("MD", this.f24075a.m14652a(C2548c5.f23799t));
        c2868z2.m15844a("\nDebug Info:\n").m15844a(AbstractC2870z4.m15867b(c2868z23.toString(), AbstractC2817t7.m15141a(this.f24075a), AbstractC2870z4.a.V2, this.f24075a));
        return c2868z2.toString();
    }

    /* renamed from: a */
    private Bundle m12190a(Object obj) {
        this.f24075a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24075a.m14635Q().m15050a("CreativeDebuggerService", "Retrieving Ad Review info for ad: " + obj);
        }
        String m15154a = AbstractC2817t7.m15154a(obj);
        Bundle m12678a = this.f24075a.m14691k().m12678a(m15154a);
        this.f24075a.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Serve id: ", m15154a, this.f24075a.m14635Q(), "CreativeDebuggerService");
        }
        this.f24075a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24075a.m14635Q().m15050a("CreativeDebuggerService", "Public data: " + m12678a);
        }
        if (m12678a == null) {
            return null;
        }
        for (String str : m12678a.keySet()) {
            Object obj2 = m12678a.get(str);
            m12678a.remove(str);
            BundleUtils.put(StringUtils.toHumanReadableString(str), obj2, m12678a);
        }
        return m12678a;
    }
}
