package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class G12 extends AbstractC0790Lm {

    /* renamed from: q */
    public final AbstractC8526ym f4733q;

    /* renamed from: r */
    public final String f4734r;

    /* renamed from: s */
    public final boolean f4735s;

    /* renamed from: t */
    public final C0326Ez f4736t;

    /* renamed from: u */
    public C13929xl2 f4737u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public G12(p000.IU0 r13, p000.AbstractC8526ym r14, p000.ZS1 r15) {
        /*
            r12 = this;
            int r0 = r15.f19278g
            int r0 = p000.AbstractC0804Lz.m4582A(r0)
            r1 = 1
            if (r0 == 0) goto L12
            if (r0 == r1) goto Lf
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
        Ld:
            r5 = r0
            goto L15
        Lf:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto Ld
        L12:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
            goto Ld
        L15:
            int r0 = r15.f19279h
            int r0 = p000.AbstractC0804Lz.m4582A(r0)
            if (r0 == 0) goto L2b
            if (r0 == r1) goto L28
            r1 = 2
            if (r0 == r1) goto L25
            r0 = 0
        L23:
            r6 = r0
            goto L2e
        L25:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L23
        L28:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L23
        L2b:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
            goto L23
        L2e:
            float r7 = r15.f19280i
            Nb r8 = r15.f19276e
            Ob r9 = r15.f19277f
            java.util.ArrayList r10 = r15.f19274c
            Ob r11 = r15.f19273b
            r2 = r12
            r3 = r13
            r4 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r2.f4733q = r4
            java.lang.String r13 = r15.f19272a
            r2.f4734r = r13
            boolean r13 = r15.f19281j
            r2.f4735s = r13
            Nb r13 = r15.f19275d
            xm r13 = r13.mo5012l0()
            r14 = r13
            Ez r14 = (p000.C0326Ez) r14
            r2.f4736t = r14
            r13.m35837a(r12)
            r4.m36208f(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.G12.<init>(IU0, ym, ZS1):void");
    }

    @Override // p000.AbstractC0790Lm, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        PointF pointF = NU0.f10166a;
        C0326Ez c0326Ez = this.f4736t;
        if (obj == 2) {
            c0326Ez.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10160I) {
            C13929xl2 c13929xl2 = this.f4737u;
            AbstractC8526ym abstractC8526ym = this.f4733q;
            if (c13929xl2 != null) {
                abstractC8526ym.m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f4737u = c13929xl22;
            c13929xl22.m35837a(this);
            abstractC8526ym.m36208f(c0326Ez);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f4734r;
    }

    @Override // p000.AbstractC0790Lm, p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        if (this.f4735s) {
            return;
        }
        C0326Ez c0326Ez = this.f4736t;
        int m2045l = c0326Ez.m2045l(c0326Ez.f60587c.mo4559f(), c0326Ez.m35838c());
        CI0 ci0 = this.f8934i;
        ci0.setColor(m2045l);
        C13929xl2 c13929xl2 = this.f4737u;
        if (c13929xl2 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl2.mo1903e());
        }
        super.mo2476h(canvas, matrix, i, c0500hx);
    }
}
