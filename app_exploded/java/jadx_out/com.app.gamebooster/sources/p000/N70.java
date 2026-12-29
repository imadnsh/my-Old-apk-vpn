package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum N70 {
    /* JADX INFO: Fake field, exist only in values array */
    MATRIX("matrix"),
    /* JADX INFO: Fake field, exist only in values array */
    SATURATE("saturate"),
    /* JADX INFO: Fake field, exist only in values array */
    HUE_ROTATE("hueRotate"),
    /* JADX INFO: Fake field, exist only in values array */
    LUMINANCE_TO_ALPHA("luminanceToAlpha");


    /* renamed from: b */
    public static final HashMap f9921b = new HashMap();

    /* renamed from: a */
    public final String f9923a;

    static {
        for (N70 n70 : values()) {
            f9921b.put(n70.f9923a, n70);
        }
    }

    N70(String str) {
        this.f9923a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f9923a;
    }
}
