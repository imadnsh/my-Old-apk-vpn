package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: iz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11521iz0 extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: a */
    public final int[] f49672a;

    /* renamed from: b */
    public final int f49673b;

    /* renamed from: c */
    public final int f49674c;

    public C11521iz0(int[] iArr, int i, int i2) {
        this.f49672a = iArr;
        this.f49673b = i;
        this.f49674c = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return Uv2.m7480O(this.f49672a, ((Integer) obj).intValue(), this.f49673b, this.f49674c) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11521iz0)) {
            return super.equals(obj);
        }
        C11521iz0 c11521iz0 = (C11521iz0) obj;
        int size = size();
        if (c11521iz0.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.f49672a[this.f49673b + i] != c11521iz0.f49672a[c11521iz0.f49673b + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Cg2.m1351w(i, size());
        return Integer.valueOf(this.f49672a[this.f49673b + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.f49673b; i2 < this.f49674c; i2++) {
            i = (i * 31) + this.f49672a[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.f49674c;
        int[] iArr = this.f49672a;
        int i2 = this.f49673b;
        int m7480O = Uv2.m7480O(iArr, intValue, i2, i);
        if (m7480O >= 0) {
            return m7480O - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i2 = this.f49674c;
            while (true) {
                i2--;
                i = this.f49673b;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
                if (this.f49672a[i2] == intValue) {
                    break;
                }
            }
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Integer num = (Integer) obj;
        Cg2.m1351w(i, size());
        int i2 = this.f49673b + i;
        int[] iArr = this.f49672a;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f49674c - this.f49673b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        Cg2.m1290C(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int i3 = this.f49673b;
        return new C11521iz0(this.f49672a, i + i3, i3 + i2);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f49672a;
        int i = this.f49673b;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.f49674c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }
}
