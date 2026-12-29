package p000;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: mp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12145mp2 extends C11982lp2 {
    @Override // p000.AbstractC11819kp2
    /* renamed from: a */
    public final float mo32060a(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // p000.AbstractC11819kp2
    /* renamed from: b */
    public final void mo32061b(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p000.C11982lp2, p000.AbstractC11819kp2
    /* renamed from: c */
    public final void mo32062c(int i, View view) {
        view.setTransitionVisibility(i);
    }

    @Override // p000.C11982lp2
    /* renamed from: d */
    public final void mo32321d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p000.C11982lp2
    /* renamed from: e */
    public final void mo32322e(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p000.C11982lp2
    /* renamed from: f */
    public final void mo32323f(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }
}
