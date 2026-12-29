package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Bj2 extends C10064a22 implements Set {

    /* renamed from: c */
    public final Set f1256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bj2(Set set) {
        super(set);
        AbstractC10379bz0.m10865q(set, "delegate");
        this.f1256c = set;
    }

    @Override // p000.C10064a22, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return ((Collection) this.f19781b).contains((Map.Entry) obj);
    }

    @Override // p000.C10064a22, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1737aD(this.f1256c.iterator());
    }
}
