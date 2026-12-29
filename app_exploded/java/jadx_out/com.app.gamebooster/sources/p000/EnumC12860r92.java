package p000;

import java.util.HashMap;

/* renamed from: r92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC12860r92 {
    baseline("baseline"),
    /* JADX INFO: Fake field, exist only in values array */
    textBottom("text-bottom"),
    /* JADX INFO: Fake field, exist only in values array */
    alphabetic("alphabetic"),
    /* JADX INFO: Fake field, exist only in values array */
    ideographic("ideographic"),
    /* JADX INFO: Fake field, exist only in values array */
    middle("middle"),
    /* JADX INFO: Fake field, exist only in values array */
    central("central"),
    /* JADX INFO: Fake field, exist only in values array */
    mathematical("mathematical"),
    /* JADX INFO: Fake field, exist only in values array */
    textTop("text-top"),
    /* JADX INFO: Fake field, exist only in values array */
    bottom("bottom"),
    /* JADX INFO: Fake field, exist only in values array */
    center("center"),
    /* JADX INFO: Fake field, exist only in values array */
    top("top"),
    /* JADX INFO: Fake field, exist only in values array */
    textBeforeEdge("text-before-edge"),
    /* JADX INFO: Fake field, exist only in values array */
    textAfterEdge("text-after-edge"),
    /* JADX INFO: Fake field, exist only in values array */
    beforeEdge("before-edge"),
    /* JADX INFO: Fake field, exist only in values array */
    afterEdge("after-edge"),
    /* JADX INFO: Fake field, exist only in values array */
    hanging("hanging");


    /* renamed from: c */
    public static final HashMap f55983c = new HashMap();

    /* renamed from: a */
    public final String f55985a;

    static {
        for (EnumC12860r92 enumC12860r92 : values()) {
            f55983c.put(enumC12860r92.f55985a, enumC12860r92);
        }
    }

    EnumC12860r92(String str) {
        this.f55985a = str;
    }

    /* renamed from: a */
    public static EnumC12860r92 m33771a(String str) {
        HashMap hashMap = f55983c;
        if (hashMap.containsKey(str)) {
            return (EnumC12860r92) hashMap.get(str);
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown String Value: ", str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f55985a;
    }
}
