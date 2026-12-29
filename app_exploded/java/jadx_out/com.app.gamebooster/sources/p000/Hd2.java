package p000;

import android.graphics.Matrix;
import android.graphics.Shader;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Hd2 {

    /* renamed from: a */
    public Matrix f5917a;

    /* renamed from: b */
    public Shader f5918b;

    /* renamed from: a */
    public final void m3246a(float[] fArr) {
        Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.f5917a = null;
        } else {
            Matrix matrix2 = this.f5917a;
            if (matrix2 == null) {
                matrix2 = new Matrix();
                this.f5917a = matrix2;
            }
            FB1.m2129D0(matrix2, fArr);
            matrix = matrix2;
        }
        Shader shader = this.f5918b;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }
}
