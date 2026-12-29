package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* renamed from: b31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10229b31 extends AbstractC0394G1 implements Serializable {

    /* renamed from: d */
    public final transient Map f21640d;

    /* renamed from: e */
    public transient int f21641e;

    /* renamed from: f */
    public transient C10066a31 f21642f;

    public C10229b31(Map map) {
        Cg2.m1348t(map.isEmpty());
        this.f21640d = map;
    }

    @Override // p000.AbstractC0394G1
    /* renamed from: a */
    public final Map mo2475a() {
        Map map = this.f4730c;
        if (map != null) {
            return map;
        }
        Map map2 = this.f21640d;
        Map c8141t1 = map2 instanceof NavigableMap ? new C8141t1(this, (NavigableMap) map2) : map2 instanceof SortedMap ? new C8342w1(this, (SortedMap) map2) : new C7998r1(this, map2);
        this.f4730c = c8141t1;
        return c8141t1;
    }

    /* renamed from: b */
    public final void m10539b() {
        Map map = this.f21640d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f21641e = 0;
    }

    /* renamed from: c */
    public final Collection m10540c() {
        return (List) this.f21642f.get();
    }
}
