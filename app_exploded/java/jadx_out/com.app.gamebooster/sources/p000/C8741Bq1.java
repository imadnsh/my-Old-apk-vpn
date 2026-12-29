package p000;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.lang.ref.WeakReference;

/* renamed from: Bq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8741Bq1 extends Animation implements InterfaceC10760eJ0 {

    /* renamed from: a */
    public final WeakReference f1315a;

    /* renamed from: b */
    public float f1316b;

    /* renamed from: c */
    public float f1317c;

    /* renamed from: d */
    public float f1318d;

    /* renamed from: e */
    public float f1319e;

    /* renamed from: f */
    public int f1320f;

    /* renamed from: g */
    public int f1321g;

    /* renamed from: h */
    public int f1322h;

    /* renamed from: i */
    public int f1323i;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C8741Bq1(View view, int i, int i2, int i3, int i4) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f1315a = new WeakReference(view);
        m880a(i, i2, i3, i4);
    }

    /* renamed from: a */
    public final void m880a(int i, int i2, int i3, int i4) {
        View view = (View) this.f1315a.get();
        if (view != null) {
            this.f1316b = view.getX() - view.getTranslationX();
            this.f1317c = view.getY() - view.getTranslationY();
            this.f1320f = view.getWidth();
            int height = view.getHeight();
            this.f1321g = height;
            this.f1318d = i - this.f1316b;
            this.f1319e = i2 - this.f1317c;
            this.f1322h = i3 - this.f1320f;
            this.f1323i = i4 - height;
        }
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        AbstractC10379bz0.m10865q(transformation, "t");
        View view = (View) this.f1315a.get();
        if (view != null) {
            float f2 = (this.f1318d * f) + this.f1316b;
            float f3 = (this.f1319e * f) + this.f1317c;
            view.layout(Math.round(f2), Math.round(f3), Math.round(f2 + (this.f1322h * f) + this.f1320f), Math.round(f3 + (this.f1323i * f) + this.f1321g));
        }
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }
}
