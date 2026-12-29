package p000;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NP0 extends AbstractSequentialList implements Serializable {

    /* renamed from: a */
    public final List f10118a;

    /* renamed from: b */
    public final InterfaceC8824De0 f10119b;

    public NP0(List list, InterfaceC8824De0 interfaceC8824De0) {
        list.getClass();
        this.f10118a = list;
        this.f10119b = interfaceC8824De0;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new LP0(this, this.f10118a.listIterator(i), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        this.f10118a.subList(i, i2).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10118a.size();
    }
}
