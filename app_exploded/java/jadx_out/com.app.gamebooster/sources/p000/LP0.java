package p000;

import java.util.AbstractList;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LP0 extends Ld2 implements ListIterator {

    /* renamed from: b */
    public final /* synthetic */ int f8679b;

    /* renamed from: c */
    public final /* synthetic */ AbstractList f8680c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LP0(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator);
        this.f8679b = i;
        this.f8680c = abstractList;
    }

    @Override // p000.Ld2
    /* renamed from: a */
    public final Object mo4336a(Object obj) {
        switch (this.f8679b) {
            case 0:
                return ((MP0) this.f8680c).f9320b.apply(obj);
            default:
                return ((NP0) this.f8680c).f10119b.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f8793a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f8793a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo4336a(((ListIterator) this.f8793a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f8793a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
