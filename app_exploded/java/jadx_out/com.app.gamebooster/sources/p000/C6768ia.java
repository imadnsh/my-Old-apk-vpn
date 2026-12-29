package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: ia */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6768ia implements InterfaceC11809km1 {

    /* renamed from: a */
    public final Path f47186a;

    /* renamed from: b */
    public RectF f47187b;

    /* renamed from: c */
    public float[] f47188c;

    /* renamed from: d */
    public Matrix f47189d;

    public C6768ia(Path path) {
        this.f47186a = path;
    }

    /* renamed from: d */
    public final C11403iE1 m30345d() {
        if (this.f47187b == null) {
            this.f47187b = new RectF();
        }
        RectF rectF = this.f47187b;
        AbstractC10379bz0.m10862n(rectF);
        this.f47186a.computeBounds(rectF, true);
        return new C11403iE1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: e */
    public final void m30346e(float f, float f2) {
        this.f47186a.lineTo(f, f2);
    }

    /* renamed from: f */
    public final boolean m30347f(InterfaceC11809km1 interfaceC11809km1, InterfaceC11809km1 interfaceC11809km12, int i) {
        Path.Op op = i == 0 ? Path.Op.DIFFERENCE : i == 1 ? Path.Op.INTERSECT : i == 4 ? Path.Op.REVERSE_DIFFERENCE : i == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(interfaceC11809km1 instanceof C6768ia)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C6768ia) interfaceC11809km1).f47186a;
        if (interfaceC11809km12 instanceof C6768ia) {
            return this.f47186a.op(path, ((C6768ia) interfaceC11809km12).f47186a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    /* renamed from: g */
    public final void m30348g() {
        this.f47186a.reset();
    }

    /* renamed from: h */
    public final void m30349h(long j) {
        Matrix matrix = this.f47189d;
        if (matrix == null) {
            this.f47189d = new Matrix();
        } else {
            AbstractC10379bz0.m10862n(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f47189d;
        AbstractC10379bz0.m10862n(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.f47189d;
        AbstractC10379bz0.m10862n(matrix3);
        this.f47186a.transform(matrix3);
    }
}
