package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* renamed from: gp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11167gp2 {

    /* renamed from: a */
    public static final C11982lp2 f45858a;

    /* renamed from: b */
    public static final C7435iv f45859b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f45858a = new C12145mp2();
        } else {
            f45858a = new C11982lp2();
        }
        f45859b = new C7435iv("translationAlpha", 6, Float.class);
        new C7435iv("clipBounds", 7, Rect.class);
    }

    /* renamed from: a */
    public static void m29844a(View view, int i, int i2, int i3, int i4) {
        f45858a.mo32321d(view, i, i2, i3, i4);
    }

    /* renamed from: b */
    public static void m29845b(int i, View view) {
        f45858a.mo32062c(i, view);
    }
}
