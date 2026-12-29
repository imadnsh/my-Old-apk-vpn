package p000;

import java.util.Map;

/* renamed from: rW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12909rW1 implements Map.Entry, Comparable {

    /* renamed from: a */
    public final Comparable f56188a;

    /* renamed from: b */
    public Object f56189b;

    /* renamed from: c */
    public final /* synthetic */ C12254nW1 f56190c;

    public C12909rW1(C12254nW1 c12254nW1, Comparable comparable, Object obj) {
        this.f56190c = c12254nW1;
        this.f56188a = comparable;
        this.f56189b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f56188a.compareTo(((C12909rW1) obj).f56188a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f56188a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f56189b;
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
        return this.f56188a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f56189b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f56188a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f56189b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f56190c.m32743b();
        Object obj2 = this.f56189b;
        this.f56189b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f56188a + "=" + this.f56189b;
    }
}
