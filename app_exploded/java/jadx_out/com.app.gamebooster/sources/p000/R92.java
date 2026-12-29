package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class R92 {

    /* renamed from: a */
    public static final ThreadLocal f12923a = new ThreadLocal();

    /* renamed from: b */
    public static final int[] f12924b = {-16842910};

    /* renamed from: c */
    public static final int[] f12925c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f12926d = {R.attr.state_pressed};

    /* renamed from: e */
    public static final int[] f12927e = {R.attr.state_checked};

    /* renamed from: f */
    public static final int[] f12928f = new int[0];

    /* renamed from: g */
    public static final int[] f12929g = new int[1];

    /* renamed from: a */
    public static void m6255a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC10535cw1.f42928j);
        try {
            if (!obtainStyledAttributes.hasValue(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)) {
                AbstractC6925S.m30751h("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m6256b(int i, Context context) {
        ColorStateList m6258d = m6258d(i, context);
        if (m6258d != null && m6258d.isStateful()) {
            return m6258d.getColorForState(f12924b, m6258d.getDefaultColor());
        }
        ThreadLocal threadLocal = f12923a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        return AbstractC1459Vz.m7804e(m6257c(i, context), Math.round(Color.alpha(r4) * f));
    }

    /* renamed from: c */
    public static int m6257c(int i, Context context) {
        int[] iArr = f12929g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public static ColorStateList m6258d(int i, Context context) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f12929g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = AbstractC6490eM.m29040I(resourceId, context)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
