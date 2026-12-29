package p000;

import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: Qt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1130Qt extends AbstractC1194Rt {

    /* renamed from: e */
    public final boolean f12753e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AbstractC1130Qt(java.lang.reflect.Method r2, boolean r3, int r4) {
        /*
            r1 = this;
            r4 = r4 & 2
            if (r4 == 0) goto Le
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            r3 = r3 ^ 1
        Le:
            java.lang.reflect.Type[] r4 = r2.getGenericParameterTypes()
            java.lang.String r0 = "getGenericParameterTypes(...)"
            p000.AbstractC10379bz0.m10864p(r4, r0)
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1130Qt.<init>(java.lang.reflect.Method, boolean, int):void");
    }

    /* renamed from: f */
    public final Object m6106f(Object obj, Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        return this.f12753e ? Ti2.f14964a : ((Method) this.f13420a).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC1130Qt(java.lang.reflect.Method r3, boolean r4, java.lang.reflect.Type[] r5) {
        /*
            r2 = this;
            java.lang.reflect.Type r0 = r3.getGenericReturnType()
            java.lang.String r1 = "getGenericReturnType(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            if (r4 == 0) goto L10
            java.lang.Class r4 = r3.getDeclaringClass()
            goto L11
        L10:
            r4 = 0
        L11:
            r2.<init>(r3, r0, r4, r5)
            java.lang.Class r3 = java.lang.Void.TYPE
            boolean r3 = r0.equals(r3)
            r2.f12753e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1130Qt.<init>(java.lang.reflect.Method, boolean, java.lang.reflect.Type[]):void");
    }
}
