package p000;

import java.io.Serializable;

/* renamed from: JA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0604JA extends AbstractC8883Eg1 implements Serializable {

    /* renamed from: a */
    public final C8579za f6869a;

    public C0604JA(C8579za c8579za) {
        this.f6869a = c8579za;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f6869a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0604JA) {
            return this.f6869a.equals(((C0604JA) obj).f6869a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6869a.hashCode();
    }

    public final String toString() {
        return this.f6869a.toString();
    }
}
