package p000;

import java.util.Map;
import java.util.Set;

/* renamed from: G1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0394G1 {

    /* renamed from: a */
    public transient Set f4728a;

    /* renamed from: b */
    public transient C0329F1 f4729b;

    /* renamed from: c */
    public transient Map f4730c;

    /* renamed from: a */
    public abstract Map mo2475a();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0394G1) {
            return ((C10229b31) this).mo2475a().equals(((C10229b31) ((AbstractC0394G1) obj)).mo2475a());
        }
        return false;
    }

    public final int hashCode() {
        return mo2475a().hashCode();
    }

    public final String toString() {
        return mo2475a().toString();
    }
}
