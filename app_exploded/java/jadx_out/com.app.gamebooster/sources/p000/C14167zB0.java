package p000;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: zB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14167zB0 extends PB0 implements Iterable {

    /* renamed from: a */
    public final ArrayList f61712a = new ArrayList();

    @Override // p000.PB0
    /* renamed from: a */
    public final BigDecimal mo5553a() {
        return m36294o().mo5553a();
    }

    @Override // p000.PB0
    /* renamed from: b */
    public final boolean mo5554b() {
        return m36294o().mo5554b();
    }

    @Override // p000.PB0
    /* renamed from: d */
    public final int mo5555d() {
        return m36294o().mo5555d();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C14167zB0) && ((C14167zB0) obj).f61712a.equals(this.f61712a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f61712a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f61712a.iterator();
    }

    @Override // p000.PB0
    /* renamed from: l */
    public final long mo5559l() {
        return m36294o().mo5559l();
    }

    @Override // p000.PB0
    /* renamed from: m */
    public final Number mo5560m() {
        return m36294o().mo5560m();
    }

    @Override // p000.PB0
    /* renamed from: n */
    public final String mo5561n() {
        return m36294o().mo5561n();
    }

    /* renamed from: o */
    public final PB0 m36294o() {
        ArrayList arrayList = this.f61712a;
        int size = arrayList.size();
        if (size == 1) {
            return (PB0) arrayList.get(0);
        }
        throw new IllegalStateException(AbstractC9327Mm1.m4805l(size, "Array must have size 1, but has size "));
    }
}
