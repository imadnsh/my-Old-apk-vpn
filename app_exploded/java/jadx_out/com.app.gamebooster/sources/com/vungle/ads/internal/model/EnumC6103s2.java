package com.vungle.ads.internal.model;

import java.util.LinkedHashMap;
import p000.AbstractC11112gW0;

/* renamed from: com.vungle.ads.internal.model.s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC6103s2 {
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_ID(0),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLE_ID(1),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY(2);


    /* renamed from: b */
    public static final LinkedHashMap f42177b;

    /* renamed from: a */
    public final int f42179a;

    static {
        EnumC6103s2[] values = values();
        int m29786e0 = AbstractC11112gW0.m29786e0(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (EnumC6103s2 enumC6103s2 : values) {
            linkedHashMap.put(Integer.valueOf(enumC6103s2.f42179a), enumC6103s2);
        }
        f42177b = linkedHashMap;
    }

    EnumC6103s2(int i) {
        this.f42179a = i;
    }
}
