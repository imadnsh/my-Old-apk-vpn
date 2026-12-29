package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum O70 {
    /* JADX INFO: Fake field, exist only in values array */
    OVER("over"),
    /* JADX INFO: Fake field, exist only in values array */
    IN("in"),
    /* JADX INFO: Fake field, exist only in values array */
    OUT("out"),
    /* JADX INFO: Fake field, exist only in values array */
    ATOP("atop"),
    /* JADX INFO: Fake field, exist only in values array */
    XOR("xor"),
    ARITHMETIC("arithmetic");


    /* renamed from: c */
    public static final HashMap f10674c = new HashMap();

    /* renamed from: a */
    public final String f10676a;

    static {
        for (O70 o70 : values()) {
            f10674c.put(o70.f10676a, o70);
        }
    }

    O70(String str) {
        this.f10676a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f10676a;
    }
}
