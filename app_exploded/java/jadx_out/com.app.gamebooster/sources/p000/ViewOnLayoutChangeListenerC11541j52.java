package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1808a;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: j52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnLayoutChangeListenerC11541j52 extends FrameLayout implements InterfaceC12685q52, FK1, View.OnLayoutChangeListener {

    /* renamed from: F */
    public static final /* synthetic */ InterfaceC12711qF0[] f49761F;

    /* renamed from: A */
    public final C11378i52 f49762A;

    /* renamed from: B */
    public final C11378i52 f49763B;

    /* renamed from: C */
    public final C11378i52 f49764C;

    /* renamed from: D */
    public final C11378i52 f49765D;

    /* renamed from: E */
    public final ChoreographerFrameCallbackC10501cl1 f49766E;

    /* renamed from: a */
    public final S92 f49767a;

    /* renamed from: b */
    public final C13069sV0 f49768b;

    /* renamed from: c */
    public final C13316ty2 f49769c;

    /* renamed from: d */
    public final C8290vF f49770d;

    /* renamed from: e */
    public final C0858Mp f49771e;

    /* renamed from: f */
    public final FrameLayout f49772f;

    /* renamed from: g */
    public C11704k52 f49773g;

    /* renamed from: h */
    public AbstractC1831x f49774h;

    /* renamed from: i */
    public final ArrayList f49775i;

    /* renamed from: j */
    public Integer f49776j;

    /* renamed from: k */
    public boolean f49777k;

    /* renamed from: l */
    public KK1 f49778l;

    /* renamed from: m */
    public final C12555pI1 f49779m;

    /* renamed from: n */
    public final PH1 f49780n;

    /* renamed from: o */
    public final C11378i52 f49781o;

    /* renamed from: p */
    public final C11378i52 f49782p;

    /* renamed from: q */
    public final C11378i52 f49783q;

    /* renamed from: r */
    public final C11378i52 f49784r;

    /* renamed from: s */
    public final C11378i52 f49785s;

    /* renamed from: t */
    public final C11378i52 f49786t;

    /* renamed from: u */
    public final C11378i52 f49787u;

    /* renamed from: v */
    public final C11378i52 f49788v;

    /* renamed from: w */
    public final C11378i52 f49789w;

    /* renamed from: x */
    public final C11378i52 f49790x;

    /* renamed from: y */
    public final C11378i52 f49791y;

    /* renamed from: z */
    public final C11378i52 f49792z;

    static {
        L31 l31 = new L31(ViewOnLayoutChangeListenerC11541j52.class, "tabBarBackgroundColor", "getTabBarBackgroundColor()Ljava/lang/Integer;", 0);
        JF1 jf1 = IF1.f6249a;
        f49761F = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemActiveIndicatorColor", "getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "isTabBarItemActiveIndicatorEnabled", "isTabBarItemActiveIndicatorEnabled()Z", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemIconColor", "getTabBarItemIconColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontFamily", "getTabBarItemTitleFontFamily()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemIconColorActive", "getTabBarItemIconColorActive()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontColor", "getTabBarItemTitleFontColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontColorActive", "getTabBarItemTitleFontColorActive()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontSize", "getTabBarItemTitleFontSize()Ljava/lang/Float;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontSizeActive", "getTabBarItemTitleFontSizeActive()Ljava/lang/Float;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontWeight", "getTabBarItemTitleFontWeight()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemTitleFontStyle", "getTabBarItemTitleFontStyle()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemRippleColor", "getTabBarItemRippleColor()Ljava/lang/Integer;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarItemLabelVisibilityMode", "getTabBarItemLabelVisibilityMode()Ljava/lang/String;", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "tabBarHidden", "getTabBarHidden()Z", 0, jf1), AbstractC9327Mm1.m4801h(ViewOnLayoutChangeListenerC11541j52.class, "nativeContainerBackgroundColor", "getNativeContainerBackgroundColor()Ljava/lang/Integer;", 0, jf1)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnLayoutChangeListenerC11541j52(S92 s92) {
        super(s92);
        this.f49767a = s92;
        this.f49768b = new C13069sV0(this);
        this.f49769c = new C13316ty2(this);
        C8290vF c8290vF = new C8290vF(s92, 2132017976);
        this.f49770d = c8290vF;
        C0858Mp c0858Mp = new C0858Mp(c8290vF);
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        C12555pI1 m29066h0 = AbstractC6490eM.m29066h0(c0858Mp.getContext(), null, AbstractC9615Rv1.f13483d, 2130968732, 2132018303, new int[0]);
        TypedArray typedArray = (TypedArray) m29066h0.f54707c;
        int i = 2;
        int i2 = 1;
        c0858Mp.setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            c0858Mp.setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        m29066h0.m33204p();
        int i3 = 13;
        AbstractC11330hp2.m30128a(c0858Mp, new X81(i3));
        c0858Mp.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        this.f49771e = c0858Mp;
        FrameLayout frameLayout = new FrameLayout(s92);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        C13996y80 c13996y80 = Jn2.f7425a;
        C13996y80 c13996y802 = Jn2.f7425a;
        int i4 = c13996y802.f60941b;
        int i5 = i4 + 2;
        c13996y802.f60941b = i5;
        int i6 = 10;
        if (i5 % 10 == 1) {
            c13996y802.f60941b = i4 + 4;
        }
        frameLayout.setId(i4);
        this.f49772f = frameLayout;
        ArrayList arrayList = new ArrayList();
        this.f49775i = arrayList;
        this.f49779m = new C12555pI1(c8290vF, c0858Mp, arrayList);
        this.f49780n = new PH1(z, c0858Mp, arrayList);
        this.f49781o = new C11378i52(this, 7, objArr15 == true ? 1 : 0);
        this.f49782p = new C11378i52(this, 8, objArr14 == true ? 1 : 0);
        this.f49783q = new C11378i52(this, 9);
        this.f49784r = new C11378i52(this, i6, objArr13 == true ? 1 : 0);
        this.f49785s = new C11378i52(this, 11, objArr12 == true ? 1 : 0);
        this.f49786t = new C11378i52(this, 12, objArr11 == true ? 1 : 0);
        this.f49787u = new C11378i52(this, i3, objArr10 == true ? 1 : 0);
        this.f49788v = new C11378i52(this, 14, objArr9 == true ? 1 : 0);
        this.f49789w = new C11378i52(this, 15, objArr8 == true ? 1 : 0);
        this.f49790x = new C11378i52(this, objArr7 == true ? 1 : 0, objArr6 == true ? 1 : 0);
        this.f49791y = new C11378i52(this, i2, objArr5 == true ? 1 : 0);
        this.f49792z = new C11378i52(this, i, objArr4 == true ? 1 : 0);
        this.f49762A = new C11378i52(this, 3, objArr3 == true ? 1 : 0);
        this.f49763B = new C11378i52(this, 4, objArr2 == true ? 1 : 0);
        this.f49764C = new C11378i52(this, 5);
        this.f49765D = new C11378i52(this, 6, objArr == true ? 1 : 0);
        addView(frameLayout);
        addView(c0858Mp);
        c0858Mp.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11052g52());
        c0858Mp.setOnItemSelectedListener(new WX0(this, 23));
        this.f49766E = new ChoreographerFrameCallbackC10501cl1(this, 3);
    }

    /* renamed from: a */
    public static void m31437a(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52, MenuItem menuItem) {
        String str;
        C12522p52 c12522p52;
        WM1 wm1;
        int i;
        AbstractC10379bz0.m10865q(menuItem, "item");
        AbstractC10379bz0.m10865q("Item selected " + menuItem, "message");
        C13174t52 c13174t52 = (C13174t52) AbstractC8207tz.m34798T0(menuItem.getItemId(), viewOnLayoutChangeListenerC11541j52.f49775i);
        boolean z = false;
        if (AbstractC10379bz0.m10859k(c13174t52, viewOnLayoutChangeListenerC11541j52.getCurrentFocusedTab())) {
            ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j522 = (ViewOnLayoutChangeListenerC11541j52) viewOnLayoutChangeListenerC11541j52.f49769c.f58126a;
            KeyEvent.Callback callback = viewOnLayoutChangeListenerC11541j522.f49772f;
            C13174t52 currentFocusedTab = viewOnLayoutChangeListenerC11541j522.getCurrentFocusedTab();
            ScrollView scrollView = null;
            if (currentFocusedTab.f57538a.getShouldUseRepeatedTabSelectionPopToRootSpecialEffect()) {
                AbstractC10379bz0.m10865q(callback, AdaptyUiEventListener.VIEW);
                KeyEvent.Callback callback2 = callback;
                while (callback2 != null) {
                    if (!(callback2 instanceof WM1)) {
                        if (!(callback2 instanceof ViewGroup)) {
                            break;
                        }
                        ViewGroup viewGroup = (ViewGroup) callback2;
                        if (viewGroup.getChildCount() == 0) {
                            break;
                        } else {
                            callback2 = viewGroup.getChildAt(0);
                        }
                    } else {
                        wm1 = (WM1) callback2;
                        break;
                    }
                }
                wm1 = null;
                if (wm1 != null) {
                    ArrayList arrayList = wm1.f5670a;
                    Iterator it = arrayList.iterator();
                    int i2 = 0;
                    while (true) {
                        i = -1;
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        } else if (((SM1) it.next()).getScreen().getActivityState() != EnumC14029yM1.f61083a) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        } else if (((SM1) listIterator.previous()).getScreen().getActivityState() != EnumC14029yM1.f61083a) {
                            i = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (i2 >= 0 && i > i2) {
                        int i3 = i2 + 1;
                        if (i3 <= i) {
                            while (true) {
                                DM1 screen = ((SM1) arrayList.get(i3)).getScreen();
                                AbstractC10379bz0.m10865q(screen, "screen");
                                if (wm1.getContext() instanceof ReactContext) {
                                    int m4349E = LV1.m4349E(wm1.getContext());
                                    Context context = wm1.getContext();
                                    AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                                    EventDispatcher m4412z = LV1.m4412z((ReactContext) context, screen.getId());
                                    if (m4412z != null) {
                                        m4412z.mo85g(new C12848r52(m4349E, screen.getId(), 16));
                                    }
                                }
                                if (i3 == i) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        z = true;
                    }
                }
            }
            if (currentFocusedTab.f57538a.getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect()) {
                AbstractC10379bz0.m10865q(callback, AdaptyUiEventListener.VIEW);
                while (true) {
                    if (callback != null) {
                        if (!(callback instanceof ScrollView)) {
                            if (!(callback instanceof ViewGroup)) {
                                break;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) callback;
                            if (viewGroup2.getChildCount() == 0) {
                                break;
                            } else {
                                callback = viewGroup2.getChildAt(0);
                            }
                        } else {
                            scrollView = (ScrollView) callback;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (scrollView != null && scrollView.getScrollY() > 0) {
                    scrollView.smoothScrollTo(scrollView.getScrollX(), 0);
                    z = true;
                }
            }
        }
        boolean z2 = z;
        if (c13174t52 == null || (c12522p52 = c13174t52.f57538a) == null || (str = c12522p52.getTabKey()) == null) {
            str = AdError.UNDEFINED_DOMAIN;
        }
        String str2 = str;
        C11704k52 eventEmitter$react_native_screens_release = viewOnLayoutChangeListenerC11541j52.getEventEmitter$react_native_screens_release();
        int itemId = menuItem.getItemId();
        eventEmitter$react_native_screens_release.getClass();
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C11867l52(str2, LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), eventEmitter$react_native_screens_release.f57987a, itemId, z2));
    }

    /* renamed from: b */
    public static final void m31438b(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52) {
        C0858Mp c0858Mp = viewOnLayoutChangeListenerC11541j52.f49771e;
        viewOnLayoutChangeListenerC11541j52.f49779m.m33208t(viewOnLayoutChangeListenerC11541j52);
        Integer selectedTabsScreenFragmentId = viewOnLayoutChangeListenerC11541j52.getSelectedTabsScreenFragmentId();
        if (selectedTabsScreenFragmentId == null) {
            throw new IllegalStateException("[RNScreens] A single selected tab must be present");
        }
        int intValue = selectedTabsScreenFragmentId.intValue();
        if (c0858Mp.getSelectedItemId() != intValue) {
            c0858Mp.setSelectedItemId(intValue);
        }
        viewOnLayoutChangeListenerC11541j52.post(new RunnableC10740eA1(viewOnLayoutChangeListenerC11541j52, 19));
    }

    /* renamed from: c */
    public static final void m31439c(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52, Object obj, Object obj2) {
        viewOnLayoutChangeListenerC11541j52.getClass();
        if (AbstractC10379bz0.m10859k(obj2, obj)) {
            return;
        }
        C13069sV0 c13069sV0 = viewOnLayoutChangeListenerC11541j52.f49768b;
        c13069sV0.f57033c = true;
        c13069sV0.m34260b();
    }

    /* renamed from: d */
    public static final void m31440d(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52) {
        C13174t52 currentFocusedTab = viewOnLayoutChangeListenerC11541j52.getCurrentFocusedTab();
        List m9787f = viewOnLayoutChangeListenerC11541j52.getRequireFragmentManager().f21046c.m9787f();
        AbstractC10379bz0.m10864p(m9787f, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : m9787f) {
            if (obj instanceof C13174t52) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException("[RNScreens] There can be only a single focused tab");
        }
        C13174t52 c13174t52 = (C13174t52) AbstractC8207tz.m34797S0(arrayList);
        if (currentFocusedTab == c13174t52) {
            return;
        }
        AbstractC1831x requireFragmentManager = viewOnLayoutChangeListenerC11541j52.getRequireFragmentManager();
        requireFragmentManager.getClass();
        C1808a c1808a = new C1808a(requireFragmentManager);
        c1808a.f60490p = true;
        if (c13174t52 != null) {
            c1808a.m9809k(c13174t52);
        }
        c1808a.mo9803c(viewOnLayoutChangeListenerC11541j52.f49772f.getId(), currentFocusedTab, null, 1);
        c1808a.m9807i();
    }

    private final C13174t52 getCurrentFocusedTab() {
        Object obj;
        Iterator it = this.f49775i.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C13174t52) obj).f57538a.f54588o) {
                break;
            }
        }
        if (obj != null) {
            return (C13174t52) obj;
        }
        throw new IllegalStateException("[RNScreens] No focused tab present");
    }

    private final AbstractC1831x getRequireFragmentManager() {
        AbstractC1831x abstractC1831x = this.f49774h;
        if (abstractC1831x != null) {
            return abstractC1831x;
        }
        throw new IllegalStateException("[RNScreens] Nullish fragment manager");
    }

    private final Integer getSelectedTabsScreenFragmentId() {
        ArrayList arrayList = this.f49775i;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((C13174t52) it.next()).f57538a.f54588o) {
                break;
            }
            i++;
        }
        return Integer.valueOf(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        if (!(windowInsets != null ? windowInsets.isConsumed() : true)) {
            C6732i1 c6732i1 = new C6732i1(this, 10);
            while (c6732i1.hasNext()) {
                ((View) c6732i1.next()).dispatchApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }

    /* renamed from: e */
    public final void m31441e() {
        ChoreographerFrameCallbackC10501cl1 choreographerFrameCallbackC10501cl1;
        if (this.f49777k || (choreographerFrameCallbackC10501cl1 = this.f49766E) == null) {
            return;
        }
        this.f49777k = true;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8776b(EnumC9945Xy1.f18156c, choreographerFrameCallbackC10501cl1);
    }

    /* renamed from: f */
    public final void m31442f(Integer num) {
        int intValue = getTabBarHidden() ? 0 : num != null ? num.intValue() : this.f49771e.getHeight();
        KK1 kk1 = this.f49778l;
        if (kk1 != null) {
            C1426VY c1426vy = new C1426VY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intValue);
            if (c1426vy.equals(kk1.f7864b)) {
                return;
            }
            kk1.f7864b = c1426vy;
            EnumC9616Rw0 enumC9616Rw0 = kk1.f7869g;
            enumC9616Rw0.getClass();
            if (enumC9616Rw0 == EnumC9616Rw0.f13531a || enumC9616Rw0 == EnumC9616Rw0.f13533c) {
                kk1.f7866d = true;
            }
        }
    }

    public final C11704k52 getEventEmitter$react_native_screens_release() {
        C11704k52 c11704k52 = this.f49773g;
        if (c11704k52 != null) {
            return c11704k52;
        }
        AbstractC10379bz0.m10851d0("eventEmitter");
        throw null;
    }

    public C1426VY getInterfaceInsets() {
        return new C1426VY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f49771e.getHeight());
    }

    public final Integer getNativeContainerBackgroundColor() {
        return (Integer) this.f49765D.getValue(this, f49761F[15]);
    }

    public final S92 getReactContext() {
        return this.f49767a;
    }

    public final Integer getTabBarBackgroundColor() {
        return (Integer) this.f49781o.getValue(this, f49761F[0]);
    }

    public final boolean getTabBarHidden() {
        return ((Boolean) this.f49764C.getValue(this, f49761F[14])).booleanValue();
    }

    public final Integer getTabBarItemActiveIndicatorColor() {
        return (Integer) this.f49782p.getValue(this, f49761F[1]);
    }

    public final Integer getTabBarItemIconColor() {
        return (Integer) this.f49784r.getValue(this, f49761F[3]);
    }

    public final Integer getTabBarItemIconColorActive() {
        return (Integer) this.f49786t.getValue(this, f49761F[5]);
    }

    public final String getTabBarItemLabelVisibilityMode() {
        return (String) this.f49763B.getValue(this, f49761F[13]);
    }

    public final Integer getTabBarItemRippleColor() {
        return (Integer) this.f49762A.getValue(this, f49761F[12]);
    }

    public final Integer getTabBarItemTitleFontColor() {
        return (Integer) this.f49787u.getValue(this, f49761F[6]);
    }

    public final Integer getTabBarItemTitleFontColorActive() {
        return (Integer) this.f49788v.getValue(this, f49761F[7]);
    }

    public final String getTabBarItemTitleFontFamily() {
        return (String) this.f49785s.getValue(this, f49761F[4]);
    }

    public final Float getTabBarItemTitleFontSize() {
        return (Float) this.f49789w.getValue(this, f49761F[8]);
    }

    public final Float getTabBarItemTitleFontSizeActive() {
        return (Float) this.f49790x.getValue(this, f49761F[9]);
    }

    public final String getTabBarItemTitleFontStyle() {
        return (String) this.f49792z.getValue(this, f49761F[11]);
    }

    public final String getTabBarItemTitleFontWeight() {
        return (String) this.f49791y.getValue(this, f49761F[10]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC10379bz0.m10865q("TabsHost [" + getId() + "] attached to window", "message");
        super.onAttachedToWindow();
        AbstractC1831x m2154a0 = FB1.m2154a0(this);
        if (m2154a0 == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations");
        }
        this.f49774h = m2154a0;
        C13069sV0 c13069sV0 = this.f49768b;
        c13069sV0.m34259a();
        c13069sV0.m34262d();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            int i = configuration.uiMode & 48;
            Integer num = this.f49776j;
            if (num != null && i == num.intValue()) {
                return;
            }
            C8290vF c8290vF = this.f49770d;
            if (i == 16) {
                c8290vF.setTheme(2132017990);
            } else if (i != 32) {
                c8290vF.setTheme(2132017976);
            } else {
                c8290vF.setTheme(2132017968);
            }
            this.f49779m.m33208t(this);
            this.f49776j = Integer.valueOf(i);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (!(view instanceof C0858Mp)) {
            throw new IllegalArgumentException(("[RNScreens] TabsHost's onLayoutChange expects BottomNavigationView, received " + view + " instead").toString());
        }
        int i9 = i4 - i2;
        if (i9 != i8 - i6) {
            m31442f(Integer.valueOf(i9));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        m31441e();
    }

    public final void setEventEmitter$react_native_screens_release(C11704k52 c11704k52) {
        AbstractC10379bz0.m10865q(c11704k52, "<set-?>");
        this.f49773g = c11704k52;
    }

    public final void setNativeContainerBackgroundColor(Integer num) {
        this.f49765D.setValue(this, f49761F[15], num);
    }

    public void setOnInterfaceInsetsChangeListener(KK1 kk1) {
        AbstractC10379bz0.m10865q(kk1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.f49778l == null) {
            this.f49771e.addOnLayoutChangeListener(this);
        }
        this.f49778l = kk1;
    }

    public final void setTabBarBackgroundColor(Integer num) {
        this.f49781o.setValue(this, f49761F[0], num);
    }

    public final void setTabBarHidden(boolean z) {
        this.f49764C.setValue(this, f49761F[14], Boolean.valueOf(z));
    }

    public final void setTabBarItemActiveIndicatorColor(Integer num) {
        this.f49782p.setValue(this, f49761F[1], num);
    }

    public final void setTabBarItemActiveIndicatorEnabled(boolean z) {
        this.f49783q.setValue(this, f49761F[2], Boolean.valueOf(z));
    }

    public final void setTabBarItemIconColor(Integer num) {
        this.f49784r.setValue(this, f49761F[3], num);
    }

    public final void setTabBarItemIconColorActive(Integer num) {
        this.f49786t.setValue(this, f49761F[5], num);
    }

    public final void setTabBarItemLabelVisibilityMode(String str) {
        this.f49763B.setValue(this, f49761F[13], str);
    }

    public final void setTabBarItemRippleColor(Integer num) {
        this.f49762A.setValue(this, f49761F[12], num);
    }

    public final void setTabBarItemTitleFontColor(Integer num) {
        this.f49787u.setValue(this, f49761F[6], num);
    }

    public final void setTabBarItemTitleFontColorActive(Integer num) {
        this.f49788v.setValue(this, f49761F[7], num);
    }

    public final void setTabBarItemTitleFontFamily(String str) {
        this.f49785s.setValue(this, f49761F[4], str);
    }

    public final void setTabBarItemTitleFontSize(Float f) {
        this.f49789w.setValue(this, f49761F[8], f);
    }

    public final void setTabBarItemTitleFontSizeActive(Float f) {
        this.f49790x.setValue(this, f49761F[9], f);
    }

    public final void setTabBarItemTitleFontStyle(String str) {
        this.f49792z.setValue(this, f49761F[11], str);
    }

    public final void setTabBarItemTitleFontWeight(String str) {
        this.f49791y.setValue(this, f49761F[10], str);
    }
}
