package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.Pe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3571Pe {

    /* renamed from: b */
    public static final EnumC3571Pe f29592b = new EnumC3571Pe("LEVEL_PLAY_INIT", 0, 0);

    /* renamed from: c */
    public static final EnumC3571Pe f29593c = new EnumC3571Pe("EXTERNAL_MEDIATION_INIT", 1, 1);

    /* renamed from: d */
    private static final /* synthetic */ EnumC3571Pe[] f29594d;

    /* renamed from: e */
    private static final /* synthetic */ EnumEntries f29595e;

    /* renamed from: a */
    private final int f29596a;

    static {
        EnumC3571Pe[] m19359a = m19359a();
        f29594d = m19359a;
        f29595e = LV1.m4405s(m19359a);
    }

    private EnumC3571Pe(String str, int i, int i2) {
        this.f29596a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3571Pe[] m19359a() {
        return new EnumC3571Pe[]{f29592b, f29593c};
    }

    /* renamed from: b */
    public static EnumEntries m19360b() {
        return f29595e;
    }

    public static EnumC3571Pe valueOf(String str) {
        return (EnumC3571Pe) Enum.valueOf(EnumC3571Pe.class, str);
    }

    public static EnumC3571Pe[] values() {
        return (EnumC3571Pe[]) f29594d.clone();
    }

    /* renamed from: c */
    public final int m19361c() {
        return this.f29596a;
    }
}
