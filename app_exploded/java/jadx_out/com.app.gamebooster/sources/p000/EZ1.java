package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EZ1 extends AZ0 implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: b */
    public final Context f3471b;

    /* renamed from: c */
    public final MenuC12588pZ0 f3472c;

    /* renamed from: d */
    public final C12096mZ0 f3473d;

    /* renamed from: e */
    public final boolean f3474e;

    /* renamed from: f */
    public final int f3475f;

    /* renamed from: g */
    public final int f3476g;

    /* renamed from: h */
    public final int f3477h;

    /* renamed from: i */
    public final GZ0 f3478i;

    /* renamed from: l */
    public PopupWindow.OnDismissListener f3481l;

    /* renamed from: m */
    public View f3482m;

    /* renamed from: n */
    public View f3483n;

    /* renamed from: o */
    public HZ0 f3484o;

    /* renamed from: p */
    public ViewTreeObserver f3485p;

    /* renamed from: q */
    public boolean f3486q;

    /* renamed from: r */
    public boolean f3487r;

    /* renamed from: s */
    public int f3488s;

    /* renamed from: u */
    public boolean f3490u;

    /* renamed from: j */
    public final ViewTreeObserverOnGlobalLayoutListenerC0306Ef f3479j = new ViewTreeObserverOnGlobalLayoutListenerC0306Ef(this, 3);

    /* renamed from: k */
    public final ViewOnAttachStateChangeListenerC0273E9 f3480k = new ViewOnAttachStateChangeListenerC0273E9(this, 7);

    /* renamed from: t */
    public int f3489t = 0;

    public EZ1(int i, int i2, MenuC12588pZ0 menuC12588pZ0, Context context, View view, boolean z) {
        this.f3471b = context;
        this.f3472c = menuC12588pZ0;
        this.f3474e = z;
        this.f3473d = new C12096mZ0(menuC12588pZ0, LayoutInflater.from(context), z, 2131558419);
        this.f3476g = i;
        this.f3477h = i2;
        Resources resources = context.getResources();
        this.f3475f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f3482m = view;
        this.f3478i = new GZ0(context, null, i, i2);
        menuC12588pZ0.m33299b(this, context);
    }

    @Override // p000.UT1
    /* renamed from: a */
    public final boolean mo1908a() {
        return !this.f3486q && this.f3478i.f56145z.isShowing();
    }

    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        boolean z;
        if (t12.hasVisibleItems()) {
            CZ0 cz0 = new CZ0(this.f3476g, this.f3477h, t12, this.f3471b, this.f3483n, this.f3474e);
            HZ0 hz0 = this.f3484o;
            cz0.f2039i = hz0;
            AZ0 az0 = cz0.f2040j;
            if (az0 != null) {
                az0.mo1912f(hz0);
            }
            int size = t12.f54891f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = t12.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            cz0.f2038h = z;
            AZ0 az02 = cz0.f2040j;
            if (az02 != null) {
                az02.mo215p(z);
            }
            cz0.f2041k = this.f3481l;
            this.f3481l = null;
            this.f3472c.m33300c(false);
            GZ0 gz0 = this.f3478i;
            int i2 = gz0.f56125f;
            int m33816k = gz0.m33816k();
            if ((Gravity.getAbsoluteGravity(this.f3489t, this.f3482m.getLayoutDirection()) & 7) == 5) {
                i2 += this.f3482m.getWidth();
            }
            if (!cz0.m1254b()) {
                if (cz0.f2036f != null) {
                    cz0.m1256d(i2, m33816k, true, true);
                }
            }
            HZ0 hz02 = this.f3484o;
            if (hz02 != null) {
                hz02.mo3229x(t12);
            }
            return true;
        }
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        if (menuC12588pZ0 != this.f3472c) {
            return;
        }
        dismiss();
        HZ0 hz0 = this.f3484o;
        if (hz0 != null) {
            hz0.mo3228c(menuC12588pZ0, z);
        }
    }

    @Override // p000.UT1
    public final void dismiss() {
        if (mo1908a()) {
            this.f3478i.dismiss();
        }
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
    }

    @Override // p000.IZ0
    /* renamed from: f */
    public final void mo1912f(HZ0 hz0) {
        this.f3484o = hz0;
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        return null;
    }

    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        this.f3487r = false;
        C12096mZ0 c12096mZ0 = this.f3473d;
        if (c12096mZ0 != null) {
            c12096mZ0.notifyDataSetChanged();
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
    }

    @Override // p000.UT1
    /* renamed from: m */
    public final C0297EX mo1916m() {
        return this.f3478i.f56122c;
    }

    @Override // p000.AZ0
    /* renamed from: o */
    public final void mo214o(View view) {
        this.f3482m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f3486q = true;
        this.f3472c.m33300c(true);
        ViewTreeObserver viewTreeObserver = this.f3485p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f3485p = this.f3483n.getViewTreeObserver();
            }
            this.f3485p.removeGlobalOnLayoutListener(this.f3479j);
            this.f3485p = null;
        }
        this.f3483n.removeOnAttachStateChangeListener(this.f3480k);
        PopupWindow.OnDismissListener onDismissListener = this.f3481l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.f3473d.f52566c = z;
    }

    @Override // p000.AZ0
    /* renamed from: q */
    public final void mo216q(int i) {
        this.f3489t = i;
    }

    @Override // p000.AZ0
    /* renamed from: r */
    public final void mo217r(int i) {
        this.f3478i.f56125f = i;
    }

    @Override // p000.AZ0
    /* renamed from: s */
    public final void mo218s(PopupWindow.OnDismissListener onDismissListener) {
        this.f3481l = onDismissListener;
    }

    @Override // p000.UT1
    public final void show() {
        View view;
        if (mo1908a()) {
            return;
        }
        if (this.f3486q || (view = this.f3482m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f3483n = view;
        GZ0 gz0 = this.f3478i;
        gz0.f56145z.setOnDismissListener(this);
        gz0.f56135p = this;
        gz0.f56144y = true;
        gz0.f56145z.setFocusable(true);
        View view2 = this.f3483n;
        boolean z = this.f3485p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f3485p = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f3479j);
        }
        view2.addOnAttachStateChangeListener(this.f3480k);
        gz0.f56134o = view2;
        gz0.f56131l = this.f3489t;
        boolean z2 = this.f3487r;
        Context context = this.f3471b;
        C12096mZ0 c12096mZ0 = this.f3473d;
        if (!z2) {
            this.f3488s = AZ0.m209n(c12096mZ0, context, this.f3475f);
            this.f3487r = true;
        }
        gz0.m33818q(this.f3488s);
        gz0.f56145z.setInputMethodMode(2);
        Rect rect = this.f289a;
        gz0.f56143x = rect != null ? new Rect(rect) : null;
        gz0.show();
        C0297EX c0297ex = gz0.f56122c;
        c0297ex.setOnKeyListener(this);
        if (this.f3490u) {
            MenuC12588pZ0 menuC12588pZ0 = this.f3472c;
            if (menuC12588pZ0.f54898m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131558418, (ViewGroup) c0297ex, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(menuC12588pZ0.f54898m);
                }
                frameLayout.setEnabled(false);
                c0297ex.addHeaderView(frameLayout, null, false);
            }
        }
        gz0.mo2758l(c12096mZ0);
        gz0.show();
    }

    @Override // p000.AZ0
    /* renamed from: t */
    public final void mo219t(boolean z) {
        this.f3490u = z;
    }

    @Override // p000.AZ0
    /* renamed from: u */
    public final void mo220u(int i) {
        this.f3478i.m33815h(i);
    }
}
