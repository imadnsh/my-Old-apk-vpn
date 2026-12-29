package p000;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* renamed from: zl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14253zl2 implements InterfaceC0059At {

    /* renamed from: a */
    public final boolean f62019a;

    /* renamed from: b */
    public final InterfaceC0059At f62020b;

    /* renamed from: c */
    public final Member f62021c;

    /* renamed from: d */
    public final C12555pI1 f62022d;

    /* renamed from: e */
    public final C8754Bx0[] f62023e;

    /* renamed from: f */
    public final boolean f62024f;

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0141, code lost:
    
        if ((r12 instanceof p000.InterfaceC1380Up) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        if (p000.AbstractC11247hI0.m29998G(r5) == true) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x032f A[EDGE_INSN: B:82:0x032f->B:64:0x032f BREAK  A[LOOP:3: B:68:0x0311->B:77:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C14253zl2(p000.InterfaceC7703mt r11, p000.InterfaceC0059At r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14253zl2.<init>(mt, At, boolean):void");
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: a */
    public final List mo348a() {
        return this.f62020b.mo348a();
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: b */
    public final Member mo349b() {
        return this.f62021c;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: c */
    public final boolean mo350c() {
        return this.f62020b instanceof C0798Lt;
    }

    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        Object invoke;
        Object obj;
        Object m30376e;
        AbstractC10379bz0.m10865q(objArr, "args");
        C12555pI1 c12555pI1 = this.f62022d;
        C8754Bx0 c8754Bx0 = (C8754Bx0) c12555pI1.f54706b;
        List[] listArr = (List[]) c12555pI1.f54707c;
        Method method = (Method) c12555pI1.f54708d;
        boolean isEmpty = c8754Bx0.isEmpty();
        int i = c8754Bx0.f62138b;
        int i2 = c8754Bx0.f62137a;
        if (!isEmpty) {
            if (this.f62024f) {
                XO0 xo0 = new XO0(objArr.length);
                for (int i3 = 0; i3 < i2; i3++) {
                    xo0.add(objArr[i3]);
                }
                if (i2 <= i) {
                    while (true) {
                        List<Method> list = listArr[i2];
                        Object obj2 = objArr[i2];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj2 != null) {
                                    m30376e = method2.invoke(obj2, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    AbstractC10379bz0.m10864p(returnType, "getReturnType(...)");
                                    m30376e = AbstractC11481il2.m30376e(returnType);
                                }
                                xo0.add(m30376e);
                            }
                        } else {
                            xo0.add(obj2);
                        }
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                int i4 = i + 1;
                int length = objArr.length - 1;
                if (i4 <= length) {
                    while (true) {
                        xo0.add(objArr[i4]);
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                    }
                }
                objArr = Uv2.m7518n(xo0).toArray(new Object[0]);
            } else {
                int length2 = objArr.length;
                Object[] objArr2 = new Object[length2];
                for (int i5 = 0; i5 < length2; i5++) {
                    if (i5 > i || i2 > i5) {
                        obj = objArr[i5];
                    } else {
                        List list2 = listArr[i5];
                        Method method3 = list2 != null ? (Method) AbstractC8207tz.m34814j1(list2) : null;
                        obj = objArr[i5];
                        if (method3 != null) {
                            if (obj != null) {
                                obj = method3.invoke(obj, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                AbstractC10379bz0.m10864p(returnType2, "getReturnType(...)");
                                obj = AbstractC11481il2.m30376e(returnType2);
                            }
                        }
                    }
                    objArr2[i5] = obj;
                }
                objArr = objArr2;
            }
        }
        Object call = this.f62020b.call(objArr);
        return (call == EnumC1281TG.f14601a || method == null || (invoke = method.invoke(null, call)) == null) ? call : invoke;
    }

    /* renamed from: d */
    public final C8754Bx0 m36358d(int i) {
        C8754Bx0[] c8754Bx0Arr = this.f62023e;
        if (i >= 0 && i < c8754Bx0Arr.length) {
            return c8754Bx0Arr[i];
        }
        if (c8754Bx0Arr.length == 0) {
            return new C8754Bx0(i, i, 1);
        }
        int length = ((C8754Bx0) AbstractC7626li.m32269G0(c8754Bx0Arr)).f62138b + 1 + (i - c8754Bx0Arr.length);
        return new C8754Bx0(length, length, 1);
    }

    @Override // p000.InterfaceC0059At
    public final Type getReturnType() {
        return this.f62020b.getReturnType();
    }
}
