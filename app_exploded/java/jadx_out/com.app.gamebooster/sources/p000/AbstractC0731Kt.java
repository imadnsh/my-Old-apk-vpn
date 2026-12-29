package p000;

import java.lang.reflect.Field;

/* renamed from: Kt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0731Kt extends AbstractC1194Rt {

    /* renamed from: e */
    public final boolean f8248e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC0731Kt(java.lang.reflect.Field r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            java.lang.String r0 = "TYPE"
            java.lang.Class r1 = java.lang.Void.TYPE
            p000.AbstractC10379bz0.m10864p(r1, r0)
            if (r7 == 0) goto Le
            java.lang.Class r7 = r5.getDeclaringClass()
            goto Lf
        Le:
            r7 = 0
        Lf:
            java.lang.reflect.Type r0 = r5.getGenericType()
            r2 = 1
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
            r3 = 0
            r2[r3] = r0
            r4.<init>(r5, r1, r7, r2)
            r4.f8248e = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0731Kt.<init>(java.lang.reflect.Field, boolean, boolean):void");
    }

    @Override // p000.InterfaceC0059At
    public Object call(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        mo2436d(objArr);
        ((Field) this.f13420a).set(this.f13422c != null ? AbstractC7626li.m32303v0(objArr) : null, AbstractC7626li.m32269G0(objArr));
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC1194Rt
    /* renamed from: d */
    public void mo2436d(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        super.mo2436d(objArr);
        if (this.f8248e && AbstractC7626li.m32269G0(objArr) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
        }
    }
}
