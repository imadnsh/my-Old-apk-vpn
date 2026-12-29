package p000;

import java.lang.reflect.Field;

/* renamed from: Gt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0456Gt extends AbstractC1194Rt {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC0456Gt(java.lang.reflect.Field r3, boolean r4) {
        /*
            r2 = this;
            java.lang.reflect.Type r0 = r3.getGenericType()
            java.lang.String r1 = "getGenericType(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            if (r4 == 0) goto L10
            java.lang.Class r4 = r3.getDeclaringClass()
            goto L11
        L10:
            r4 = 0
        L11:
            r1 = 0
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r2.<init>(r3, r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0456Gt.<init>(java.lang.reflect.Field, boolean):void");
    }

    @Override // p000.InterfaceC0059At
    public Object call(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        mo2436d(objArr);
        return ((Field) this.f13420a).get(this.f13422c != null ? AbstractC7626li.m32303v0(objArr) : null);
    }
}
