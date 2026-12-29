package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.Ff */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC3392Ff {

    /* renamed from: a */
    public static final EnumC3392Ff f28445a = new EnumC3392Ff("FullHistory", 0);

    /* renamed from: b */
    public static final EnumC3392Ff f28446b = new EnumC3392Ff("CurrentlyLoadedAds", 1);

    /* renamed from: c */
    private static final /* synthetic */ EnumC3392Ff[] f28447c;

    /* renamed from: d */
    private static final /* synthetic */ EnumEntries f28448d;

    static {
        EnumC3392Ff[] m18375a = m18375a();
        f28447c = m18375a;
        f28448d = LV1.m4405s(m18375a);
    }

    private EnumC3392Ff(String str, int i) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3392Ff[] m18375a() {
        return new EnumC3392Ff[]{f28445a, f28446b};
    }

    /* renamed from: b */
    public static EnumEntries m18376b() {
        return f28448d;
    }

    public static EnumC3392Ff valueOf(String str) {
        return (EnumC3392Ff) Enum.valueOf(EnumC3392Ff.class, str);
    }

    public static EnumC3392Ff[] values() {
        return (EnumC3392Ff[]) f28447c.clone();
    }
}
