package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: mW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12091mW1 extends AbstractC0669K1 {

    /* renamed from: b */
    public static final C12091mW1 f52503b = new C12091mW1(new Object[0]);

    /* renamed from: a */
    public final Object[] f52504a;

    public C12091mW1(Object[] objArr) {
        this.f52504a = objArr;
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: a */
    public final AbstractC0669K1 mo1611a(int i, Object obj) {
        AbstractC13100sh0.m34372u(i, size());
        if (i == size()) {
            return mo1612b(obj);
        }
        int size = size();
        Object[] objArr = this.f52504a;
        if (size < 32) {
            Object[] objArr2 = new Object[size() + 1];
            AbstractC7626li.m32294m0(objArr, 0, objArr2, i, 6);
            AbstractC7626li.m32291j0(objArr, i + 1, objArr2, i, size());
            objArr2[i] = obj;
            return new C12091mW1(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        AbstractC7626li.m32291j0(objArr, i + 1, copyOf, i, size() - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C8843Dn1(copyOf, objArr3, size() + 1, 0);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: b */
    public final AbstractC0669K1 mo1612b(Object obj) {
        int size = size();
        Object[] objArr = this.f52504a;
        if (size >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new C8843Dn1(objArr, objArr2, size() + 1, 0);
        }
        Object[] copyOf = Arrays.copyOf(objArr, size() + 1);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[size()] = obj;
        return new C12091mW1(copyOf);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: d */
    public final AbstractC0669K1 mo3945d(Collection collection) {
        if (collection.size() + size() > 32) {
            C8897En1 mo1613f = mo1613f();
            mo1613f.addAll(collection);
            return mo1613f.m1986d();
        }
        Object[] copyOf = Arrays.copyOf(this.f52504a, collection.size() + size());
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[size] = it.next();
            size++;
        }
        return new C12091mW1(copyOf);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: f */
    public final C8897En1 mo1613f() {
        return new C8897En1(this, null, this.f52504a, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC13100sh0.m34371t(i, size());
        return this.f52504a[i];
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f52504a.length;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC7626li.m32264B0(this.f52504a, obj);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: j */
    public final AbstractC0669K1 mo1614j(C0594J1 c0594j1) {
        int size = size();
        int size2 = size();
        Object[] objArr = this.f52504a;
        Object[] objArr2 = objArr;
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = objArr[i];
            if (((Boolean) c0594j1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    AbstractC10379bz0.m10864p(objArr2, "copyOf(...)");
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArr2[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? f52503b : new C12091mW1(AbstractC7626li.m32296o0(objArr2, 0, size));
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: l */
    public final AbstractC0669K1 mo1615l(int i) {
        AbstractC13100sh0.m34371t(i, size());
        if (size() == 1) {
            return f52503b;
        }
        int size = size() - 1;
        Object[] objArr = this.f52504a;
        Object[] copyOf = Arrays.copyOf(objArr, size);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        AbstractC7626li.m32291j0(objArr, i, copyOf, i + 1, size());
        return new C12091mW1(copyOf);
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f52504a;
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC13100sh0.m34372u(i, size());
        return new C1914ar(this.f52504a, i, size());
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: m */
    public final AbstractC0669K1 mo1616m(int i, Object obj) {
        AbstractC13100sh0.m34371t(i, size());
        Object[] objArr = this.f52504a;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[i] = obj;
        return new C12091mW1(copyOf);
    }
}
