package p000;

import java.io.Serializable;
import java.util.List;

/* renamed from: Sq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9659Sq1 implements InterfaceC9551Qq1, Serializable {

    /* renamed from: a */
    public final List f14157a;

    public C9659Sq1(List list) {
        this.f14157a = list;
    }

    @Override // p000.InterfaceC9551Qq1
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.f14157a;
            if (i >= list.size()) {
                return true;
            }
            if (!((InterfaceC9551Qq1) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9659Sq1) {
            return this.f14157a.equals(((C9659Sq1) obj).f14157a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14157a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.f14157a) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
