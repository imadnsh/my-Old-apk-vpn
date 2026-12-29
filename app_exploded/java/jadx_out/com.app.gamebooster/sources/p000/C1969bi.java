package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: bi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C1969bi extends C10456cU1 implements Map {

    /* renamed from: d */
    public C1438Vh f21944d;

    /* renamed from: e */
    public C1569Xh f21945e;

    /* renamed from: f */
    public C1702Zh f21946f;

    public C1969bi() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1438Vh c1438Vh = this.f21944d;
        if (c1438Vh != null) {
            return c1438Vh;
        }
        C1438Vh c1438Vh2 = new C1438Vh(this, 0);
        this.f21944d = c1438Vh2;
        return c1438Vh2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1569Xh c1569Xh = this.f21945e;
        if (c1569Xh != null) {
            return c1569Xh;
        }
        C1569Xh c1569Xh2 = new C1569Xh(this);
        this.f21945e = c1569Xh2;
        return c1569Xh2;
    }

    /* renamed from: l */
    public final boolean m10697l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final boolean m10698m(Collection collection) {
        int i = this.f22544c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f22544c;
    }

    /* renamed from: n */
    public final boolean m10699n(Collection collection) {
        int i = this.f22544c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(m11054f(i2))) {
                mo7767h(i2);
            }
        }
        return i != this.f22544c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m11050b(map.size() + this.f22544c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1702Zh c1702Zh = this.f21946f;
        if (c1702Zh != null) {
            return c1702Zh;
        }
        C1702Zh c1702Zh2 = new C1702Zh(this);
        this.f21946f = c1702Zh2;
        return c1702Zh2;
    }
}
