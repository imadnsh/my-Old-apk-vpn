package p000;

import java.util.HashMap;

/* renamed from: u92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum EnumC13349u92 {
    None("none"),
    /* JADX INFO: Fake field, exist only in values array */
    Underline("underline"),
    /* JADX INFO: Fake field, exist only in values array */
    Overline("overline"),
    /* JADX INFO: Fake field, exist only in values array */
    LineThrough("line-through"),
    /* JADX INFO: Fake field, exist only in values array */
    Blink("blink");


    /* renamed from: c */
    public static final HashMap f58221c = new HashMap();

    /* renamed from: a */
    public final String f58223a;

    static {
        for (EnumC13349u92 enumC13349u92 : values()) {
            f58221c.put(enumC13349u92.f58223a, enumC13349u92);
        }
    }

    EnumC13349u92(String str) {
        this.f58223a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f58223a;
    }
}
