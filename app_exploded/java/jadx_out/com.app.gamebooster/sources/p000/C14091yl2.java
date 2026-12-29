package p000;

import com.ironsource.C5266r2;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: yl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14091yl2 implements InterfaceC0059At {

    /* renamed from: a */
    public final Method f61378a;

    /* renamed from: b */
    public final Method f61379b;

    /* renamed from: c */
    public final ArrayList f61380c;

    /* renamed from: d */
    public final ArrayList f61381d;

    /* renamed from: e */
    public final ArrayList f61382e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    public C14091yl2(InterfaceC9850We0 interfaceC9850We0, AbstractC12872rE0 abstractC12872rE0, String str, List list) {
        ?? m7483R;
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "constructorDesc");
        Method m33786n = abstractC12872rE0.m33786n("constructor-impl", str);
        AbstractC10379bz0.m10862n(m33786n);
        this.f61378a = m33786n;
        Method m33786n2 = abstractC12872rE0.m33786n("box-impl", AbstractC13814x12.m35607S0(str, "V") + AbstractC10426cF1.m11012b(abstractC12872rE0.mo6978a()));
        AbstractC10379bz0.m10862n(m33786n2);
        this.f61379b = m33786n2;
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            List list3 = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC13206tI0 type = ((InterfaceC13113sl1) it.next()).getType();
            AbstractC10379bz0.m10864p(type, "getType(...)");
            KU1 m33645k = AbstractC12776qh2.m33645k(type);
            ArrayList m34069L = AbstractC13019s81.m34069L(m33645k);
            if (m34069L == null) {
                Class m34109m0 = AbstractC13019s81.m34109m0(m33645k);
                if (m34109m0 != null) {
                    list3 = Uv2.m7483R(AbstractC13019s81.m34064G(m34109m0, interfaceC9850We0));
                }
            } else {
                list3 = m34069L;
            }
            arrayList.add(list3);
        }
        this.f61380c = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            InterfaceC8602zx mo1043c = ((InterfaceC13113sl1) obj).getType().mo362r0().mo1043c();
            AbstractC10379bz0.m10863o(mo1043c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) mo1043c;
            List list4 = (List) this.f61380c.get(i);
            if (list4 != null) {
                List list5 = list4;
                m7483R = new ArrayList(AbstractC8272uz.m35021t0(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    m7483R.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class m30382k = AbstractC11481il2.m30382k(interfaceC6464dx);
                AbstractC10379bz0.m10862n(m30382k);
                m7483R = Uv2.m7483R(m30382k);
            }
            arrayList2.add(m7483R);
            i = i2;
        }
        this.f61381d = arrayList2;
        this.f61382e = AbstractC8272uz.m35022u0(arrayList2);
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: a */
    public final List mo348a() {
        return this.f61382e;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        ?? m7483R;
        AbstractC10379bz0.m10865q(objArr, "args");
        ArrayList arrayList = this.f61380c;
        AbstractC10379bz0.m10865q(arrayList, C5266r2.f37146d);
        int length = objArr.length;
        ArrayList arrayList2 = new ArrayList(Math.min(AbstractC8272uz.m35021t0(arrayList, 10), length));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i >= length) {
                break;
            }
            arrayList2.add(new Pair(objArr[i], next));
            i++;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            Object obj = pair.f51157a;
            List list = (List) pair.f51158b;
            if (list != null) {
                List list2 = list;
                m7483R = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    m7483R.add(((Method) it3.next()).invoke(obj, null));
                }
            } else {
                m7483R = Uv2.m7483R(obj);
            }
            AbstractC8539yz.m36252x0((Iterable) m7483R, arrayList3);
        }
        Object[] array = arrayList3.toArray(new Object[0]);
        this.f61378a.invoke(null, Arrays.copyOf(array, array.length));
        return this.f61379b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // p000.InterfaceC0059At
    public final Type getReturnType() {
        Class<?> returnType = this.f61379b.getReturnType();
        AbstractC10379bz0.m10864p(returnType, "getReturnType(...)");
        return returnType;
    }
}
