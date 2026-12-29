package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.BitSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FS1 {

    /* renamed from: a */
    public final KU0[] f4254a = new KU0[4];

    /* renamed from: b */
    public final Matrix[] f4255b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f4256c = new Matrix[4];

    /* renamed from: d */
    public final PointF f4257d = new PointF();

    /* renamed from: e */
    public final Path f4258e = new Path();

    /* renamed from: f */
    public final Path f4259f = new Path();

    /* renamed from: g */
    public final KU0 f4260g = new KU0();

    /* renamed from: h */
    public final float[] f4261h = new float[2];

    /* renamed from: i */
    public final float[] f4262i = new float[2];

    /* renamed from: j */
    public final Path f4263j = new Path();

    /* renamed from: k */
    public final Path f4264k = new Path();

    /* renamed from: l */
    public final boolean f4265l = true;

    public FS1() {
        for (int i = 0; i < 4; i++) {
            this.f4254a[i] = new KU0();
            this.f4255b[i] = new Matrix();
            this.f4256c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* renamed from: a */
    public final void m2285a(DS1 ds1, float[] fArr, float f, RectF rectF, C0941O5 c0941o5, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i;
        KU0[] ku0Arr;
        Matrix[] matrixArr2;
        boolean z;
        float f2;
        boolean z2;
        int i2;
        path.rewind();
        Path path2 = this.f4258e;
        path2.rewind();
        Path path3 = this.f4259f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.f4256c;
            fArr2 = this.f4261h;
            ku0Arr = this.f4254a;
            matrixArr2 = this.f4255b;
            z = 0;
            if (i3 >= 4) {
                break;
            }
            InterfaceC0149CG c1324Tw = fArr == null ? i3 != 1 ? i3 != 2 ? i3 != 3 ? ds1.f2683f : ds1.f2682e : ds1.f2685h : ds1.f2684g : new C1324Tw(fArr[i3]);
            Uv2 uv2 = i3 != 1 ? i3 != 2 ? i3 != 3 ? ds1.f2679b : ds1.f2678a : ds1.f2681d : ds1.f2680c;
            KU0 ku0 = ku0Arr[i3];
            uv2.getClass();
            uv2.mo7299F(ku0, f, c1324Tw.mo1136a(rectF));
            int i4 = i3 + 1;
            float f3 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.f4257d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f3);
            KU0 ku02 = ku0Arr[i2];
            fArr2[0] = ku02.f7977b;
            fArr2[1] = ku02.f7978c;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i2].preRotate(f3);
            i3 = i4;
        }
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            KU0 ku03 = ku0Arr[i5];
            ku03.getClass();
            fArr2[z] = 0.0f;
            fArr2[1] = ku03.f7976a;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[z], fArr2[1]);
            } else {
                path.lineTo(fArr2[z], fArr2[1]);
            }
            ku0Arr[i5].m4135b(matrixArr2[i5], path);
            if (c0941o5 != null) {
                KU0 ku04 = ku0Arr[i5];
                Matrix matrix = matrixArr2[i5];
                RW0 rw0 = (RW0) c0941o5.f10640b;
                f2 = 0.0f;
                BitSet bitSet = rw0.f13175e;
                ku04.getClass();
                bitSet.set(i5, z);
                WS1[] ws1Arr = rw0.f13173c;
                ku04.m4134a(ku04.f7980e);
                ws1Arr[i5] = new QS1(new ArrayList((ArrayList) ku04.f7982g), new Matrix(matrix));
            } else {
                f2 = 0.0f;
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            KU0 ku05 = ku0Arr[i5];
            fArr2[0] = ku05.f7977b;
            fArr2[1] = ku05.f7978c;
            matrixArr2[i5].mapPoints(fArr2);
            KU0 ku06 = ku0Arr[i7];
            ku06.getClass();
            float[] fArr3 = this.f4262i;
            fArr3[0] = f2;
            fArr3[1] = ku06.f7976a;
            matrixArr2[i7].mapPoints(fArr3);
            Matrix[] matrixArr3 = matrixArr;
            KU0[] ku0Arr2 = ku0Arr;
            float max = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, f2);
            KU0 ku07 = ku0Arr2[i5];
            fArr2[0] = ku07.f7977b;
            fArr2[1] = ku07.f7978c;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr2[0]);
            } else {
                Math.abs(rectF.centerY() - fArr2[1]);
            }
            KU0 ku08 = this.f4260g;
            ku08.m4137d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 270.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? ds1.f2687j : ds1.f2686i : ds1.f2689l : ds1.f2688k).getClass();
            ku08.m4136c(max, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Path path4 = this.f4263j;
            path4.reset();
            ku08.m4135b(matrixArr3[i5], path4);
            if (this.f4265l && (m2286b(path4, i5) || m2286b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = 0.0f;
                fArr2[1] = ku08.f7976a;
                matrixArr3[i5].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                ku08.m4135b(matrixArr3[i5], path2);
            } else {
                ku08.m4135b(matrixArr3[i5], path);
            }
            if (c0941o5 != null) {
                Matrix matrix2 = matrixArr3[i5];
                RW0 rw02 = (RW0) c0941o5.f10640b;
                z2 = false;
                rw02.f13175e.set(i5 + 4, false);
                WS1[] ws1Arr2 = rw02.f13174d;
                ku08.m4134a(ku08.f7980e);
                ws1Arr2[i5] = new QS1(new ArrayList((ArrayList) ku08.f7982g), new Matrix(matrix2));
            } else {
                z2 = false;
            }
            matrixArr = matrixArr3;
            i5 = i6;
            z = z2;
            ku0Arr = ku0Arr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    /* renamed from: b */
    public final boolean m2286b(Path path, int i) {
        Path path2 = this.f4264k;
        path2.reset();
        this.f4254a[i].m4135b(this.f4255b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
