package p000;

import android.view.View;
import android.view.animation.Animation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: dK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10599dK0 extends AbstractC6537f1 {
    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    @Override // p000.AbstractC6537f1
    /* renamed from: b */
    public final Animation mo28803b(View view, int i, int i2, int i3, int i4) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        boolean z = true;
        boolean z2 = (((int) view.getX()) == i && ((int) view.getY()) == i2) ? false : true;
        if (view.getWidth() == i3 && view.getHeight() == i4) {
            z = false;
        }
        if (z2 || z) {
            return new C8741Bq1(view, i, i2, i3, i4);
        }
        return null;
    }

    @Override // p000.AbstractC6537f1
    /* renamed from: d */
    public final boolean mo28804d() {
        return this.f44572d > 0;
    }
}
