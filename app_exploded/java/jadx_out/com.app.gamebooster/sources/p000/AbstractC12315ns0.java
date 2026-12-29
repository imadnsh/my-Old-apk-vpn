package p000;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: ns0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12315ns0 extends AbstractC11011fs0 implements List, RandomAccess {

    /* renamed from: b */
    public static final C11663js0 f53588b = new C11663js0(C11081gG1.f45491e, 0);

    /* renamed from: m */
    public static C11081gG1 m32840m(int i, Object[] objArr) {
        return i == 0 ? C11081gG1.f45491e : new C11081gG1(objArr, i);
    }

    /* renamed from: n */
    public static C11500is0 m32841n() {
        return new C11500is0(4);
    }

    /* renamed from: o */
    public static AbstractC12315ns0 m32842o(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return m32843q((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return C11081gG1.f45491e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return m32846u(next);
        }
        C11500is0 c11500is0 = new C11500is0(4);
        c11500is0.m29208a(next);
        while (it.hasNext()) {
            c11500is0.m29208a(it.next());
        }
        return c11500is0.m31341g();
    }

    /* renamed from: q */
    public static AbstractC12315ns0 m32843q(Collection collection) {
        if (!(collection instanceof AbstractC11011fs0)) {
            Object[] array = collection.toArray();
            AbstractC6490eM.m29074m(array.length, array);
            return m32840m(array.length, array);
        }
        AbstractC12315ns0 mo29645a = ((AbstractC11011fs0) collection).mo29645a();
        if (!mo29645a.mo29650k()) {
            return mo29645a;
        }
        Object[] array2 = mo29645a.toArray(AbstractC11011fs0.f45247a);
        return m32840m(array2.length, array2);
    }

    /* renamed from: r */
    public static C11081gG1 m32844r(Object[] objArr) {
        if (objArr.length == 0) {
            return C11081gG1.f45491e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC6490eM.m29074m(objArr2.length, objArr2);
        return m32840m(objArr2.length, objArr2);
    }

    /* renamed from: t */
    public static C11081gG1 m32845t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        AbstractC6490eM.m29074m(5, objArr);
        return m32840m(5, objArr);
    }

    /* renamed from: u */
    public static C11081gG1 m32846u(Object obj) {
        Object[] objArr = {obj};
        AbstractC6490eM.m29074m(1, objArr);
        return m32840m(1, objArr);
    }

    /* renamed from: v */
    public static C11081gG1 m32847v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC6490eM.m29074m(2, objArr);
        return m32840m(2, objArr);
    }

    /* renamed from: w */
    public static C11081gG1 m32848w(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        Cg2.m1349u(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        AbstractC6490eM.m29074m(length, objArr2);
        return m32840m(length, objArr2);
    }

    /* renamed from: y */
    public static C11081gG1 m32849y(AbstractC8883Eg1 abstractC8883Eg1, AbstractCollection abstractCollection) {
        abstractC8883Eg1.getClass();
        if (abstractCollection == null) {
            Iterator it = abstractCollection.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            abstractCollection = arrayList;
        }
        Object[] array = abstractCollection.toArray();
        AbstractC6490eM.m29074m(array.length, array);
        Arrays.sort(array, abstractC8883Eg1);
        return m32840m(array.length, array);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: a */
    public final AbstractC12315ns0 mo29645a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public int mo29646b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && AbstractC0492HP.m3139w(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (AbstractC0492HP.m3139w(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C11663js0 listIterator(int i) {
        Cg2.m1289B(i, size());
        return isEmpty() ? f53588b : new C11663js0(this, i);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: x */
    public AbstractC12315ns0 mo32085x() {
        return size() <= 1 ? this : new C11826ks0(this);
    }

    @Override // java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public AbstractC12315ns0 subList(int i, int i2) {
        Cg2.m1290C(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? C11081gG1.f45491e : new C11989ls0(this, i, i3);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
