package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.Df */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC3356Df {

    /* renamed from: b */
    public static final EnumC3356Df f28311b = new EnumC3356Df("LoadSuccess", 0, 0);

    /* renamed from: c */
    public static final EnumC3356Df f28312c = new EnumC3356Df("ShowSuccess", 1, 1);

    /* renamed from: d */
    public static final EnumC3356Df f28313d = new EnumC3356Df("ShowFailed", 2, 2);

    /* renamed from: e */
    public static final EnumC3356Df f28314e = new EnumC3356Df("Destroyed", 3, 3);

    /* renamed from: f */
    public static final EnumC3356Df f28315f = new EnumC3356Df("LoadRequest", 4, -1);

    /* renamed from: g */
    private static final /* synthetic */ EnumC3356Df[] f28316g;

    /* renamed from: h */
    private static final /* synthetic */ EnumEntries f28317h;

    /* renamed from: a */
    private final int f28318a;

    static {
        EnumC3356Df[] m18160a = m18160a();
        f28316g = m18160a;
        f28317h = LV1.m4405s(m18160a);
    }

    private EnumC3356Df(String str, int i, int i2) {
        this.f28318a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3356Df[] m18160a() {
        return new EnumC3356Df[]{f28311b, f28312c, f28313d, f28314e, f28315f};
    }

    /* renamed from: c */
    public static EnumEntries m18161c() {
        return f28317h;
    }

    public static EnumC3356Df valueOf(String str) {
        return (EnumC3356Df) Enum.valueOf(EnumC3356Df.class, str);
    }

    public static EnumC3356Df[] values() {
        return (EnumC3356Df[]) f28316g.clone();
    }

    /* renamed from: b */
    public final int m18162b() {
        return this.f28318a;
    }
}
