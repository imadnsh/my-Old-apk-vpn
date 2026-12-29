package p000;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class US1 extends VS1 {

    /* renamed from: b */
    public float f15456b;

    /* renamed from: c */
    public float f15457c;

    @Override // p000.VS1
    /* renamed from: a */
    public final void mo7003a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16263a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f15456b, this.f15457c);
        path.transform(matrix);
    }
}
