package p000;

import java.util.ArrayList;

/* renamed from: Ik */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0576Ik extends AbstractC7913pn {

    /* renamed from: a */
    public final ArrayList f6564a;

    public C0576Ik(ArrayList arrayList) {
        this.f6564a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7913pn)) {
            return false;
        }
        return this.f6564a.equals(((C0576Ik) ((AbstractC7913pn) obj)).f6564a);
    }

    public final int hashCode() {
        return this.f6564a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f6564a + "}";
    }
}
