package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: lp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C11982lp2 extends AbstractC11819kp2 {

    /* renamed from: e */
    public static boolean f51859e = true;

    /* renamed from: f */
    public static boolean f51860f = true;

    /* renamed from: g */
    public static boolean f51861g = true;

    /* renamed from: h */
    public static boolean f51862h = true;

    @Override // p000.AbstractC11819kp2
    /* renamed from: c */
    public void mo32062c(int i, View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo32062c(i, view);
        } else if (f51862h) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f51862h = false;
            }
        }
    }

    /* renamed from: d */
    public void mo32321d(View view, int i, int i2, int i3, int i4) {
        if (f51861g) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f51861g = false;
            }
        }
    }

    /* renamed from: e */
    public void mo32322e(View view, Matrix matrix) {
        if (f51859e) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f51859e = false;
            }
        }
    }

    /* renamed from: f */
    public void mo32323f(ViewGroup viewGroup, Matrix matrix) {
        if (f51860f) {
            try {
                viewGroup.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f51860f = false;
            }
        }
    }
}
