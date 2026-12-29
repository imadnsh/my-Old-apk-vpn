package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* renamed from: qf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7972qf {

    /* renamed from: b */
    public static final PorterDuff.Mode f55704b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C7972qf f55705c;

    /* renamed from: a */
    public XH1 f55706a;

    /* renamed from: a */
    public static synchronized C7972qf m33567a() {
        C7972qf c7972qf;
        synchronized (C7972qf.class) {
            try {
                if (f55705c == null) {
                    m33569d();
                }
                c7972qf = f55705c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7972qf;
    }

    /* renamed from: c */
    public static synchronized PorterDuffColorFilter m33568c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m8179e;
        synchronized (C7972qf.class) {
            m8179e = XH1.m8179e(i, mode);
        }
        return m8179e;
    }

    /* renamed from: d */
    public static synchronized void m33569d() {
        synchronized (C7972qf.class) {
            if (f55705c == null) {
                C7972qf c7972qf = new C7972qf();
                f55705c = c7972qf;
                c7972qf.f55706a = XH1.m8178b();
                XH1 xh1 = f55705c.f55706a;
                Xx2 xx2 = new Xx2();
                xx2.f18148a = new int[]{2131230860, 2131230858, 2131230784};
                xx2.f18149b = new int[]{2131230808, 2131230843, 2131230815, 2131230810, 2131230811, 2131230814, 2131230813};
                xx2.f18150c = new int[]{2131230857, 2131230859, 2131230801, 2131230853, 2131230854, 2131230855, 2131230856};
                xx2.f18151d = new int[]{2131230833, 2131230799, 2131230832};
                xx2.f18152e = new int[]{2131230851, 2131230861};
                xx2.f18153f = new int[]{2131230787, 2131230793, 2131230788, 2131230794};
                synchronized (xh1) {
                    xh1.f17555e = xx2;
                }
            }
        }
    }

    /* renamed from: e */
    public static void m33570e(Drawable drawable, C7923pu c7923pu, int[] iArr) {
        PorterDuff.Mode mode = XH1.f17548f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = c7923pu.f55171b;
        if (!z && !c7923pu.f55170a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z ? (ColorStateList) c7923pu.f55172c : null;
        PorterDuff.Mode mode2 = c7923pu.f55170a ? (PorterDuff.Mode) c7923pu.f55173d : XH1.f17548f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = XH1.m8179e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    /* renamed from: b */
    public final synchronized Drawable m33571b(int i, Context context) {
        return this.f55706a.m8181c(i, context);
    }
}
