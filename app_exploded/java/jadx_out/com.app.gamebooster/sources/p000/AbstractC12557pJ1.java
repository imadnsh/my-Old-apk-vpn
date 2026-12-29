package p000;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: pJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12557pJ1 {

    /* renamed from: a */
    public static final int[] f54715a = {R.attr.state_pressed};

    /* renamed from: b */
    public static final int[] f54716b = {R.attr.state_focused};

    /* renamed from: c */
    public static final int[] f54717c = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: d */
    public static final int[] f54718d = {R.attr.state_selected};

    /* renamed from: e */
    public static final int[] f54719e = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: f */
    public static final String f54720f = AbstractC12557pJ1.class.getSimpleName();

    /* renamed from: a */
    public static int m33212a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return AbstractC1459Vz.m7804e(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    /* renamed from: b */
    public static ColorStateList m33213b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f54719e, 0)) != 0) {
            AbstractC6925S.m30769z(f54720f, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }
}
