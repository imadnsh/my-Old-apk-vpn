package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* renamed from: d8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6413d8 implements InterfaceC8202tu {

    /* renamed from: a */
    public Canvas f43164a = AbstractC6476e8.f43842a;

    /* renamed from: b */
    public Rect f43165b;

    /* renamed from: c */
    public Rect f43166c;

    @Override // p000.InterfaceC8202tu
    /* renamed from: a */
    public final void mo28748a(float f, float f2) {
        this.f43164a.scale(f, f2);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: b */
    public final void mo28749b(InterfaceC11809km1 interfaceC11809km1) {
        Canvas canvas = this.f43164a;
        if (!(interfaceC11809km1 instanceof C6768ia)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C6768ia) interfaceC11809km1).f47186a, Region.Op.INTERSECT);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: c */
    public final void mo28750c(InterfaceC9928Xq0 interfaceC9928Xq0, long j, long j2, long j3, InterfaceC10991fl1 interfaceC10991fl1) {
        if (this.f43165b == null) {
            this.f43165b = new Rect();
            this.f43166c = new Rect();
        }
        Canvas canvas = this.f43164a;
        Bitmap m34102j = AbstractC13019s81.m34102j(interfaceC9928Xq0);
        Rect rect = this.f43165b;
        AbstractC10379bz0.m10862n(rect);
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.f43166c;
        AbstractC10379bz0.m10862n(rect2);
        int i3 = (int) 0;
        rect2.left = i3;
        int i4 = (int) 0;
        rect2.top = i4;
        rect2.right = i3 + ((int) (j3 >> 32));
        rect2.bottom = i4 + ((int) (4294967295L & j3));
        canvas.drawBitmap(m34102j, rect, rect2, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: d */
    public final void mo28751d(float f, float f2, float f3, float f4, float f5, float f6, boolean z, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.drawArc(f, f2, f3, f4, f5, f6, z, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: e */
    public final void mo28752e(float f, float f2, float f3, float f4, int i) {
        this.f43164a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: f */
    public final void mo28753f(float f, float f2) {
        this.f43164a.translate(f, f2);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: g */
    public final void mo28754g(InterfaceC9928Xq0 interfaceC9928Xq0, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.drawBitmap(AbstractC13019s81.m34102j(interfaceC9928Xq0), Float.intBitsToFloat((int) 0), Float.intBitsToFloat((int) 0), (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: h */
    public final void mo28755h() {
        this.f43164a.restore();
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: i */
    public final void mo28756i(long j, InterfaceC10991fl1 interfaceC10991fl1, float f) {
        this.f43164a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: j */
    public final void mo28757j() {
        AbstractC6490eM.m29035B(this.f43164a, true);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: k */
    public final void mo28758k(long j, long j2, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: l */
    public final void mo28759l(float f, float f2, float f3, float f4, float f5, float f6, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: m */
    public final void mo28760m(InterfaceC11809km1 interfaceC11809km1, InterfaceC10991fl1 interfaceC10991fl1) {
        Canvas canvas = this.f43164a;
        if (!(interfaceC11809km1 instanceof C6768ia)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C6768ia) interfaceC11809km1).f47186a, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: n */
    public final void mo28761n() {
        this.f43164a.save();
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: o */
    public final void mo28762o() {
        AbstractC6490eM.m29035B(this.f43164a, false);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: p */
    public final void mo28763p(float[] fArr) {
        if (AbstractC11621je0.m31641B(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        FB1.m2129D0(matrix, fArr);
        this.f43164a.concat(matrix);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: q */
    public final void mo28764q(C11403iE1 c11403iE1, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.saveLayer(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d, (Paint) ((C1760aa) interfaceC10991fl1).f20129b, 31);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: r */
    public final void mo28765r() {
        this.f43164a.rotate(45.0f);
    }

    @Override // p000.InterfaceC8202tu
    /* renamed from: t */
    public final void mo28766t(float f, float f2, float f3, float f4, InterfaceC10991fl1 interfaceC10991fl1) {
        this.f43164a.drawRect(f, f2, f3, f4, (Paint) ((C1760aa) interfaceC10991fl1).f20129b);
    }
}
