package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.Ye */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC3732Ye {

    /* renamed from: a */
    public static final EnumC3732Ye f30279a = new EnumC3732Ye("NOT_INIT", 0);

    /* renamed from: b */
    public static final EnumC3732Ye f30280b = new EnumC3732Ye("INIT_IN_PROGRESS", 1);

    /* renamed from: c */
    public static final EnumC3732Ye f30281c = new EnumC3732Ye("INIT_FAILED", 2);

    /* renamed from: d */
    public static final EnumC3732Ye f30282d = new EnumC3732Ye("INITIATED", 3);

    /* renamed from: e */
    private static final /* synthetic */ EnumC3732Ye[] f30283e;

    /* renamed from: f */
    private static final /* synthetic */ EnumEntries f30284f;

    static {
        EnumC3732Ye[] m20289a = m20289a();
        f30283e = m20289a;
        f30284f = LV1.m4405s(m20289a);
    }

    private EnumC3732Ye(String str, int i) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3732Ye[] m20289a() {
        return new EnumC3732Ye[]{f30279a, f30280b, f30281c, f30282d};
    }

    /* renamed from: b */
    public static EnumEntries m20290b() {
        return f30284f;
    }

    public static EnumC3732Ye valueOf(String str) {
        return (EnumC3732Ye) Enum.valueOf(EnumC3732Ye.class, str);
    }

    public static EnumC3732Ye[] values() {
        return (EnumC3732Ye[]) f30283e.clone();
    }
}
