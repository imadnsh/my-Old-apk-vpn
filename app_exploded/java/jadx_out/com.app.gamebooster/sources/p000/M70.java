package p000;

import com.adjust.sdk.Constants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum M70 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("unknown"),
    /* JADX INFO: Fake field, exist only in values array */
    NORMAL(Constants.NORMAL),
    MULTIPLY("multiply"),
    /* JADX INFO: Fake field, exist only in values array */
    SCREEN("screen"),
    /* JADX INFO: Fake field, exist only in values array */
    DARKEN("darken"),
    /* JADX INFO: Fake field, exist only in values array */
    LIGHTEN("lighten");


    /* renamed from: c */
    public static final HashMap f9183c = new HashMap();

    /* renamed from: a */
    public final String f9185a;

    static {
        for (M70 m70 : values()) {
            f9183c.put(m70.f9185a, m70);
        }
    }

    M70(String str) {
        this.f9185a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f9185a;
    }
}
