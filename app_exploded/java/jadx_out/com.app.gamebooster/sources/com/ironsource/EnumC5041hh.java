package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.hh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC5041hh {

    /* renamed from: a */
    public static final EnumC5041hh f35193a = new EnumC5041hh("DEFAULT", 0);

    /* renamed from: b */
    public static final EnumC5041hh f35194b = new EnumC5041hh("BIDDER_SENSITIVE", 1);

    /* renamed from: c */
    private static final /* synthetic */ EnumC5041hh[] f35195c;

    /* renamed from: d */
    private static final /* synthetic */ EnumEntries f35196d;

    static {
        EnumC5041hh[] m21934a = m21934a();
        f35195c = m21934a;
        f35196d = LV1.m4405s(m21934a);
    }

    private EnumC5041hh(String str, int i) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5041hh[] m21934a() {
        return new EnumC5041hh[]{f35193a, f35194b};
    }

    /* renamed from: b */
    public static EnumEntries m21935b() {
        return f35196d;
    }

    public static EnumC5041hh valueOf(String str) {
        return (EnumC5041hh) Enum.valueOf(EnumC5041hh.class, str);
    }

    public static EnumC5041hh[] values() {
        return (EnumC5041hh[]) f35195c.clone();
    }
}
