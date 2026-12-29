package p000;

import java.util.Map;

/* renamed from: cL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10438cL1 implements Map.Entry {

    /* renamed from: a */
    public final Object f22429a;

    /* renamed from: b */
    public final Object f22430b;

    /* renamed from: c */
    public C10438cL1 f22431c;

    /* renamed from: d */
    public C10438cL1 f22432d;

    public C10438cL1(Object obj, Object obj2) {
        this.f22429a = obj;
        this.f22430b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10438cL1)) {
            return false;
        }
        C10438cL1 c10438cL1 = (C10438cL1) obj;
        return this.f22429a.equals(c10438cL1.f22429a) && this.f22430b.equals(c10438cL1.f22430b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f22429a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f22430b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f22429a.hashCode() ^ this.f22430b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f22429a + "=" + this.f22430b;
    }
}
