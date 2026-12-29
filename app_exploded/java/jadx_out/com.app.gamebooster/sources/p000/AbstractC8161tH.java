package p000;

import java.util.LinkedHashMap;

/* renamed from: tH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8161tH {

    /* renamed from: a */
    public final LinkedHashMap f57637a = new LinkedHashMap();

    /* renamed from: a */
    public abstract Object mo31836a(InterfaceC8091sH interfaceC8091sH);

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC8161tH) {
            return AbstractC10379bz0.m10859k(this.f57637a, ((AbstractC8161tH) obj).f57637a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f57637a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f57637a + ')';
    }
}
