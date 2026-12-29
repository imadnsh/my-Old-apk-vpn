package p000;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class CZ0 {

    /* renamed from: a */
    public final Context f2031a;

    /* renamed from: b */
    public final MenuC12588pZ0 f2032b;

    /* renamed from: c */
    public final boolean f2033c;

    /* renamed from: d */
    public final int f2034d;

    /* renamed from: e */
    public final int f2035e;

    /* renamed from: f */
    public View f2036f;

    /* renamed from: h */
    public boolean f2038h;

    /* renamed from: i */
    public HZ0 f2039i;

    /* renamed from: j */
    public AZ0 f2040j;

    /* renamed from: k */
    public PopupWindow.OnDismissListener f2041k;

    /* renamed from: g */
    public int f2037g = 8388611;

    /* renamed from: l */
    public final BZ0 f2042l = new BZ0(this);

    public CZ0(int i, int i2, MenuC12588pZ0 menuC12588pZ0, Context context, View view, boolean z) {
        this.f2031a = context;
        this.f2032b = menuC12588pZ0;
        this.f2036f = view;
        this.f2033c = z;
        this.f2034d = i;
        this.f2035e = i2;
    }

    /* renamed from: a */
    public final AZ0 m1253a() {
        AZ0 ez1;
        if (this.f2040j == null) {
            Context context = this.f2031a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(2131165206)) {
                ez1 = new ViewOnKeyListenerC0995Ou(this.f2031a, this.f2036f, this.f2034d, this.f2035e, this.f2033c);
            } else {
                View view = this.f2036f;
                ez1 = new EZ1(this.f2034d, this.f2035e, this.f2032b, this.f2031a, view, this.f2033c);
            }
            ez1.mo213l(this.f2032b);
            ez1.mo218s(this.f2042l);
            ez1.mo214o(this.f2036f);
            ez1.mo1912f(this.f2039i);
            ez1.mo215p(this.f2038h);
            ez1.mo216q(this.f2037g);
            this.f2040j = ez1;
        }
        return this.f2040j;
    }

    /* renamed from: b */
    public final boolean m1254b() {
        AZ0 az0 = this.f2040j;
        return az0 != null && az0.mo1908a();
    }

    /* renamed from: c */
    public void mo1255c() {
        this.f2040j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2041k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: d */
    public final void m1256d(int i, int i2, boolean z, boolean z2) {
        AZ0 m1253a = m1253a();
        m1253a.mo219t(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f2037g, this.f2036f.getLayoutDirection()) & 7) == 5) {
                i -= this.f2036f.getWidth();
            }
            m1253a.mo217r(i);
            m1253a.mo220u(i2);
            int i3 = (int) ((this.f2031a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            m1253a.f289a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        m1253a.show();
    }
}
