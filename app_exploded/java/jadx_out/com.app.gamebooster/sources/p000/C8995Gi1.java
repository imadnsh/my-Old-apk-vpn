package p000;

import java.util.ArrayList;

/* renamed from: Gi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8995Gi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final ArrayList f5195a;

    public C8995Gi1(ArrayList arrayList) {
        this.f5195a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8995Gi1) && this.f5195a.equals(((C8995Gi1) obj).f5195a);
    }

    public final int hashCode() {
        return this.f5195a.hashCode();
    }

    public final String toString() {
        return "SetAvailableMonitorTypes(value=" + this.f5195a + ")";
    }
}
