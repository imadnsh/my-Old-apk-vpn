package p000;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: mi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12122mi0 extends AbstractC0790Lm {

    /* renamed from: A */
    public C13929xl2 f52630A;

    /* renamed from: q */
    public final String f52631q;

    /* renamed from: r */
    public final boolean f52632r;

    /* renamed from: s */
    public final ST0 f52633s;

    /* renamed from: t */
    public final ST0 f52634t;

    /* renamed from: u */
    public final RectF f52635u;

    /* renamed from: v */
    public final int f52636v;

    /* renamed from: w */
    public final int f52637w;

    /* renamed from: x */
    public final C11307hi0 f52638x;

    /* renamed from: y */
    public final C11307hi0 f52639y;

    /* renamed from: z */
    public final C11307hi0 f52640z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C12122mi0(p000.IU0 r12, p000.AbstractC8526ym r13, p000.C11959li0 r14) {
        /*
            r11 = this;
            int r0 = r14.f51748h
            int r0 = p000.AbstractC0804Lz.m4582A(r0)
            r1 = 1
            if (r0 == 0) goto L12
            if (r0 == r1) goto Lf
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
        Ld:
            r3 = r0
            goto L15
        Lf:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto Ld
        L12:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
            goto Ld
        L15:
            int r0 = r14.f51749i
            int r0 = p000.AbstractC0804Lz.m4582A(r0)
            r10 = 0
            if (r0 == 0) goto L2c
            if (r0 == r1) goto L29
            r1 = 2
            if (r0 == r1) goto L25
            r4 = r10
            goto L2f
        L25:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
        L27:
            r4 = r0
            goto L2f
        L29:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L27
        L2c:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
            goto L27
        L2f:
            float r5 = r14.f51750j
            Nb r6 = r14.f51744d
            Ob r7 = r14.f51747g
            java.util.ArrayList r8 = r14.f51751k
            Ob r9 = r14.f51752l
            r0 = r11
            r1 = r12
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            ST0 r1 = new ST0
            r1.<init>(r10)
            r11.f52633s = r1
            ST0 r1 = new ST0
            r1.<init>(r10)
            r11.f52634t = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r11.f52635u = r1
            java.lang.String r1 = r14.f51741a
            r11.f52631q = r1
            int r1 = r14.f51742b
            r11.f52636v = r1
            boolean r1 = r14.f51753m
            r11.f52632r = r1
            uU0 r1 = r12.f6399a
            float r1 = r1.m34908b()
            r3 = 1107296256(0x42000000, float:32.0)
            float r1 = r1 / r3
            int r1 = (int) r1
            r11.f52637w = r1
            Nb r1 = r14.f51743c
            xm r1 = r1.mo5012l0()
            r3 = r1
            hi0 r3 = (p000.C11307hi0) r3
            r11.f52638x = r3
            r1.m35837a(r11)
            r13.m36208f(r1)
            Nb r1 = r14.f51745e
            xm r1 = r1.mo5012l0()
            r3 = r1
            hi0 r3 = (p000.C11307hi0) r3
            r11.f52639y = r3
            r1.m35837a(r11)
            r13.m36208f(r1)
            Nb r1 = r14.f51746f
            xm r1 = r1.mo5012l0()
            r3 = r1
            hi0 r3 = (p000.C11307hi0) r3
            r11.f52640z = r3
            r1.m35837a(r11)
            r13.m36208f(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12122mi0.<init>(IU0, ym, li0):void");
    }

    /* renamed from: f */
    public final int[] m32513f(int[] iArr) {
        C13929xl2 c13929xl2 = this.f52630A;
        if (c13929xl2 != null) {
            Integer[] numArr = (Integer[]) c13929xl2.mo1903e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // p000.AbstractC0790Lm, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        if (obj == NU0.f10161J) {
            C13929xl2 c13929xl2 = this.f52630A;
            AbstractC8526ym abstractC8526ym = this.f8931f;
            if (c13929xl2 != null) {
                abstractC8526ym.m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f52630A = c13929xl22;
            c13929xl22.m35837a(this);
            abstractC8526ym.m36208f(this.f52630A);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f52631q;
    }

    @Override // p000.AbstractC0790Lm, p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        Shader shader;
        Shader radialGradient;
        if (this.f52632r) {
            return;
        }
        mo664e(this.f52635u, matrix, false);
        int i2 = this.f52636v;
        C11307hi0 c11307hi0 = this.f52638x;
        C11307hi0 c11307hi02 = this.f52640z;
        C11307hi0 c11307hi03 = this.f52639y;
        if (i2 == 1) {
            long m32514i = m32514i();
            ST0 st0 = this.f52633s;
            shader = (LinearGradient) st0.m6720b(m32514i);
            if (shader == null) {
                PointF pointF = (PointF) c11307hi03.mo1903e();
                PointF pointF2 = (PointF) c11307hi02.mo1903e();
                C11144gi0 c11144gi0 = (C11144gi0) c11307hi0.mo1903e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m32513f(c11144gi0.f45774b), c11144gi0.f45773a, Shader.TileMode.CLAMP);
                st0.m6723e(m32514i, radialGradient);
                shader = radialGradient;
            }
            this.f8934i.setShader(shader);
            super.mo2476h(canvas, matrix, i, c0500hx);
        }
        long m32514i2 = m32514i();
        ST0 st02 = this.f52634t;
        shader = (RadialGradient) st02.m6720b(m32514i2);
        if (shader == null) {
            PointF pointF3 = (PointF) c11307hi03.mo1903e();
            PointF pointF4 = (PointF) c11307hi02.mo1903e();
            C11144gi0 c11144gi02 = (C11144gi0) c11307hi0.mo1903e();
            int[] m32513f = m32513f(c11144gi02.f45774b);
            float[] fArr = c11144gi02.f45773a;
            radialGradient = new RadialGradient(pointF3.x, pointF3.y, (float) Math.hypot(pointF4.x - r10, pointF4.y - r11), m32513f, fArr, Shader.TileMode.CLAMP);
            st02.m6723e(m32514i2, radialGradient);
            shader = radialGradient;
        }
        this.f8934i.setShader(shader);
        super.mo2476h(canvas, matrix, i, c0500hx);
    }

    /* renamed from: i */
    public final int m32514i() {
        float f = this.f52639y.f60588d;
        float f2 = this.f52637w;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.f52640z.f60588d * f2);
        int round3 = Math.round(this.f52638x.f60588d * f2);
        int i = round != 0 ? IronSourceError.ERROR_NON_EXISTENT_INSTANCE * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }
}
