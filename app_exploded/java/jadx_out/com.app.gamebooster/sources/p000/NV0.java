package p000;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NV0 implements Map.Entry, InterfaceC13687wE0 {

    /* renamed from: a */
    public final Object f10196a;

    /* renamed from: b */
    public final Object f10197b;

    public NV0(Object obj, Object obj2) {
        this.f10196a = obj;
        this.f10197b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NV0)) {
            return false;
        }
        NV0 nv0 = (NV0) obj;
        return AbstractC10379bz0.m10859k(this.f10196a, nv0.f10196a) && AbstractC10379bz0.m10859k(this.f10197b, nv0.f10197b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10196a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10197b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f10196a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10197b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f10196a + ", value=" + this.f10197b + ')';
    }
}
