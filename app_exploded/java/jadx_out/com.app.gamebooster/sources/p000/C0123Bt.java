package p000;

import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* renamed from: Bt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0123Bt extends AbstractC1194Rt implements InterfaceC1380Up {

    /* renamed from: e */
    public final /* synthetic */ int f1362e;

    /* renamed from: f */
    public final Object f1363f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0123Bt(java.lang.reflect.Constructor r4, java.lang.Object r5, int r6) {
        /*
            r3 = this;
            r3.f1362e = r6
            switch(r6) {
                case 1: goto L34;
                default: goto L5;
            }
        L5:
            java.lang.String r6 = "constructor"
            p000.AbstractC10379bz0.m10865q(r4, r6)
            java.lang.Class r6 = r4.getDeclaringClass()
            java.lang.String r0 = "getDeclaringClass(...)"
            p000.AbstractC10379bz0.m10864p(r6, r0)
            java.lang.reflect.Type[] r0 = r4.getGenericParameterTypes()
            java.lang.String r1 = "getGenericParameterTypes(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            int r1 = r0.length
            r2 = 2
            if (r1 > r2) goto L24
            r0 = 0
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
            goto L2b
        L24:
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object[] r0 = p000.AbstractC7626li.m32296o0(r0, r2, r1)
        L2b:
            java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
            r1 = 0
            r3.<init>(r4, r6, r1, r0)
            r3.f1363f = r5
            return
        L34:
            java.lang.String r6 = "constructor"
            p000.AbstractC10379bz0.m10865q(r4, r6)
            java.lang.Class r6 = r4.getDeclaringClass()
            java.lang.String r0 = "getDeclaringClass(...)"
            p000.AbstractC10379bz0.m10864p(r6, r0)
            java.lang.reflect.Type[] r0 = r4.getGenericParameterTypes()
            java.lang.String r1 = "getGenericParameterTypes(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            r1 = 0
            r3.<init>(r4, r6, r1, r0)
            r3.f1363f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0123Bt.<init>(java.lang.reflect.Constructor, java.lang.Object, int):void");
    }

    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        switch (this.f1362e) {
            case 0:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                Constructor constructor = (Constructor) this.f13420a;
                EH0 eh0 = new EH0(3);
                eh0.m1848a(this.f1363f);
                eh0.m1849b(objArr);
                eh0.m1848a(null);
                ArrayList arrayList = eh0.f3269a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                Constructor constructor2 = (Constructor) this.f13420a;
                EH0 eh02 = new EH0(2);
                eh02.m1848a(this.f1363f);
                eh02.m1849b(objArr);
                ArrayList arrayList2 = eh02.f3269a;
                return constructor2.newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
