package p000;

import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: bL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1946bL {

    /* renamed from: a */
    public final LinkedHashMap f21758a = new LinkedHashMap();

    /* renamed from: a */
    public final String m10638a(Long l, Locale locale, boolean z) {
        if (l == null) {
            return null;
        }
        return AbstractC11188gw2.m29915s(l.longValue(), z ? "yMMMMEEEEd" : "yMMMd", locale, this.f21758a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1946bL)) {
            return false;
        }
        ((C1946bL) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return 436998964;
    }
}
