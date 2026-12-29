package p000;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ou */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnKeyListenerC0995Ou extends AZ0 implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A */
    public boolean f11210A;

    /* renamed from: b */
    public final Context f11211b;

    /* renamed from: c */
    public final int f11212c;

    /* renamed from: d */
    public final int f11213d;

    /* renamed from: e */
    public final int f11214e;

    /* renamed from: f */
    public final boolean f11215f;

    /* renamed from: g */
    public final Handler f11216g;

    /* renamed from: o */
    public View f11224o;

    /* renamed from: p */
    public View f11225p;

    /* renamed from: q */
    public int f11226q;

    /* renamed from: r */
    public boolean f11227r;

    /* renamed from: s */
    public boolean f11228s;

    /* renamed from: t */
    public int f11229t;

    /* renamed from: u */
    public int f11230u;

    /* renamed from: w */
    public boolean f11232w;

    /* renamed from: x */
    public HZ0 f11233x;

    /* renamed from: y */
    public ViewTreeObserver f11234y;

    /* renamed from: z */
    public PopupWindow.OnDismissListener f11235z;

    /* renamed from: h */
    public final ArrayList f11217h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f11218i = new ArrayList();

    /* renamed from: j */
    public final ViewTreeObserverOnGlobalLayoutListenerC0306Ef f11219j = new ViewTreeObserverOnGlobalLayoutListenerC0306Ef(this, 2);

    /* renamed from: k */
    public final ViewOnAttachStateChangeListenerC0273E9 f11220k = new ViewOnAttachStateChangeListenerC0273E9(this, 1);

    /* renamed from: l */
    public final C13893xZ1 f11221l = new C13893xZ1(this, 8);

    /* renamed from: m */
    public int f11222m = 0;

    /* renamed from: n */
    public int f11223n = 0;

    /* renamed from: v */
    public boolean f11231v = false;

    public ViewOnKeyListenerC0995Ou(Context context, View view, int i, int i2, boolean z) {
        this.f11211b = context;
        this.f11224o = view;
        this.f11213d = i;
        this.f11214e = i2;
        this.f11215f = z;
        this.f11226q = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f11212c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f11216g = new Handler();
    }

    @Override // p000.UT1
    /* renamed from: a */
    public final boolean mo1908a() {
        ArrayList arrayList = this.f11218i;
        return arrayList.size() > 0 && ((C0929Nu) arrayList.get(0)).f10526a.f56145z.isShowing();
    }

    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        Iterator it = this.f11218i.iterator();
        while (it.hasNext()) {
            C0929Nu c0929Nu = (C0929Nu) it.next();
            if (t12 == c0929Nu.f10527b) {
                c0929Nu.f10526a.f56122c.requestFocus();
                return true;
            }
        }
        if (!t12.hasVisibleItems()) {
            return false;
        }
        mo213l(t12);
        HZ0 hz0 = this.f11233x;
        if (hz0 != null) {
            hz0.mo3229x(t12);
        }
        return true;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        ArrayList arrayList = this.f11218i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC12588pZ0 == ((C0929Nu) arrayList.get(i)).f10527b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((C0929Nu) arrayList.get(i2)).f10527b.m33300c(false);
        }
        C0929Nu c0929Nu = (C0929Nu) arrayList.remove(i);
        MenuC12588pZ0 menuC12588pZ02 = c0929Nu.f10527b;
        GZ0 gz0 = c0929Nu.f10526a;
        menuC12588pZ02.m33307r(this);
        if (this.f11210A) {
            DZ0.m1527b(gz0.f56145z, null);
            gz0.f56145z.setAnimationStyle(0);
        }
        gz0.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f11226q = ((C0929Nu) arrayList.get(size2 - 1)).f10528c;
        } else {
            this.f11226q = this.f11224o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((C0929Nu) arrayList.get(0)).f10527b.m33300c(false);
                return;
            }
            return;
        }
        dismiss();
        HZ0 hz0 = this.f11233x;
        if (hz0 != null) {
            hz0.mo3228c(menuC12588pZ0, true);
        }
        ViewTreeObserver viewTreeObserver = this.f11234y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f11234y.removeGlobalOnLayoutListener(this.f11219j);
            }
            this.f11234y = null;
        }
        this.f11225p.removeOnAttachStateChangeListener(this.f11220k);
        this.f11235z.onDismiss();
    }

    @Override // p000.UT1
    public final void dismiss() {
        ArrayList arrayList = this.f11218i;
        int size = arrayList.size();
        if (size > 0) {
            C0929Nu[] c0929NuArr = (C0929Nu[]) arrayList.toArray(new C0929Nu[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0929Nu c0929Nu = c0929NuArr[i];
                if (c0929Nu.f10526a.f56145z.isShowing()) {
                    c0929Nu.f10526a.dismiss();
                }
            }
        }
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
    }

    @Override // p000.IZ0
    /* renamed from: f */
    public final void mo1912f(HZ0 hz0) {
        this.f11233x = hz0;
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        return null;
    }

    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        Iterator it = this.f11218i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C0929Nu) it.next()).f10526a.f56122c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C12096mZ0) adapter).notifyDataSetChanged();
        }
    }

    @Override // p000.IZ0
    /* renamed from: i */
    public final boolean mo1915i() {
        return false;
    }

    @Override // p000.AZ0
    /* renamed from: l */
    public final void mo213l(MenuC12588pZ0 menuC12588pZ0) {
        menuC12588pZ0.m33299b(this, this.f11211b);
        if (mo1908a()) {
            m5429v(menuC12588pZ0);
        } else {
            this.f11217h.add(menuC12588pZ0);
        }
    }

    @Override // p000.UT1
    /* renamed from: m */
    public final C0297EX mo1916m() {
        ArrayList arrayList = this.f11218i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C0929Nu) AbstractC8323vk.m35196g(1, arrayList)).f10526a.f56122c;
    }

    @Override // p000.AZ0
    /* renamed from: o */
    public final void mo214o(View view) {
        if (this.f11224o != view) {
            this.f11224o = view;
            this.f11223n = Gravity.getAbsoluteGravity(this.f11222m, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0929Nu c0929Nu;
        ArrayList arrayList = this.f11218i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0929Nu = null;
                break;
            }
            c0929Nu = (C0929Nu) arrayList.get(i);
            if (!c0929Nu.f10526a.f56145z.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (c0929Nu != null) {
            c0929Nu.f10527b.m33300c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.AZ0
    /* renamed from: p */
    public final void mo215p(boolean z) {
        this.f11231v = z;
    }

    @Override // p000.AZ0
    /* renamed from: q */
    public final void mo216q(int i) {
        if (this.f11222m != i) {
            this.f11222m = i;
            this.f11223n = Gravity.getAbsoluteGravity(i, this.f11224o.getLayoutDirection());
        }
    }

    @Override // p000.AZ0
    /* renamed from: r */
    public final void mo217r(int i) {
        this.f11227r = true;
        this.f11229t = i;
    }

    @Override // p000.AZ0
    /* renamed from: s */
    public final void mo218s(PopupWindow.OnDismissListener onDismissListener) {
        this.f11235z = onDismissListener;
    }

    @Override // p000.UT1
    public final void show() {
        if (mo1908a()) {
            return;
        }
        ArrayList arrayList = this.f11217h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m5429v((MenuC12588pZ0) it.next());
        }
        arrayList.clear();
        View view = this.f11224o;
        this.f11225p = view;
        if (view != null) {
            boolean z = this.f11234y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f11234y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f11219j);
            }
            this.f11225p.addOnAttachStateChangeListener(this.f11220k);
        }
    }

    @Override // p000.AZ0
    /* renamed from: t */
    public final void mo219t(boolean z) {
        this.f11232w = z;
    }

    @Override // p000.AZ0
    /* renamed from: u */
    public final void mo220u(int i) {
        this.f11228s = true;
        this.f11230u = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x015e, code lost:
    
        if (((r9.getWidth() + r10[0]) + r5) > r11.right) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0160, code lost:
    
        r13 = 0;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        r9 = 1;
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0169, code lost:
    
        if ((r10[0] - r5) < 0) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0199  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5429v(p000.MenuC12588pZ0 r18) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnKeyListenerC0995Ou.m5429v(pZ0):void");
    }
}
