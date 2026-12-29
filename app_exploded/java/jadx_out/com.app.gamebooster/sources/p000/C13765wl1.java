package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.koin.core.error.NoParameterFoundException;

/* renamed from: wl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13765wl1 {

    /* renamed from: a */
    public final List f59941a;

    /* renamed from: b */
    public int f59942b;

    public C13765wl1(int i, ArrayList arrayList) {
        this.f59941a = (i & 1) != 0 ? new ArrayList() : arrayList;
    }

    /* renamed from: a */
    public final Object m35501a(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "clazz");
        List list = this.f59941a;
        if (list.size() > 0) {
            return list.get(0);
        }
        String str = "Can't get injected parameter #0 from " + this + " for type '" + YD0.m8480a(xd0) + '\'';
        AbstractC10379bz0.m10865q(str, "msg");
        throw new NoParameterFoundException(str);
    }

    /* renamed from: b */
    public final Object m35502b(XD0 xd0) {
        Object obj;
        AbstractC10379bz0.m10865q(xd0, "clazz");
        List list = this.f59941a;
        if (list.isEmpty()) {
            return null;
        }
        int i = this.f59942b;
        List list2 = this.f59941a;
        Object obj2 = list2.get(i);
        if (!xd0.mo8166g(obj2)) {
            obj2 = null;
        }
        Object obj3 = obj2 != null ? obj2 : null;
        if (obj3 != null && this.f59942b < Uv2.m7475H(list2)) {
            this.f59942b++;
        }
        if (obj3 != null) {
            return obj3;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (xd0.mo8166g(obj)) {
                break;
            }
        }
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13765wl1) {
            return AbstractC10379bz0.m10859k(this.f59941a, ((C13765wl1) obj).f59941a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f59941a.hashCode() * 31;
    }

    public final String toString() {
        return "DefinitionParameters" + AbstractC8207tz.m34825u1(this.f59941a);
    }
}
