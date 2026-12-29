package com.swmansion.rnscreens.utils;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12794qn2;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.C0797Ls;
import p000.C0912Ne;
import p000.C0927Ns;
import p000.C0977Oe;
import p000.C1017PF;
import p000.C10442cN1;
import p000.InterfaceC13254te0;
import p000.MM1;
import p000.Qt2;
import p000.R71;

@DoNotStrip
@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", "fontSize", "", "isTitleEmpty", "", "computeDummyLayout", "(IZ)F", "MM1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenDummyLayoutHelper implements LifecycleEventListener {

    /* renamed from: j */
    public static final MM1 f41325j = new MM1();

    /* renamed from: k */
    public static WeakReference f41326k = new WeakReference(null);

    /* renamed from: a */
    public CoordinatorLayout f41327a;

    /* renamed from: b */
    public C0977Oe f41328b;

    /* renamed from: c */
    public View f41329c;

    /* renamed from: d */
    public Toolbar f41330d;

    /* renamed from: e */
    public float f41331e;

    /* renamed from: f */
    public int f41332f;

    /* renamed from: g */
    public C0797Ls f41333g;

    /* renamed from: h */
    public WeakReference f41334h;

    /* renamed from: i */
    public volatile boolean f41335i;

    @DoNotStrip
    private final float computeDummyLayout(int fontSize, boolean isTitleEmpty) {
        if (!this.f41335i && !m27100b(m27101c(new R71(18)))) {
            AbstractC6925S.m30751h("ScreenDummyLayoutHelper", "[RNScreens] Failed to late-init layout while computing header height. This is most likely a race-condition-bug in react-native-screens, please file an issue at https://github.com/software-mansion/react-native-screens/issues");
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        C0797Ls c0797Ls = this.f41333g;
        C0927Ns c0927Ns = new C0927Ns(fontSize, isTitleEmpty);
        c0797Ls.getClass();
        C0927Ns c0927Ns2 = (C0927Ns) c0797Ls.f8987b;
        if (c0927Ns2.f10496a != Integer.MIN_VALUE && c0927Ns2.equals(c0927Ns)) {
            return this.f41333g.f8986a;
        }
        Activity currentActivity = m27101c(null).getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(decorView);
        int i = m33688a == null ? 0 : m33688a.f12764a.mo2445g(647).f14253b;
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
        if (isTitleEmpty) {
            Toolbar toolbar = this.f41330d;
            if (toolbar == null) {
                AbstractC10379bz0.m10851d0("toolbar");
                throw null;
            }
            toolbar.setTitle("");
            Toolbar toolbar2 = this.f41330d;
            if (toolbar2 == null) {
                AbstractC10379bz0.m10851d0("toolbar");
                throw null;
            }
            toolbar2.setContentInsetStartWithNavigation(0);
        } else {
            Toolbar toolbar3 = this.f41330d;
            if (toolbar3 == null) {
                AbstractC10379bz0.m10851d0("toolbar");
                throw null;
            }
            toolbar3.setTitle("FontSize123!#$");
            Toolbar toolbar4 = this.f41330d;
            if (toolbar4 == null) {
                AbstractC10379bz0.m10851d0("toolbar");
                throw null;
            }
            toolbar4.setContentInsetStartWithNavigation(this.f41332f);
        }
        int i2 = C10442cN1.f22450C;
        Toolbar toolbar5 = this.f41330d;
        if (toolbar5 == null) {
            AbstractC10379bz0.m10851d0("toolbar");
            throw null;
        }
        TextView m34200x = AbstractC13032sC2.m34200x(toolbar5);
        if (m34200x != null) {
            m34200x.setTextSize(fontSize != -1 ? fontSize : this.f41331e);
        }
        CoordinatorLayout coordinatorLayout = this.f41327a;
        if (coordinatorLayout == null) {
            AbstractC10379bz0.m10851d0("coordinatorLayout");
            throw null;
        }
        coordinatorLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        CoordinatorLayout coordinatorLayout2 = this.f41327a;
        if (coordinatorLayout2 == null) {
            AbstractC10379bz0.m10851d0("coordinatorLayout");
            throw null;
        }
        coordinatorLayout2.layout(0, 0, width, height);
        if (this.f41328b == null) {
            AbstractC10379bz0.m10851d0("appBarLayout");
            throw null;
        }
        float m34702W = AbstractC13263th0.m34702W(r1.getHeight() + i);
        this.f41333g = new C0797Ls(new C0927Ns(fontSize, isTitleEmpty), m34702W);
        return m34702W;
    }

    @DoNotStrip
    public static final ScreenDummyLayoutHelper getInstance() {
        return f41325j.getInstance();
    }

    /* renamed from: a */
    public final void m27099a(Activity activity) {
        this.f41327a = new CoordinatorLayout(activity, null);
        C0977Oe c0977Oe = new C0977Oe(activity);
        c0977Oe.setLayoutParams(new C1017PF(-1, -2));
        this.f41328b = c0977Oe;
        Toolbar toolbar = new Toolbar(activity, null);
        toolbar.setTitle("FontSize123!#$");
        C0912Ne c0912Ne = new C0912Ne();
        c0912Ne.f10349a = 0;
        toolbar.setLayoutParams(c0912Ne);
        this.f41330d = toolbar;
        int i = C10442cN1.f22450C;
        TextView m34200x = AbstractC13032sC2.m34200x(toolbar);
        AbstractC10379bz0.m10862n(m34200x);
        this.f41331e = m34200x.getTextSize();
        Toolbar toolbar2 = this.f41330d;
        if (toolbar2 == null) {
            AbstractC10379bz0.m10851d0("toolbar");
            throw null;
        }
        this.f41332f = toolbar2.getContentInsetStartWithNavigation();
        C0977Oe c0977Oe2 = this.f41328b;
        if (c0977Oe2 == null) {
            AbstractC10379bz0.m10851d0("appBarLayout");
            throw null;
        }
        Toolbar toolbar3 = this.f41330d;
        if (toolbar3 == null) {
            AbstractC10379bz0.m10851d0("toolbar");
            throw null;
        }
        c0977Oe2.addView(toolbar3);
        View view = new View(activity);
        view.setLayoutParams(new C1017PF(-1, -1));
        this.f41329c = view;
        CoordinatorLayout coordinatorLayout = this.f41327a;
        if (coordinatorLayout == null) {
            AbstractC10379bz0.m10851d0("coordinatorLayout");
            throw null;
        }
        C0977Oe c0977Oe3 = this.f41328b;
        if (c0977Oe3 == null) {
            AbstractC10379bz0.m10851d0("appBarLayout");
            throw null;
        }
        coordinatorLayout.addView(c0977Oe3);
        View view2 = this.f41329c;
        if (view2 == null) {
            AbstractC10379bz0.m10851d0("dummyContentView");
            throw null;
        }
        coordinatorLayout.addView(view2);
        this.f41335i = true;
    }

    /* renamed from: b */
    public final boolean m27100b(ReactApplicationContext reactApplicationContext) {
        if (this.f41335i) {
            return true;
        }
        if (!reactApplicationContext.hasCurrentActivity()) {
            return false;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition.");
        }
        synchronized (this) {
            if (this.f41335i) {
                return true;
            }
            m27099a(currentActivity);
            return true;
        }
    }

    /* renamed from: c */
    public final ReactApplicationContext m27101c(InterfaceC13254te0 interfaceC13254te0) {
        Object obj = this.f41334h.get();
        if (interfaceC13254te0 == null) {
            interfaceC13254te0 = new R71(20);
        }
        if (obj != null) {
            return (ReactApplicationContext) obj;
        }
        throw new IllegalArgumentException(interfaceC13254te0.invoke().toString());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f41334h.get();
        if (reactApplicationContext != null) {
            reactApplicationContext.removeLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ReactApplicationContext m27101c = m27101c(new R71(19));
        if (m27100b(m27101c)) {
            m27101c.removeLifecycleEventListener(this);
        } else {
            AbstractC6925S.m30769z("ScreenDummyLayoutHelper", "[RNScreens] Failed to initialise dummy layout in onHostResume.");
        }
    }
}
