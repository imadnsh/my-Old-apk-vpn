package p000;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: tm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8194tm {

    /* renamed from: a */
    public int f57987a;

    /* renamed from: b */
    public final Object f57988b;

    /* renamed from: c */
    public final Object f57989c;

    public AbstractC8194tm(ReactContext reactContext, int i) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        this.f57988b = reactContext;
        this.f57987a = i;
        EventDispatcher m4412z = LV1.m4412z(reactContext, i);
        if (m4412z == null) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "[RNScreens] Nullish event dispatcher for view with tag: ").toString());
        }
        this.f57989c = m4412z;
    }

    /* renamed from: a */
    public static AbstractC8194tm m34746a(AbstractC1900l abstractC1900l, int i) {
        if (i == 0) {
            return new C8991Gg1(abstractC1900l, 0);
        }
        if (i == 1) {
            return new C8991Gg1(abstractC1900l, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: b */
    public abstract int mo2764b(View view);

    /* renamed from: c */
    public abstract int mo2765c(View view);

    /* renamed from: d */
    public abstract int mo2766d(View view);

    /* renamed from: e */
    public abstract int mo2767e(View view);

    /* renamed from: f */
    public abstract int mo2768f();

    /* renamed from: g */
    public abstract int mo2769g();

    /* renamed from: h */
    public abstract int mo2770h();

    /* renamed from: i */
    public abstract int mo2771i();

    /* renamed from: j */
    public abstract int mo2772j();

    /* renamed from: k */
    public abstract int mo2773k();

    /* renamed from: l */
    public abstract int mo2774l();

    /* renamed from: m */
    public abstract int mo2775m(View view);

    /* renamed from: n */
    public abstract int mo2776n(View view);

    /* renamed from: o */
    public abstract void mo2777o(int i);

    public AbstractC8194tm(AbstractC1900l abstractC1900l) {
        this.f57987a = Integer.MIN_VALUE;
        this.f57989c = new Rect();
        this.f57988b = abstractC1900l;
    }

    public AbstractC8194tm(InterfaceC0907NZ interfaceC0907NZ) {
        this.f57987a = 0;
        this.f57989c = new C7802oO();
        this.f57988b = interfaceC0907NZ;
    }
}
