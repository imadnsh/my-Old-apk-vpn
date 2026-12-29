package p000;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: ht2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11342ht2 extends AbstractC0677K8 implements InterfaceC8413x3 {

    /* renamed from: U */
    public static final AccelerateInterpolator f46654U = new AccelerateInterpolator();

    /* renamed from: V */
    public static final DecelerateInterpolator f46655V = new DecelerateInterpolator();

    /* renamed from: A */
    public InterfaceC0893NM f46656A;

    /* renamed from: B */
    public ActionBarContextView f46657B;

    /* renamed from: C */
    public final View f46658C;

    /* renamed from: D */
    public boolean f46659D;

    /* renamed from: E */
    public C11179gt2 f46660E;

    /* renamed from: F */
    public C11179gt2 f46661F;

    /* renamed from: G */
    public C10251bA2 f46662G;

    /* renamed from: H */
    public boolean f46663H;

    /* renamed from: I */
    public final ArrayList f46664I;

    /* renamed from: J */
    public int f46665J;

    /* renamed from: K */
    public boolean f46666K;

    /* renamed from: L */
    public boolean f46667L;

    /* renamed from: M */
    public boolean f46668M;

    /* renamed from: N */
    public boolean f46669N;

    /* renamed from: O */
    public Lo2 f46670O;

    /* renamed from: P */
    public boolean f46671P;

    /* renamed from: Q */
    public boolean f46672Q;

    /* renamed from: R */
    public final C11016ft2 f46673R;

    /* renamed from: S */
    public final C11016ft2 f46674S;

    /* renamed from: T */
    public final C14213zX1 f46675T;

    /* renamed from: w */
    public Context f46676w;

    /* renamed from: x */
    public Context f46677x;

    /* renamed from: y */
    public ActionBarOverlayLayout f46678y;

    /* renamed from: z */
    public ActionBarContainer f46679z;

    public C11342ht2(Activity activity, boolean z) {
        new ArrayList();
        this.f46664I = new ArrayList();
        this.f46665J = 0;
        this.f46666K = true;
        this.f46669N = true;
        this.f46673R = new C11016ft2(this, 0);
        this.f46674S = new C11016ft2(this, 1);
        this.f46675T = new C14213zX1(this);
        View decorView = activity.getWindow().getDecorView();
        m30139H0(decorView);
        if (z) {
            return;
        }
        this.f46658C = decorView.findViewById(R.id.content);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: E */
    public final int mo4052E() {
        return ((C13576vc2) this.f46656A).f59205b;
    }

    /* renamed from: G0 */
    public final void m30138G0(boolean z) {
        Ko2 m9387i;
        Ko2 ko2;
        if (z) {
            if (!this.f46668M) {
                this.f46668M = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f46678y;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m30141J0(false);
            }
        } else if (this.f46668M) {
            this.f46668M = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f46678y;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m30141J0(false);
        }
        if (!this.f46679z.isLaidOut()) {
            if (z) {
                ((C13576vc2) this.f46656A).f59204a.setVisibility(4);
                this.f46657B.setVisibility(0);
                return;
            } else {
                ((C13576vc2) this.f46656A).f59204a.setVisibility(0);
                this.f46657B.setVisibility(8);
                return;
            }
        }
        if (z) {
            C13576vc2 c13576vc2 = (C13576vc2) this.f46656A;
            m9387i = AbstractC13935xn2.m35842b(c13576vc2.f59204a);
            m9387i.m4191a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            m9387i.m4193c(100L);
            m9387i.m4194d(new C13413uc2(c13576vc2, 4));
            ko2 = this.f46657B.m9387i(0, 200L);
        } else {
            C13576vc2 c13576vc22 = (C13576vc2) this.f46656A;
            Ko2 m35842b = AbstractC13935xn2.m35842b(c13576vc22.f59204a);
            m35842b.m4191a(1.0f);
            m35842b.m4193c(200L);
            m35842b.m4194d(new C13413uc2(c13576vc22, 0));
            m9387i = this.f46657B.m9387i(8, 100L);
            ko2 = m35842b;
        }
        Lo2 lo2 = new Lo2();
        ArrayList arrayList = lo2.f8956a;
        arrayList.add(m9387i);
        View view = (View) m9387i.f8210a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) ko2.f8210a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(ko2);
        lo2.m4547b();
    }

    /* renamed from: H0 */
    public final void m30139H0(View view) {
        InterfaceC0893NM wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131362103);
        this.f46678y = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(2131361857);
        if (findViewById instanceof InterfaceC0893NM) {
            wrapper = (InterfaceC0893NM) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f46656A = wrapper;
        this.f46657B = (ActionBarContextView) view.findViewById(2131361866);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131361859);
        this.f46679z = actionBarContainer;
        InterfaceC0893NM interfaceC0893NM = this.f46656A;
        if (interfaceC0893NM == null || this.f46657B == null || actionBarContainer == null) {
            throw new IllegalStateException(C11342ht2.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((C13576vc2) interfaceC0893NM).f59204a.getContext();
        this.f46676w = context;
        if ((((C13576vc2) this.f46656A).f59205b & 4) != 0) {
            this.f46659D = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.f46656A.getClass();
        m30140I0(context.getResources().getBoolean(2131034112));
        TypedArray obtainStyledAttributes = this.f46676w.obtainStyledAttributes(null, AbstractC10535cw1.f42919a, 2130968583, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f46678y;
            if (!actionBarOverlayLayout2.f20456g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f46672Q = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f46679z;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33422k(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: I0 */
    public final void m30140I0(boolean z) {
        if (z) {
            this.f46679z.setTabContainer(null);
            ((C13576vc2) this.f46656A).getClass();
        } else {
            ((C13576vc2) this.f46656A).getClass();
            this.f46679z.setTabContainer(null);
        }
        this.f46656A.getClass();
        ((C13576vc2) this.f46656A).f59204a.setCollapsible(false);
        this.f46678y.setHasNonEmbeddedTabs(false);
    }

    /* renamed from: J0 */
    public final void m30141J0(boolean z) {
        boolean z2 = this.f46667L;
        boolean z3 = this.f46668M;
        C14213zX1 c14213zX1 = this.f46675T;
        View view = this.f46658C;
        if (!z3 && z2) {
            if (this.f46669N) {
                this.f46669N = false;
                Lo2 lo2 = this.f46670O;
                if (lo2 != null) {
                    lo2.m4546a();
                }
                int i = this.f46665J;
                C11016ft2 c11016ft2 = this.f46673R;
                if (i != 0 || (!this.f46671P && !z)) {
                    c11016ft2.mo4826c();
                    return;
                }
                this.f46679z.setAlpha(1.0f);
                this.f46679z.setTransitioning(true);
                Lo2 lo22 = new Lo2();
                float f = -this.f46679z.getHeight();
                if (z) {
                    this.f46679z.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                Ko2 m35842b = AbstractC13935xn2.m35842b(this.f46679z);
                m35842b.m4195e(f);
                View view2 = (View) m35842b.f8210a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c14213zX1 != null ? new C0634Je(1, c14213zX1, view2) : null);
                }
                boolean z4 = lo22.f8960e;
                ArrayList arrayList = lo22.f8956a;
                if (!z4) {
                    arrayList.add(m35842b);
                }
                if (this.f46666K && view != null) {
                    Ko2 m35842b2 = AbstractC13935xn2.m35842b(view);
                    m35842b2.m4195e(f);
                    if (!lo22.f8960e) {
                        arrayList.add(m35842b2);
                    }
                }
                boolean z5 = lo22.f8960e;
                if (!z5) {
                    lo22.f8958c = f46654U;
                }
                if (!z5) {
                    lo22.f8957b = 250L;
                }
                if (!z5) {
                    lo22.f8959d = c11016ft2;
                }
                this.f46670O = lo22;
                lo22.m4547b();
                return;
            }
            return;
        }
        if (this.f46669N) {
            return;
        }
        this.f46669N = true;
        Lo2 lo23 = this.f46670O;
        if (lo23 != null) {
            lo23.m4546a();
        }
        this.f46679z.setVisibility(0);
        int i2 = this.f46665J;
        C11016ft2 c11016ft22 = this.f46674S;
        if (i2 == 0 && (this.f46671P || z)) {
            this.f46679z.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f2 = -this.f46679z.getHeight();
            if (z) {
                this.f46679z.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.f46679z.setTranslationY(f2);
            Lo2 lo24 = new Lo2();
            Ko2 m35842b3 = AbstractC13935xn2.m35842b(this.f46679z);
            m35842b3.m4195e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            View view3 = (View) m35842b3.f8210a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c14213zX1 != null ? new C0634Je(1, c14213zX1, view3) : null);
            }
            boolean z6 = lo24.f8960e;
            ArrayList arrayList2 = lo24.f8956a;
            if (!z6) {
                arrayList2.add(m35842b3);
            }
            if (this.f46666K && view != null) {
                view.setTranslationY(f2);
                Ko2 m35842b4 = AbstractC13935xn2.m35842b(view);
                m35842b4.m4195e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (!lo24.f8960e) {
                    arrayList2.add(m35842b4);
                }
            }
            boolean z7 = lo24.f8960e;
            if (!z7) {
                lo24.f8958c = f46655V;
            }
            if (!z7) {
                lo24.f8957b = 250L;
            }
            if (!z7) {
                lo24.f8959d = c11016ft22;
            }
            this.f46670O = lo24;
            lo24.m4547b();
        } else {
            this.f46679z.setAlpha(1.0f);
            this.f46679z.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (this.f46666K && view != null) {
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            c11016ft22.mo4826c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f46678y;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12302nn2.m32815c(actionBarOverlayLayout);
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: O */
    public final Context mo4053O() {
        if (this.f46677x == null) {
            TypedValue typedValue = new TypedValue();
            this.f46676w.getTheme().resolveAttribute(2130968588, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f46677x = new ContextThemeWrapper(this.f46676w, i);
            } else {
                this.f46677x = this.f46676w;
            }
        }
        return this.f46677x;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: Y */
    public final void mo4059Y() {
        m30140I0(this.f46676w.getResources().getBoolean(2131034112));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: a0 */
    public final boolean mo4061a0(int i, KeyEvent keyEvent) {
        MenuC12588pZ0 menuC12588pZ0;
        C11179gt2 c11179gt2 = this.f46660E;
        if (c11179gt2 == null || (menuC12588pZ0 = c11179gt2.f45894e) == null) {
            return false;
        }
        menuC12588pZ0.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuC12588pZ0.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: l0 */
    public final void mo4065l0(boolean z) {
        if (this.f46659D) {
            return;
        }
        mo4066m0(z);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: m0 */
    public final void mo4066m0(boolean z) {
        int i = z ? 4 : 0;
        C13576vc2 c13576vc2 = (C13576vc2) this.f46656A;
        int i2 = c13576vc2.f59205b;
        this.f46659D = true;
        c13576vc2.m35173a((i & 4) | (i2 & (-5)));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: o0 */
    public final void mo4067o0(Drawable drawable) {
        C13576vc2 c13576vc2 = (C13576vc2) this.f46656A;
        c13576vc2.f59209f = drawable;
        Toolbar toolbar = c13576vc2.f59204a;
        if ((c13576vc2.f59205b & 4) == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = c13576vc2.f59218o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: r0 */
    public final void mo4068r0(boolean z) {
        Lo2 lo2;
        this.f46671P = z;
        if (z || (lo2 = this.f46670O) == null) {
            return;
        }
        lo2.m4546a();
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: t0 */
    public final void mo4069t0(CharSequence charSequence) {
        C13576vc2 c13576vc2 = (C13576vc2) this.f46656A;
        c13576vc2.f59210g = true;
        Toolbar toolbar = c13576vc2.f59204a;
        c13576vc2.f59211h = charSequence;
        if ((c13576vc2.f59205b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c13576vc2.f59210g) {
                AbstractC13935xn2.m35858r(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: v0 */
    public final void mo4072v0(CharSequence charSequence) {
        C13576vc2 c13576vc2 = (C13576vc2) this.f46656A;
        if (c13576vc2.f59210g) {
            return;
        }
        Toolbar toolbar = c13576vc2.f59204a;
        c13576vc2.f59211h = charSequence;
        if ((c13576vc2.f59205b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c13576vc2.f59210g) {
                AbstractC13935xn2.m35858r(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: w */
    public final boolean mo4073w() {
        C12434oc2 c12434oc2;
        InterfaceC0893NM interfaceC0893NM = this.f46656A;
        if (interfaceC0893NM == null || (c12434oc2 = ((C13576vc2) interfaceC0893NM).f59204a.f20516M) == null || c12434oc2.f54102b == null) {
            return false;
        }
        C12434oc2 c12434oc22 = ((C13576vc2) interfaceC0893NM).f59204a.f20516M;
        C13566vZ0 c13566vZ0 = c12434oc22 == null ? null : c12434oc22.f54102b;
        if (c13566vZ0 == null) {
            return true;
        }
        c13566vZ0.collapseActionView();
        return true;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: y0 */
    public final AbstractC0939O3 mo4074y0(C10251bA2 c10251bA2) {
        C11179gt2 c11179gt2 = this.f46660E;
        if (c11179gt2 != null) {
            c11179gt2.mo5114b();
        }
        this.f46678y.setHideOnContentScrollEnabled(false);
        this.f46657B.m9385e();
        C11179gt2 c11179gt22 = new C11179gt2(this, this.f46657B.getContext(), c10251bA2);
        MenuC12588pZ0 menuC12588pZ0 = c11179gt22.f45894e;
        menuC12588pZ0.m33312w();
        try {
            if (!((RQ1) c11179gt22.f45895f.f21691a).m6394r(c11179gt22, menuC12588pZ0)) {
                return null;
            }
            this.f46660E = c11179gt22;
            c11179gt22.mo5120k();
            this.f46657B.m9383c(c11179gt22);
            m30138G0(true);
            return c11179gt22;
        } finally {
            menuC12588pZ0.m33311v();
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: z */
    public final void mo4075z(boolean z) {
        if (z == this.f46663H) {
            return;
        }
        this.f46663H = z;
        ArrayList arrayList = this.f46664I;
        if (arrayList.size() > 0) {
            throw AbstractC13186t92.m34590h(0, arrayList);
        }
    }

    public C11342ht2(Dialog dialog) {
        new ArrayList();
        this.f46664I = new ArrayList();
        this.f46665J = 0;
        this.f46666K = true;
        this.f46669N = true;
        this.f46673R = new C11016ft2(this, 0);
        this.f46674S = new C11016ft2(this, 1);
        this.f46675T = new C14213zX1(this);
        m30139H0(dialog.getWindow().getDecorView());
    }
}
