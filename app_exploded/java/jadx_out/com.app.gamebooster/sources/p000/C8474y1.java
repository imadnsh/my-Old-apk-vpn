package p000;

import java.util.List;
import java.util.ListIterator;

/* renamed from: y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8474y1 extends C7932q1 implements ListIterator {

    /* renamed from: e */
    public final /* synthetic */ C8542z1 f60870e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8474y1(C8542z1 c8542z1) {
        super(c8542z1);
        this.f60870e = c8542z1;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C8542z1 c8542z1 = this.f60870e;
        boolean isEmpty = c8542z1.isEmpty();
        m35966b().add(obj);
        c8542z1.f61596f.f21641e++;
        if (isEmpty) {
            c8542z1.m36265a();
        }
    }

    /* renamed from: b */
    public final ListIterator m35966b() {
        m33466a();
        return (ListIterator) this.f55251b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m35966b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m35966b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return m35966b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m35966b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m35966b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8474y1(C8542z1 c8542z1, int i) {
        super(c8542z1, ((List) c8542z1.f61592b).listIterator(i));
        this.f60870e = c8542z1;
    }
}
