package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D31 implements List, InterfaceC14174zE0 {

    /* renamed from: a */
    public final /* synthetic */ int f2401a;

    /* renamed from: b */
    public final Object f2402b;

    /* renamed from: c */
    public final int f2403c;

    /* renamed from: d */
    public int f2404d;

    public /* synthetic */ D31(List list, int i, int i2, int i3) {
        this.f2401a = i3;
        this.f2402b = list;
        this.f2403c = i;
        this.f2404d = i2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d;
                this.f2404d = i + 1;
                this.f2402b.add(i, obj);
                break;
            default:
                int i2 = this.f2404d;
                this.f2404d = i2 + 1;
                this.f2402b.add(i2, obj);
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f2402b.addAll(i + this.f2403c, collection);
                this.f2404d = collection.size() + this.f2404d;
                if (collection.size() > 0) {
                }
                break;
            default:
                this.f2402b.addAll(i + this.f2403c, collection);
                int size = collection.size();
                this.f2404d += size;
                if (size > 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d - 1;
                int i2 = this.f2403c;
                if (i2 <= i) {
                    while (true) {
                        this.f2402b.remove(i);
                        if (i != i2) {
                            i--;
                        }
                    }
                }
                this.f2404d = i2;
                break;
            default:
                int i3 = this.f2404d - 1;
                int i4 = this.f2403c;
                if (i4 <= i3) {
                    while (true) {
                        this.f2402b.remove(i3);
                        if (i3 != i4) {
                            i3--;
                        }
                    }
                }
                this.f2404d = i4;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d;
                for (int i2 = this.f2403c; i2 < i; i2++) {
                    if (AbstractC10379bz0.m10859k(this.f2402b.get(i2), obj)) {
                        break;
                    }
                }
                break;
            default:
                int i3 = this.f2404d;
                for (int i4 = this.f2403c; i4 < i3; i4++) {
                    if (AbstractC10379bz0.m10859k(this.f2402b.get(i4), obj)) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i) {
        switch (this.f2401a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                return this.f2402b.get(i + this.f2403c);
            default:
                Y31.m8384a(i, this);
                return this.f2402b.get(i + this.f2403c);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d;
                int i2 = this.f2403c;
                for (int i3 = i2; i3 < i; i3++) {
                    if (AbstractC10379bz0.m10859k(this.f2402b.get(i3), obj)) {
                        return i3 - i2;
                    }
                }
                return -1;
            default:
                int i4 = this.f2404d;
                int i5 = this.f2403c;
                for (int i6 = i5; i6 < i4; i6++) {
                    if (AbstractC10379bz0.m10859k(this.f2402b.get(i6), obj)) {
                        return i6 - i5;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f2401a) {
            case 0:
                if (this.f2404d == this.f2403c) {
                }
                break;
            default:
                if (this.f2404d == this.f2403c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2401a) {
            case 0:
                return new B31(0, 0, this);
            default:
                return new B31(0, 1, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d - 1;
                int i2 = this.f2403c;
                if (i2 <= i) {
                    while (!AbstractC10379bz0.m10859k(this.f2402b.get(i), obj)) {
                        if (i != i2) {
                            i--;
                        }
                    }
                    return i - i2;
                }
                return -1;
            default:
                int i3 = this.f2404d - 1;
                int i4 = this.f2403c;
                if (i4 <= i3) {
                    while (!AbstractC10379bz0.m10859k(this.f2402b.get(i3), obj)) {
                        if (i3 != i4) {
                            i3--;
                        }
                    }
                    return i3 - i4;
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f2401a) {
            case 0:
                return new B31(0, 0, this);
            default:
                return new B31(0, 1, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f2401a) {
            case 0:
                int i = this.f2404d;
                for (int i2 = this.f2403c; i2 < i; i2++) {
                    ?? r2 = this.f2402b;
                    if (AbstractC10379bz0.m10859k(r2.get(i2), obj)) {
                        r2.remove(i2);
                        this.f2404d--;
                        break;
                    }
                }
                break;
            default:
                int i3 = this.f2404d;
                for (int i4 = this.f2403c; i4 < i3; i4++) {
                    ?? r22 = this.f2402b;
                    if (AbstractC10379bz0.m10859k(r22.get(i4), obj)) {
                        r22.remove(i4);
                        this.f2404d--;
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                int i = this.f2404d;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                if (i != this.f2404d) {
                }
                break;
            default:
                int i2 = this.f2404d;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                if (i2 != this.f2404d) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                int i = this.f2404d;
                int i2 = i - 1;
                int i3 = this.f2403c;
                if (i3 <= i2) {
                    while (true) {
                        ?? r3 = this.f2402b;
                        if (!collection.contains(r3.get(i2))) {
                            r3.remove(i2);
                            this.f2404d--;
                        }
                        if (i2 != i3) {
                            i2--;
                        }
                    }
                }
                if (i != this.f2404d) {
                }
                break;
            default:
                int i4 = this.f2404d;
                int i5 = i4 - 1;
                int i6 = this.f2403c;
                if (i6 <= i5) {
                    while (true) {
                        ?? r32 = this.f2402b;
                        if (!collection.contains(r32.get(i5))) {
                            r32.remove(i5);
                            this.f2404d--;
                        }
                        if (i5 != i6) {
                            i5--;
                        }
                    }
                }
                if (i4 != this.f2404d) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i, Object obj) {
        switch (this.f2401a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                return this.f2402b.set(i + this.f2403c, obj);
            default:
                Y31.m8384a(i, this);
                return this.f2402b.set(i + this.f2403c, obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.f2401a) {
            case 0:
                i = this.f2404d;
                i2 = this.f2403c;
                break;
            default:
                i = this.f2404d;
                i2 = this.f2403c;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.f2401a) {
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
        switch (this.f2401a) {
        }
        return R81.m6222T(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i, Object obj) {
        switch (this.f2401a) {
            case 0:
                this.f2402b.add(i + this.f2403c, obj);
                this.f2404d++;
                break;
            default:
                this.f2402b.add(i + this.f2403c, obj);
                this.f2404d++;
                break;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f2401a) {
            case 0:
                return new B31(i, 0, this);
            default:
                return new B31(i, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(objArr, "array");
                break;
        }
        return R81.m6223U(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f2401a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f2402b.addAll(this.f2404d, collection);
                this.f2404d = collection.size() + this.f2404d;
                if (collection.size() > 0) {
                }
                break;
            default:
                this.f2402b.addAll(this.f2404d, collection);
                int size = collection.size();
                this.f2404d += size;
                if (size > 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i) {
        switch (this.f2401a) {
            case 0:
                AbstractC9793Vc1.m7688a(i, this);
                this.f2404d--;
                return this.f2402b.remove(i + this.f2403c);
            default:
                Y31.m8384a(i, this);
                this.f2404d--;
                return this.f2402b.remove(i + this.f2403c);
        }
    }
}
