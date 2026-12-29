package p000;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: WW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1493WW {

    /* renamed from: a */
    public static final int[] f16993a = {R.attr.state_checked};

    /* renamed from: b */
    public static final int[] f16994b = new int[0];

    /* renamed from: c */
    public static final Rect f16995c = new Rect();

    /* renamed from: a */
    public static void m7952a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f16993a);
        } else {
            drawable.setState(f16994b);
        }
        drawable.setState(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static Rect m7953b(Drawable drawable) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            Insets m7007a = AbstractC1297TW.m7007a(drawable);
            i = m7007a.left;
            i2 = m7007a.top;
            i3 = m7007a.right;
            i4 = m7007a.bottom;
            return new Rect(i, i2, i3, i4);
        }
        boolean z = drawable instanceof Hv2;
        Object obj = drawable;
        if (z) {
            ((Iv2) ((Hv2) drawable)).getClass();
            obj = null;
        }
        if (i5 >= 29) {
            boolean z2 = AbstractC1234SW.f13944a;
        } else if (AbstractC1234SW.f13944a) {
            try {
                Object invoke = AbstractC1234SW.f13945b.invoke(obj, null);
                if (invoke != null) {
                    return new Rect(AbstractC1234SW.f13946c.getInt(invoke), AbstractC1234SW.f13947d.getInt(invoke), AbstractC1234SW.f13948e.getInt(invoke), AbstractC1234SW.f13949f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f16995c;
    }

    /* renamed from: c */
    public static PorterDuff.Mode m7954c(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
