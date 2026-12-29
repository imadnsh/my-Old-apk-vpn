package p000;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* renamed from: bt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1980bt implements InterfaceC1916at {

    /* renamed from: a */
    public final Matrix f22076a = new Matrix();

    /* renamed from: b */
    public final int[] f22077b = new int[2];

    @Override // p000.InterfaceC1916at
    /* renamed from: u */
    public void mo10475u(View view, float[] fArr) {
        Matrix matrix = this.f22076a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f22077b;
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i, iArr[1] - i2);
        FB1.m2130E0(matrix, fArr);
    }
}
