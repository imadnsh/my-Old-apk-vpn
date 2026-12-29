package p000;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* renamed from: fg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6579fg {

    /* renamed from: b */
    public static final Class[] f45108b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f45109c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f45110d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f45111e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f45112f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f45113g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C10456cU1 f45114h = new C10456cU1(0);

    /* renamed from: a */
    public final Object[] f45115a = new Object[2];

    /* renamed from: a */
    public C1242Se mo16479a(Context context, AttributeSet attributeSet) {
        return new C1242Se(context, attributeSet);
    }

    /* renamed from: b */
    public C1369Ue mo16480b(Context context, AttributeSet attributeSet) {
        return new C1369Ue(context, attributeSet, 2130968769);
    }

    /* renamed from: c */
    public C1502We mo16481c(Context context, AttributeSet attributeSet) {
        return new C1502We(context, attributeSet, 2130968802);
    }

    /* renamed from: d */
    public C8519yf mo16482d(Context context, AttributeSet attributeSet) {
        return new C8519yf(context, attributeSet);
    }

    /* renamed from: e */
    public C1634Yf mo16483e(Context context, AttributeSet attributeSet) {
        return new C1634Yf(context, attributeSet);
    }

    /* renamed from: f */
    public final View m29515f(Context context, String str, String str2) {
        String concat;
        C10456cU1 c10456cU1 = f45114h;
        Constructor constructor = (Constructor) c10456cU1.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f45108b);
            c10456cU1.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f45115a);
    }
}
