package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* renamed from: cH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10430cH1 implements InterfaceC7744nX, InterfaceC12298nm1, InterfaceC8778Ci0, InterfaceC8258um, ZF0 {

    /* renamed from: a */
    public final Matrix f22359a = new Matrix();

    /* renamed from: b */
    public final Path f22360b = new Path();

    /* renamed from: c */
    public final IU0 f22361c;

    /* renamed from: d */
    public final AbstractC8526ym f22362d;

    /* renamed from: e */
    public final String f22363e;

    /* renamed from: f */
    public final boolean f22364f;

    /* renamed from: g */
    public final C13021s90 f22365g;

    /* renamed from: h */
    public final C13021s90 f22366h;

    /* renamed from: i */
    public final Fd2 f22367i;

    /* renamed from: j */
    public C0821ME f22368j;

    public C10430cH1(IU0 iu0, AbstractC8526ym abstractC8526ym, C12055mE1 c12055mE1) {
        this.f22361c = iu0;
        this.f22362d = abstractC8526ym;
        this.f22363e = c12055mE1.f52280b;
        this.f22364f = c12055mE1.f52282d;
        C13021s90 mo5012l0 = c12055mE1.f52281c.mo5012l0();
        this.f22365g = mo5012l0;
        abstractC8526ym.m36208f(mo5012l0);
        mo5012l0.m35837a(this);
        C13021s90 mo5012l02 = ((C0974Ob) c12055mE1.f52283e).mo5012l0();
        this.f22366h = mo5012l02;
        abstractC8526ym.m36208f(mo5012l02);
        mo5012l02.m35837a(this);
        C1302Tb c1302Tb = (C1302Tb) c12055mE1.f52284f;
        c1302Tb.getClass();
        Fd2 fd2 = new Fd2(c1302Tb);
        this.f22367i = fd2;
        fd2.m2319a(abstractC8526ym);
        fd2.m2320b(this);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f22361c.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        this.f22368j.mo1844b(list, list2);
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, this);
        for (int i2 = 0; i2 < this.f22368j.f9248i.size(); i2++) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) this.f22368j.f9248i.get(i2);
            if (interfaceC0278EE instanceof ZF0) {
                AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, (ZF0) interfaceC0278EE);
            }
        }
    }

    @Override // p000.InterfaceC12298nm1
    /* renamed from: d */
    public final Path mo2629d() {
        Path mo2629d = this.f22368j.mo2629d();
        Path path = this.f22360b;
        path.reset();
        float floatValue = ((Float) this.f22365g.mo1903e()).floatValue();
        float floatValue2 = ((Float) this.f22366h.mo1903e()).floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            Matrix m2324f = this.f22367i.m2324f(i + floatValue2);
            Matrix matrix = this.f22359a;
            matrix.set(m2324f);
            path.addPath(mo2629d, matrix);
        }
        return path;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        this.f22368j.mo664e(rectF, matrix, z);
    }

    @Override // p000.InterfaceC8778Ci0
    /* renamed from: f */
    public final void mo1373f(ListIterator listIterator) {
        if (this.f22368j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((InterfaceC0278EE) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f22368j = new C0821ME(this.f22361c, this.f22362d, "Repeater", this.f22364f, arrayList, null);
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        if (this.f22367i.m2321c(c9076Hw0, obj)) {
            return;
        }
        if (obj == NU0.f10184s) {
            this.f22365g.m35840j(c9076Hw0);
        } else if (obj == NU0.f10185t) {
            this.f22366h.m35840j(c9076Hw0);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f22363e;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        float floatValue = ((Float) this.f22365g.mo1903e()).floatValue();
        float floatValue2 = ((Float) this.f22366h.mo1903e()).floatValue();
        Fd2 fd2 = this.f22367i;
        float floatValue3 = ((Float) fd2.f4429v.mo1903e()).floatValue() / 100.0f;
        float floatValue4 = ((Float) fd2.f4430w.mo1903e()).floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.f22359a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(fd2.m2324f(f + floatValue2));
            this.f22368j.mo2476h(canvas, matrix2, (int) (AbstractC14135z01.m36263f(floatValue3, floatValue4, f / floatValue) * i), c0500hx);
        }
    }
}
