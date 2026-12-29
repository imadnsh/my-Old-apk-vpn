package p000;

import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y21 {

    /* renamed from: a */
    public final O31 f18216a;

    public /* synthetic */ Y21(O31 o31) {
        this.f18216a = o31;
    }

    /* renamed from: a */
    public static final Object m8381a(O31 o31) {
        Object m5135g = o31.m5135g(null);
        if (m5135g == null) {
            return null;
        }
        if (!(m5135g instanceof E31)) {
            o31.m5139k(null);
            return m5135g;
        }
        E31 e31 = (E31) m5135g;
        if (e31.m1775h()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i = e31.f3112b - 1;
        Object m1773f = e31.m1773f(i);
        e31.m1778k(i);
        AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (e31.m1775h()) {
            o31.m5139k(null);
        }
        if (e31.f3112b == 1) {
            o31.m5141m(null, e31.m1772e());
        }
        return m1773f;
    }

    /* renamed from: b */
    public static final E31 m8382b(O31 o31) {
        if (o31.m5137i()) {
            E31 e31 = AbstractC9793Vc1.f16372b;
            AbstractC10379bz0.m10863o(e31, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
            return e31;
        }
        E31 e312 = new E31();
        Object[] objArr = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof E31) {
                                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                e312.m1769b((E31) obj);
                            } else {
                                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                e312.m1768a(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return e312;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Y21) {
            return AbstractC10379bz0.m10859k(this.f18216a, ((Y21) obj).f18216a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18216a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f18216a + ')';
    }
}
