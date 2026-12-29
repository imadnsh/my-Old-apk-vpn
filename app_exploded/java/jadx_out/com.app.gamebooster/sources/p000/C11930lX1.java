package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: lX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11930lX1 implements Parcelable, InterfaceC12507p02, List, RandomAccess, InterfaceC14174zE0 {
    public static final Parcelable.Creator<C11930lX1> CREATOR = new C11767kX1(0);

    /* renamed from: a */
    public C12341o02 f51626a;

    public C11930lX1(AbstractC0669K1 abstractC0669K1) {
        OW1 m7650j = VW1.m7650j();
        C12341o02 c12341o02 = new C12341o02(m7650j.mo5219g(), abstractC0669K1);
        if (!(m7650j instanceof C9154Jh0)) {
            c12341o02.f55900b = new C12341o02(1, abstractC0669K1);
        }
        this.f51626a = c12341o02;
    }

    /* renamed from: a */
    public final void m32230a(int i, int i2) {
        int i3;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i3 = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            C8897En1 mo1613f = abstractC0669K1.mo1613f();
            mo1613f.subList(i, i2).clear();
            AbstractC0669K1 m1986d = mo1613f.m1986d();
            if (AbstractC10379bz0.m10859k(m1986d, abstractC0669K1)) {
                return;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i3, m1986d, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo1612b = abstractC0669K1.mo1612b(obj);
            if (mo1612b.equals(abstractC0669K1)) {
                return false;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i, mo1612b, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return R81.m6214L(this, new DK0(i, collection));
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        abstractC12833r02.f55900b = this.f51626a;
        this.f51626a = (C12341o02) abstractC12833r02;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        OW1 m7650j;
        C12341o02 c12341o02 = this.f51626a;
        AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (VW1.f16303c) {
            m7650j = VW1.m7650j();
            C12341o02 c12341o022 = (C12341o02) VW1.m7663w(c12341o02, this, m7650j);
            synchronized (R81.f12913b) {
                c12341o022.f53696c = C12091mW1.f52503b;
                c12341o022.f53697d++;
                c12341o022.f53698e++;
            }
        }
        VW1.m7654n(m7650j, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return R81.m6209G(this).f53696c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return R81.m6209G(this).f53696c.containsAll(collection);
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f51626a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return R81.m6209G(this).f53696c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return R81.m6209G(this).f53696c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return R81.m6209G(this).f53696c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return R81.m6209G(this).f53696c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C11476ik0(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        Object obj = get(i);
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i2 = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo1615l = abstractC0669K1.mo1615l(i);
            if (mo1615l.equals(abstractC0669K1)) {
                break;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i2, mo1615l, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo1614j = abstractC0669K1.mo1614j(new C0594J1(0, collection));
            if (AbstractC10379bz0.m10859k(mo1614j, abstractC0669K1)) {
                return false;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i, mo1614j, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return R81.m6214L(this, new C0594J1(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        Object obj2 = get(i);
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i2 = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo1616m = abstractC0669K1.mo1616m(i, obj);
            if (mo1616m.equals(abstractC0669K1)) {
                break;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i2, mo1616m, false);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return R81.m6209G(this).f53696c.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            AbstractC9119Iq1.m3678a("fromIndex or toIndex are out of bounds");
        }
        return new S12(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return R81.m6222T(this);
    }

    public final String toString() {
        C12341o02 c12341o02 = this.f51626a;
        AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((C12341o02) VW1.m7648h(c12341o02)).f53696c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC0669K1 abstractC0669K1 = R81.m6209G(this).f53696c;
        int size = abstractC0669K1.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeValue(abstractC0669K1.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo3945d = abstractC0669K1.mo3945d(collection);
            if (AbstractC10379bz0.m10859k(mo3945d, abstractC0669K1)) {
                return false;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i, mo3945d, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C11476ik0(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return R81.m6223U(this, objArr);
    }

    public C11930lX1() {
        this(C12091mW1.f52503b);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i2 = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            AbstractC0669K1 mo1611a = abstractC0669K1.mo1611a(i, obj);
            if (mo1611a.equals(abstractC0669K1)) {
                return;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i2, mo1611a, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = this.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            int indexOf = abstractC0669K1.indexOf(obj);
            AbstractC0669K1 mo1615l = indexOf != -1 ? abstractC0669K1.mo1615l(indexOf) : abstractC0669K1;
            if (mo1615l.equals(abstractC0669K1)) {
                return false;
            }
            C12341o02 c12341o023 = this.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, this, m7650j), i, mo1615l, true);
            }
            VW1.m7654n(m7650j, this);
        } while (!m6238o);
        return true;
    }
}
