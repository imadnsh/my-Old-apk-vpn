package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.X3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3703X3 {

    /* renamed from: a */
    public static final EnumC3703X3 f30169a = new EnumC3703X3("Pacing", 0);

    /* renamed from: b */
    public static final EnumC3703X3 f30170b = new EnumC3703X3("ShowCount", 1);

    /* renamed from: c */
    public static final EnumC3703X3 f30171c = new EnumC3703X3("Delivery", 2);

    /* renamed from: d */
    private static final /* synthetic */ EnumC3703X3[] f30172d;

    /* renamed from: e */
    private static final /* synthetic */ EnumEntries f30173e;

    static {
        EnumC3703X3[] m20155a = m20155a();
        f30172d = m20155a;
        f30173e = LV1.m4405s(m20155a);
    }

    private EnumC3703X3(String str, int i) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3703X3[] m20155a() {
        return new EnumC3703X3[]{f30169a, f30170b, f30171c};
    }

    /* renamed from: b */
    public static EnumEntries m20156b() {
        return f30173e;
    }

    public static EnumC3703X3 valueOf(String str) {
        return (EnumC3703X3) Enum.valueOf(EnumC3703X3.class, str);
    }

    public static EnumC3703X3[] values() {
        return (EnumC3703X3[]) f30172d.clone();
    }
}
