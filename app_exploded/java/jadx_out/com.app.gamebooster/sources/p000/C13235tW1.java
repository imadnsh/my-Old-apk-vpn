package p000;

import java.util.Map;

/* renamed from: tW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13235tW1 implements Map.Entry, Comparable {

    /* renamed from: a */
    public final Comparable f57793a;

    /* renamed from: b */
    public Object f57794b;

    /* renamed from: c */
    public final /* synthetic */ C12583pW1 f57795c;

    public C13235tW1(C12583pW1 c12583pW1, Comparable comparable, Object obj) {
        this.f57795c = c12583pW1;
        this.f57793a = comparable;
        this.f57794b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f57793a.compareTo(((C13235tW1) obj).f57793a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f57793a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f57794b;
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
        return this.f57793a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f57794b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f57793a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f57794b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f57795c.m33250b();
        Object obj2 = this.f57794b;
        this.f57794b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f57793a + "=" + this.f57794b;
    }
}
