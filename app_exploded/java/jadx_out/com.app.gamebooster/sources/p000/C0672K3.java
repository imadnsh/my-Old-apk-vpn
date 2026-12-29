package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* renamed from: K3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0672K3 implements IZ0 {

    /* renamed from: a */
    public final Context f7568a;

    /* renamed from: b */
    public Context f7569b;

    /* renamed from: c */
    public MenuC12588pZ0 f7570c;

    /* renamed from: d */
    public final LayoutInflater f7571d;

    /* renamed from: e */
    public HZ0 f7572e;

    /* renamed from: h */
    public LZ0 f7575h;

    /* renamed from: i */
    public int f7576i;

    /* renamed from: j */
    public C0467H3 f7577j;

    /* renamed from: k */
    public Drawable f7578k;

    /* renamed from: l */
    public boolean f7579l;

    /* renamed from: m */
    public boolean f7580m;

    /* renamed from: n */
    public boolean f7581n;

    /* renamed from: o */
    public int f7582o;

    /* renamed from: p */
    public int f7583p;

    /* renamed from: q */
    public int f7584q;

    /* renamed from: r */
    public boolean f7585r;

    /* renamed from: t */
    public C0331F3 f7587t;

    /* renamed from: u */
    public C0331F3 f7588u;

    /* renamed from: v */
    public RunnableC12605pf0 f7589v;

    /* renamed from: w */
    public C0396G3 f7590w;

    /* renamed from: y */
    public int f7592y;

    /* renamed from: f */
    public final int f7573f = 2131558403;

    /* renamed from: g */
    public final int f7574g = 2131558402;

    /* renamed from: s */
    public final SparseBooleanArray f7586s = new SparseBooleanArray();

    /* renamed from: x */
    public final T41 f7591x = new T41(this, 2);

    public C0672K3(Context context) {
        this.f7568a = context;
        this.f7571d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [KZ0] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: a */
    public final View m3955a(C13566vZ0 c13566vZ0, View view, ViewGroup viewGroup) {
        View actionView = c13566vZ0.getActionView();
        if (actionView == null || c13566vZ0.m35145e()) {
            ActionMenuItemView actionMenuItemView = view instanceof KZ0 ? (KZ0) view : (KZ0) this.f7571d.inflate(this.f7574g, viewGroup, false);
            actionMenuItemView.mo4152b(c13566vZ0);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f7575h);
            if (this.f7590w == null) {
                this.f7590w = new C0396G3(this);
            }
            actionMenuItemView2.setPopupCallback(this.f7590w);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(c13566vZ0.f59114C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0809M3)) {
            actionView.setLayoutParams(ActionMenuView.m9395k(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        boolean z;
        if (t12.hasVisibleItems()) {
            T12 t122 = t12;
            while (true) {
                MenuC12588pZ0 menuC12588pZ0 = t122.f14326z;
                if (menuC12588pZ0 == this.f7570c) {
                    break;
                }
                t122 = (T12) menuC12588pZ0;
            }
            C13566vZ0 c13566vZ0 = t122.f14325A;
            ViewGroup viewGroup = (ViewGroup) this.f7575h;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof KZ0) && ((KZ0) childAt).getItemData() == c13566vZ0) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                this.f7592y = t12.f14325A.f59115a;
                int size = t12.f54891f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = t12.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C0331F3 c0331f3 = new C0331F3(this, this.f7569b, t12, view);
                this.f7588u = c0331f3;
                c0331f3.f2038h = z;
                AZ0 az0 = c0331f3.f2040j;
                if (az0 != null) {
                    az0.mo215p(z);
                }
                C0331F3 c0331f32 = this.f7588u;
                if (!c0331f32.m1254b()) {
                    if (c0331f32.f2036f == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0331f32.m1256d(0, 0, false, false);
                }
                HZ0 hz0 = this.f7572e;
                if (hz0 != null) {
                    hz0.mo3229x(t12);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        m3956l();
        C0331F3 c0331f3 = this.f7588u;
        if (c0331f3 != null && c0331f3.m1254b()) {
            c0331f3.f2040j.dismiss();
        }
        HZ0 hz0 = this.f7572e;
        if (hz0 != null) {
            hz0.mo3228c(menuC12588pZ0, z);
        }
    }

    @Override // p000.IZ0
    /* renamed from: d */
    public final boolean mo210d(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof C0596J3) && (i = ((C0596J3) parcelable).f6818a) > 0 && (findItem = this.f7570c.findItem(i)) != null) {
            mo1909b((T12) findItem.getSubMenu());
        }
    }

    @Override // p000.IZ0
    /* renamed from: f */
    public final void mo1912f(HZ0 hz0) {
        throw null;
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        C0596J3 c0596j3 = new C0596J3();
        c0596j3.f6818a = this.f7592y;
        return c0596j3;
    }

    @Override // p000.IZ0
    public final int getId() {
        return this.f7576i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.f7575h;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            MenuC12588pZ0 menuC12588pZ0 = this.f7570c;
            if (menuC12588pZ0 != null) {
                menuC12588pZ0.m33303i();
                ArrayList m33304l = this.f7570c.m33304l();
                int size = m33304l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    C13566vZ0 c13566vZ0 = (C13566vZ0) m33304l.get(i2);
                    if ((c13566vZ0.f59138x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        C13566vZ0 itemData = childAt instanceof KZ0 ? ((KZ0) childAt).getItemData() : null;
                        View m3955a = m3955a(c13566vZ0, childAt, viewGroup);
                        if (c13566vZ0 != itemData) {
                            m3955a.setPressed(false);
                            m3955a.jumpDrawablesToCurrentState();
                        }
                        if (m3955a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) m3955a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(m3955a);
                            }
                            ((ViewGroup) this.f7575h).addView(m3955a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f7577j) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.f7575h).requestLayout();
        MenuC12588pZ0 menuC12588pZ02 = this.f7570c;
        if (menuC12588pZ02 != null) {
            menuC12588pZ02.m33303i();
            ArrayList arrayList2 = menuC12588pZ02.f54894i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0 = ((C13566vZ0) arrayList2.get(i3)).f59112A;
            }
        }
        MenuC12588pZ0 menuC12588pZ03 = this.f7570c;
        if (menuC12588pZ03 != null) {
            menuC12588pZ03.m33303i();
            arrayList = menuC12588pZ03.f54895j;
        }
        if (this.f7580m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((C13566vZ0) arrayList.get(0)).f59114C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f7577j == null) {
                this.f7577j = new C0467H3(this, this.f7568a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f7577j.getParent();
            if (viewGroup3 != this.f7575h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f7577j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f7575h;
                C0467H3 c0467h3 = this.f7577j;
                actionMenuView.getClass();
                C0809M3 m9394j = ActionMenuView.m9394j();
                m9394j.f9143a = true;
                actionMenuView.addView(c0467h3, m9394j);
            }
        } else {
            C0467H3 c0467h32 = this.f7577j;
            if (c0467h32 != null) {
                Object parent = c0467h32.getParent();
                Object obj = this.f7575h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f7577j);
                }
            }
        }
        ((ActionMenuView) this.f7575h).setOverflowReserved(this.f7580m);
    }

    @Override // p000.IZ0
    /* renamed from: i */
    public final boolean mo1915i() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        C0672K3 c0672k3 = this;
        MenuC12588pZ0 menuC12588pZ0 = c0672k3.f7570c;
        if (menuC12588pZ0 != null) {
            arrayList = menuC12588pZ0.m33304l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = c0672k3.f7584q;
        int i4 = c0672k3.f7583p;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0672k3.f7575h;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i5);
            int i8 = c13566vZ0.f59139y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (c0672k3.f7585r && c13566vZ0.f59114C) {
                i3 = 0;
            }
            i5++;
        }
        if (c0672k3.f7580m && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = c0672k3.f7586s;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            C13566vZ0 c13566vZ02 = (C13566vZ0) arrayList.get(i10);
            int i12 = c13566vZ02.f59139y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = c13566vZ02.f59116b;
            if (z3) {
                View m3955a = c0672k3.m3955a(c13566vZ02, null, viewGroup);
                m3955a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = m3955a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                c13566vZ02.m35146f(z);
            } else if ((i12 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i13);
                boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                if (z5) {
                    View m3955a2 = c0672k3.m3955a(c13566vZ02, null, viewGroup);
                    m3955a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = m3955a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z4) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        C13566vZ0 c13566vZ03 = (C13566vZ0) arrayList.get(i14);
                        if (c13566vZ03.f59116b == i13) {
                            if ((c13566vZ03.f59138x & 32) == 32) {
                                i9++;
                            }
                            c13566vZ03.m35146f(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                c13566vZ02.m35146f(z5);
            } else {
                c13566vZ02.m35146f(false);
                i10++;
                i2 = 2;
                c0672k3 = this;
                z = true;
            }
            i10++;
            i2 = 2;
            c0672k3 = this;
            z = true;
        }
        return z;
    }

    @Override // p000.IZ0
    /* renamed from: j */
    public final boolean mo211j(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: k */
    public final void mo212k(Context context, MenuC12588pZ0 menuC12588pZ0) {
        this.f7569b = context;
        LayoutInflater.from(context);
        this.f7570c = menuC12588pZ0;
        Resources resources = context.getResources();
        if (!this.f7581n) {
            this.f7580m = true;
        }
        int i = 2;
        this.f7582o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f7584q = i;
        int i4 = this.f7582o;
        if (this.f7580m) {
            if (this.f7577j == null) {
                C0467H3 c0467h3 = new C0467H3(this, this.f7568a);
                this.f7577j = c0467h3;
                if (this.f7579l) {
                    c0467h3.setImageDrawable(this.f7578k);
                    this.f7578k = null;
                    this.f7579l = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f7577j.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.f7577j.getMeasuredWidth();
        } else {
            this.f7577j = null;
        }
        this.f7583p = i4;
        float f = resources.getDisplayMetrics().density;
    }

    /* renamed from: l */
    public final boolean m3956l() {
        Object obj;
        RunnableC12605pf0 runnableC12605pf0 = this.f7589v;
        if (runnableC12605pf0 != null && (obj = this.f7575h) != null) {
            ((View) obj).removeCallbacks(runnableC12605pf0);
            this.f7589v = null;
            return true;
        }
        C0331F3 c0331f3 = this.f7587t;
        if (c0331f3 == null) {
            return false;
        }
        if (c0331f3.m1254b()) {
            c0331f3.f2040j.dismiss();
        }
        return true;
    }

    /* renamed from: m */
    public final boolean m3957m() {
        C0331F3 c0331f3 = this.f7587t;
        return c0331f3 != null && c0331f3.m1254b();
    }

    /* renamed from: n */
    public final boolean m3958n() {
        MenuC12588pZ0 menuC12588pZ0;
        if (!this.f7580m || m3957m() || (menuC12588pZ0 = this.f7570c) == null || this.f7575h == null || this.f7589v != null) {
            return false;
        }
        menuC12588pZ0.m33303i();
        if (menuC12588pZ0.f54895j.isEmpty()) {
            return false;
        }
        RunnableC12605pf0 runnableC12605pf0 = new RunnableC12605pf0(this, false, new C0331F3(this, this.f7569b, this.f7570c, this.f7577j), 2);
        this.f7589v = runnableC12605pf0;
        ((View) this.f7575h).post(runnableC12605pf0);
        return true;
    }
}
