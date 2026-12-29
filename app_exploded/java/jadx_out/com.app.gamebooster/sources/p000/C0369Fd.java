package p000;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Fd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0369Fd implements InterfaceC0059At {

    /* renamed from: a */
    public final Class f4400a;

    /* renamed from: b */
    public final ArrayList f4401b;

    /* renamed from: c */
    public final EnumC0240Dd f4402c;

    /* renamed from: d */
    public final List f4403d;

    /* renamed from: e */
    public final ArrayList f4404e;

    /* renamed from: f */
    public final ArrayList f4405f;

    /* renamed from: g */
    public final ArrayList f4406g;

    public C0369Fd(Class cls, ArrayList arrayList, EnumC0240Dd enumC0240Dd, EnumC0304Ed enumC0304Ed, List list) {
        AbstractC10379bz0.m10865q(cls, "jClass");
        AbstractC10379bz0.m10865q(list, "methods");
        this.f4400a = cls;
        this.f4401b = arrayList;
        this.f4402c = enumC0240Dd;
        this.f4403d = list;
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.f4404e = arrayList2;
        List list3 = this.f4403d;
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            AbstractC10379bz0.m10862n(returnType);
            List list4 = AbstractC10426cF1.f22345a;
            Class<?> cls2 = (Class) AbstractC10426cF1.f22347c.get(returnType);
            if (cls2 != null) {
                returnType = cls2;
            }
            arrayList3.add(returnType);
        }
        this.f4405f = arrayList3;
        List list5 = this.f4403d;
        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(list5, 10));
        Iterator it3 = list5.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.f4406g = arrayList4;
        if (this.f4402c == EnumC0240Dd.f2792b && enumC0304Ed == EnumC0304Ed.f3531a && !AbstractC8207tz.m34807c1(this.f4401b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: a */
    public final List mo348a() {
        return this.f4404e;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ Member mo349b() {
        return null;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: c */
    public final boolean mo350c() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        if (r11.isInstance(r8) != false) goto L32;
     */
    @Override // p000.InterfaceC0059At
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call(java.lang.Object[] r18) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0369Fd.call(java.lang.Object[]):java.lang.Object");
    }

    @Override // p000.InterfaceC0059At
    public final Type getReturnType() {
        return this.f4400a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C0369Fd(java.lang.Class r8, java.util.ArrayList r9, p000.EnumC0240Dd r10) {
        /*
            r7 = this;
            Ed r4 = p000.EnumC0304Ed.f3532b
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = p000.AbstractC8272uz.m35021t0(r9, r0)
            r5.<init>(r0)
            java.util.Iterator r6 = r9.iterator()
        L11:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            java.lang.reflect.Method r0 = r8.getDeclaredMethod(r0, r1)
            r5.add(r0)
            goto L11
        L26:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0369Fd.<init>(java.lang.Class, java.util.ArrayList, Dd):void");
    }
}
