package p000;

import java.util.Arrays;

/* renamed from: xs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13948xs0 extends C13459us0 {

    /* renamed from: d */
    public final X61 f60702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13948xs0() {
        super(4);
        X61 x61 = X61.f17411b;
        this.f60702d = x61;
    }

    @Override // p000.C13459us0, p000.AbstractC10848es0
    /* renamed from: c */
    public final AbstractC10848es0 mo29210c(Object obj) {
        super.mo29210c(obj);
        return this;
    }

    @Override // p000.C13459us0
    /* renamed from: g */
    public final C13459us0 mo29210c(Object obj) {
        super.mo29210c(obj);
        return this;
    }

    @Override // p000.C13459us0
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ AbstractC13622vs0 mo35004h() {
        throw null;
    }

    /* renamed from: i */
    public final C12222nG1 m35888i() {
        C12222nG1 c12222nG1;
        Object[] objArr = this.f44436a;
        int i = this.f44437b;
        X61 x61 = this.f60702d;
        if (i == 0) {
            c12222nG1 = AbstractC14110ys0.m36222r(x61);
        } else {
            AbstractC6490eM.m29074m(i, objArr);
            Arrays.sort(objArr, 0, i, x61);
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (x61.compare(obj, objArr[i2 - 1]) != 0) {
                    objArr[i2] = obj;
                    i2++;
                }
            }
            Arrays.fill(objArr, i2, i, (Object) null);
            if (i2 < objArr.length / 2) {
                objArr = Arrays.copyOf(objArr, i2);
            }
            c12222nG1 = new C12222nG1(AbstractC12315ns0.m32840m(i2, objArr), x61);
        }
        this.f44437b = c12222nG1.f53088g.size();
        this.f44438c = true;
        return c12222nG1;
    }
}
