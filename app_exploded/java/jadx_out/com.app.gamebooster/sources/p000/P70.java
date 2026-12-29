package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum P70 {
    OBJECT_BOUNDING_BOX("objectBoundingBox"),
    USER_SPACE_ON_USE("userSpaceOnUse");


    /* renamed from: d */
    public static final HashMap f11351d = new HashMap();

    /* renamed from: a */
    public final String f11353a;

    static {
        for (P70 p70 : values()) {
            f11351d.put(p70.f11353a, p70);
        }
    }

    P70(String str) {
        this.f11353a = str;
    }

    /* renamed from: a */
    public static P70 m5541a(String str) {
        HashMap hashMap = f11351d;
        if (hashMap.containsKey(str)) {
            return (P70) hashMap.get(str);
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown 'Unit' Value: ", str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f11353a;
    }
}
