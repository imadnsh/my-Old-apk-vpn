package p000;

import java.util.Map;

/* renamed from: sW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13072sW1 implements Comparable, Map.Entry {

    /* renamed from: a */
    public final Comparable f57043a;

    /* renamed from: b */
    public Object f57044b;

    /* renamed from: c */
    public final /* synthetic */ C12419oW1 f57045c;

    public C13072sW1(C12419oW1 c12419oW1, Comparable comparable, Object obj) {
        this.f57045c = c12419oW1;
        this.f57043a = comparable;
        this.f57044b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f57043a.compareTo(((C13072sW1) obj).f57043a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f57043a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f57044b;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f57043a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f57044b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f57043a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f57044b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f57045c.m33009b();
        Object obj2 = this.f57044b;
        this.f57044b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f57043a);
        String valueOf2 = String.valueOf(this.f57044b);
        return GD0.m2530l(valueOf, "=", new StringBuilder(valueOf2.length() + valueOf.length() + 1), valueOf2);
    }
}
