package p000;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: yR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8501yR {

    /* renamed from: c */
    public static final C10381bz2 f61120c = new C10381bz2(18);

    /* renamed from: d */
    public static final int f61121d;

    /* renamed from: e */
    public static final int f61122e;

    /* renamed from: f */
    public static final int f61123f;

    /* renamed from: g */
    public static final int f61124g;

    /* renamed from: h */
    public static final int f61125h;

    /* renamed from: i */
    public static final int f61126i;

    /* renamed from: j */
    public static final int f61127j;

    /* renamed from: k */
    public static final int f61128k;

    /* renamed from: l */
    public static final int f61129l;

    /* renamed from: m */
    public static final C8501yR f61130m;

    /* renamed from: n */
    public static final C8501yR f61131n;

    /* renamed from: o */
    public static final C8501yR f61132o;

    /* renamed from: p */
    public static final C8501yR f61133p;

    /* renamed from: q */
    public static final C8501yR f61134q;

    /* renamed from: r */
    public static final ArrayList f61135r;

    /* renamed from: s */
    public static final ArrayList f61136s;

    /* renamed from: a */
    public final List f61137a;

    /* renamed from: b */
    public final int f61138b;

    static {
        C8437xR c8437xR;
        int i = f61121d;
        int i2 = i << 1;
        f61122e = i;
        int i3 = i << 2;
        f61123f = i2;
        int i4 = i << 3;
        f61124g = i3;
        int i5 = i << 4;
        f61125h = i4;
        int i6 = i << 5;
        f61126i = i5;
        f61127j = i6;
        f61121d = i << 7;
        int i7 = (i << 6) - 1;
        f61128k = i7;
        int i8 = i | i2 | i3;
        f61129l = i8;
        f61130m = new C8501yR(i7);
        f61131n = new C8501yR(i5 | i6);
        new C8501yR(i);
        new C8501yR(i2);
        new C8501yR(i3);
        f61132o = new C8501yR(i8);
        new C8501yR(i4);
        f61133p = new C8501yR(i5);
        f61134q = new C8501yR(i6);
        new C8501yR(i2 | i5 | i6);
        Field[] fields = C8501yR.class.getFields();
        AbstractC10379bz0.m10864p(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            C8437xR c8437xR2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            C8501yR c8501yR = obj instanceof C8501yR ? (C8501yR) obj : null;
            if (c8501yR != null) {
                int i9 = c8501yR.f61138b;
                String name = field2.getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                c8437xR2 = new C8437xR(i9, name);
            }
            if (c8437xR2 != null) {
                arrayList2.add(c8437xR2);
            }
        }
        f61135r = arrayList2;
        Field[] fields2 = C8501yR.class.getFields();
        AbstractC10379bz0.m10864p(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (AbstractC10379bz0.m10859k(((Field) next).getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Field field4 = (Field) it3.next();
            Object obj2 = field4.get(null);
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj2).intValue();
            if (intValue == ((-intValue) & intValue)) {
                String name2 = field4.getName();
                AbstractC10379bz0.m10864p(name2, "getName(...)");
                c8437xR = new C8437xR(intValue, name2);
            } else {
                c8437xR = null;
            }
            if (c8437xR != null) {
                arrayList5.add(c8437xR);
            }
        }
        f61136s = arrayList5;
    }

    public C8501yR(int i, List list) {
        AbstractC10379bz0.m10865q(list, "excludes");
        this.f61137a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i &= ~((AbstractC8368wR) it.next()).mo34903a();
        }
        this.f61138b = i;
    }

    /* renamed from: a */
    public final boolean m36090a(int i) {
        return (i & this.f61138b) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C8501yR.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        C8501yR c8501yR = (C8501yR) obj;
        return AbstractC10379bz0.m10859k(this.f61137a, c8501yR.f61137a) && this.f61138b == c8501yR.f61138b;
    }

    public final int hashCode() {
        return (this.f61137a.hashCode() * 31) + this.f61138b;
    }

    public final String toString() {
        Object obj;
        Iterator it = f61135r.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C8437xR) obj).f60370a == this.f61138b) {
                break;
            }
        }
        C8437xR c8437xR = (C8437xR) obj;
        String str = c8437xR != null ? c8437xR.f60371b : null;
        if (str == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = f61136s.iterator();
            while (it2.hasNext()) {
                C8437xR c8437xR2 = (C8437xR) it2.next();
                String str2 = m36090a(c8437xR2.f60370a) ? c8437xR2.f60371b : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = AbstractC8207tz.m34802X0(arrayList, " | ", null, null, null, 62);
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("DescriptorKindFilter(", str, ", ");
        m4597n.append(this.f61137a);
        m4597n.append(')');
        return m4597n.toString();
    }

    public /* synthetic */ C8501yR(int i) {
        this(i, C12994s00.f56619a);
    }
}
