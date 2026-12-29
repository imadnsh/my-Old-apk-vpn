package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.fe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC5000fe {

    /* renamed from: b */
    public static final EnumC5000fe f35067b = new EnumC5000fe("CAN_RECOVER", 0, "Can recover");

    /* renamed from: c */
    public static final EnumC5000fe f35068c = new EnumC5000fe("NO_LOADED_ADS", 1, "No loaded ad");

    /* renamed from: d */
    public static final EnumC5000fe f35069d = new EnumC5000fe("MAX_ATTEMPTS_REACHED", 2, "Fail to show");

    /* renamed from: e */
    public static final EnumC5000fe f35070e = new EnumC5000fe("FEATURE_DISABLED", 3, "Recovery feature is disabled");

    /* renamed from: f */
    private static final /* synthetic */ EnumC5000fe[] f35071f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f35072g;

    /* renamed from: a */
    private final String f35073a;

    static {
        EnumC5000fe[] m21745a = m21745a();
        f35071f = m21745a;
        f35072g = LV1.m4405s(m21745a);
    }

    private EnumC5000fe(String str, int i, String str2) {
        this.f35073a = str2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5000fe[] m21745a() {
        return new EnumC5000fe[]{f35067b, f35068c, f35069d, f35070e};
    }

    /* renamed from: b */
    public static EnumEntries m21746b() {
        return f35072g;
    }

    public static EnumC5000fe valueOf(String str) {
        return (EnumC5000fe) Enum.valueOf(EnumC5000fe.class, str);
    }

    public static EnumC5000fe[] values() {
        return (EnumC5000fe[]) f35071f.clone();
    }

    /* renamed from: c */
    public final String m21747c() {
        return this.f35073a;
    }
}
