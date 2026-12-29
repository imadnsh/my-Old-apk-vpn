package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GY1 implements Iterable {

    /* renamed from: a */
    public final /* synthetic */ String f5066a;

    /* renamed from: b */
    public final /* synthetic */ C1253Sp f5067b;

    public GY1(C1253Sp c1253Sp, String str) {
        this.f5067b = c1253Sp;
        this.f5066a = str;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1253Sp c1253Sp = this.f5067b;
        return ((C13316ty2) c1253Sp.f14144e).m34780f(c1253Sp, this.f5066a);
    }

    public final String toString() {
        C12538pB0 c12538pB0 = new C12538pB0(", ", 0);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        c12538pB0.m33169a(sb, iterator());
        sb.append(']');
        return sb.toString();
    }
}
