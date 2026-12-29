package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum L70 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("unknown"),
    /* JADX INFO: Fake field, exist only in values array */
    DUPLICATE("duplicate"),
    /* JADX INFO: Fake field, exist only in values array */
    WRAP("wrap"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("none");


    /* renamed from: b */
    public static final HashMap f8441b = new HashMap();

    /* renamed from: a */
    public final String f8443a;

    static {
        for (L70 l70 : values()) {
            f8441b.put(l70.f8443a, l70);
        }
    }

    L70(String str) {
        this.f8443a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8443a;
    }
}
