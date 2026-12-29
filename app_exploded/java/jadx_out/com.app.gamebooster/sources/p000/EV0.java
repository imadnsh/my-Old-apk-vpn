package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.ironsource.C3597R5;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EV0 implements Map.Entry, AE0 {

    /* renamed from: a */
    public final GV0 f3433a;

    /* renamed from: b */
    public final int f3434b;

    /* renamed from: c */
    public final int f3435c;

    public EV0(GV0 gv0, int i) {
        AbstractC10379bz0.m10865q(gv0, AdaptyImmutableMapTypeAdapterFactory.MAP);
        this.f3433a = gv0;
        this.f3434b = i;
        this.f3435c = gv0.f5036h;
    }

    /* renamed from: a */
    public final void m1899a() {
        if (this.f3433a.f5036h != this.f3435c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return AbstractC10379bz0.m10859k(entry.getKey(), getKey()) && AbstractC10379bz0.m10859k(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m1899a();
        return this.f3433a.f5029a[this.f3434b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m1899a();
        Object[] objArr = this.f3433a.f5030b;
        AbstractC10379bz0.m10862n(objArr);
        return objArr[this.f3434b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m1899a();
        GV0 gv0 = this.f3433a;
        gv0.m2640c();
        Object[] objArr = gv0.f5030b;
        if (objArr == null) {
            int length = gv0.f5029a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            gv0.f5030b = objArr;
        }
        int i = this.f3434b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append(C3597R5.f29677U);
        sb.append(getValue());
        return sb.toString();
    }
}
