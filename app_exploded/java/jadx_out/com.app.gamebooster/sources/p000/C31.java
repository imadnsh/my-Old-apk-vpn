package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C31 implements List, InterfaceC14174zE0 {

    /* renamed from: a */
    public final /* synthetic */ int f1570a;

    /* renamed from: b */
    public final Object f1571b;

    public /* synthetic */ C31(Object obj, int i) {
        this.f1570a = i;
        this.f1571b = obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f1570a) {
            case 0:
                ((E31) this.f1571b).m1768a(obj);
                break;
            default:
                ((X31) this.f1571b).m8107b(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                E31 e31 = (E31) this.f1571b;
                if (i < 0 || i > e31.f3112b) {
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index ", " must be in 0..");
                    m4814u.append(e31.f3112b);
                    FB1.m2133G0(m4814u.toString());
                    throw null;
                }
                int i2 = 0;
                if (collection.isEmpty()) {
                    return false;
                }
                int size = collection.size() + e31.f3112b;
                Object[] objArr = e31.f3111a;
                if (objArr.length < size) {
                    e31.m1780m(size, objArr);
                }
                Object[] objArr2 = e31.f3111a;
                if (i != e31.f3112b) {
                    AbstractC7626li.m32291j0(objArr2, collection.size() + i, objArr2, i, e31.f3112b);
                }
                for (Object obj : collection) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        Uv2.m7523p0();
                        throw null;
                    }
                    objArr2[i2 + i] = obj;
                    i2 = i3;
                }
                e31.f3112b = collection.size() + e31.f3112b;
                return true;
            default:
                return ((X31) this.f1571b).m8110e(i, collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.f1570a) {
            case 0:
                ((E31) this.f1571b).m1771d();
                break;
            default:
                ((X31) this.f1571b).m8112h();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f1570a) {
            case 0:
                return ((E31) this.f1571b).m1774g(obj) >= 0;
            default:
                return ((X31) this.f1571b).m8113i(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                E31 e31 = (E31) this.f1571b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (e31.m1774g(it.next()) < 0) {
                        break;
                    }
                }
                break;
            default:
                X31 x31 = (X31) this.f1571b;
                x31.getClass();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!x31.m8113i(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.f1570a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                return ((E31) this.f1571b).m1773f(i);
            default:
                Y31.m8384a(i, this);
                return ((X31) this.f1571b).f17378a[i];
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.f1570a) {
            case 0:
                return ((E31) this.f1571b).m1774g(obj);
            default:
                return ((X31) this.f1571b).m8114j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f1570a) {
            case 0:
                return ((E31) this.f1571b).m1775h();
            default:
                return ((X31) this.f1571b).f17380c == 0;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f1570a) {
            case 0:
                return new B31(0, 0, this);
            default:
                return new B31(0, 1, this);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        switch (this.f1570a) {
            case 0:
                E31 e31 = (E31) this.f1571b;
                if (obj == null) {
                    Object[] objArr = e31.f3111a;
                    i = e31.f3112b - 1;
                    while (-1 < i) {
                        if (objArr[i] != null) {
                            i--;
                        }
                    }
                    return -1;
                }
                Object[] objArr2 = e31.f3111a;
                i = e31.f3112b - 1;
                while (-1 < i) {
                    if (!obj.equals(objArr2[i])) {
                        i--;
                    }
                }
                return -1;
                return i;
            default:
                X31 x31 = (X31) this.f1571b;
                Object[] objArr3 = x31.f17378a;
                for (int i2 = x31.f17380c - 1; i2 >= 0; i2--) {
                    if (AbstractC10379bz0.m10859k(obj, objArr3[i2])) {
                        return i2;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f1570a) {
            case 0:
                return new B31(0, 0, this);
            default:
                return new B31(0, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f1570a) {
            case 0:
                return ((E31) this.f1571b).m1777j(obj);
            default:
                return ((X31) this.f1571b).m8115k(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                E31 e31 = (E31) this.f1571b;
                e31.getClass();
                int i = e31.f3112b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    e31.m1777j(it.next());
                }
                if (i != e31.f3112b) {
                }
                break;
            default:
                X31 x31 = (X31) this.f1571b;
                x31.getClass();
                if (!collection.isEmpty()) {
                    int i2 = x31.f17380c;
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        x31.m8115k(it2.next());
                    }
                    if (i2 != x31.f17380c) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                E31 e31 = (E31) this.f1571b;
                e31.getClass();
                int i = e31.f3112b;
                Object[] objArr = e31.f3111a;
                for (int i2 = i - 1; -1 < i2; i2--) {
                    if (!collection.contains(objArr[i2])) {
                        e31.m1778k(i2);
                    }
                }
                if (i != e31.f3112b) {
                }
                break;
            default:
                X31 x31 = (X31) this.f1571b;
                int i3 = x31.f17380c;
                for (int i4 = i3 - 1; -1 < i4; i4--) {
                    if (!collection.contains(x31.f17378a[i4])) {
                        x31.m8116l(i4);
                    }
                }
                if (i3 != x31.f17380c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        switch (this.f1570a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                E31 e31 = (E31) this.f1571b;
                if (i < 0 || i >= e31.f3112b) {
                    e31.m1781n(i);
                    throw null;
                }
                Object[] objArr = e31.f3111a;
                Object obj2 = objArr[i];
                objArr[i] = obj;
                return obj2;
            default:
                Y31.m8384a(i, this);
                Object[] objArr2 = ((X31) this.f1571b).f17378a;
                Object obj3 = objArr2[i];
                objArr2[i] = obj;
                return obj3;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        switch (this.f1570a) {
            case 0:
                return ((E31) this.f1571b).f3112b;
            default:
                return ((X31) this.f1571b).f17380c;
        }
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.f1570a) {
            case 0:
                AbstractC9793Vc1.m7689b(i, i2, this);
                return new D31(this, i, i2, 0);
            default:
                Y31.m8385b(i, i2, this);
                return new D31(this, i, i2, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f1570a) {
        }
        return R81.m6222T(this);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        switch (this.f1570a) {
            case 0:
                E31 e31 = (E31) this.f1571b;
                if (i >= 0 && i <= (i2 = e31.f3112b)) {
                    int i3 = i2 + 1;
                    Object[] objArr = e31.f3111a;
                    if (objArr.length < i3) {
                        e31.m1780m(i3, objArr);
                    }
                    Object[] objArr2 = e31.f3111a;
                    int i4 = e31.f3112b;
                    if (i != i4) {
                        AbstractC7626li.m32291j0(objArr2, i + 1, objArr2, i, i4);
                    }
                    objArr2[i] = obj;
                    e31.f3112b++;
                    return;
                }
                StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index ", " must be in 0..");
                m4814u.append(e31.f3112b);
                FB1.m2133G0(m4814u.toString());
                throw null;
            default:
                ((X31) this.f1571b).m8106a(i, obj);
                return;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f1570a) {
            case 0:
                return new B31(i, 0, this);
            default:
                return new B31(i, 1, this);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        switch (this.f1570a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                return ((E31) this.f1571b).m1778k(i);
            default:
                Y31.m8384a(i, this);
                return ((X31) this.f1571b).m8116l(i);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(objArr, "array");
                break;
        }
        return R81.m6223U(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f1570a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                E31 e31 = (E31) this.f1571b;
                int i = e31.f3112b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    e31.m1768a(it.next());
                }
                return i != e31.f3112b;
            default:
                X31 x31 = (X31) this.f1571b;
                return x31.m8110e(x31.f17380c, collection);
        }
    }
}
