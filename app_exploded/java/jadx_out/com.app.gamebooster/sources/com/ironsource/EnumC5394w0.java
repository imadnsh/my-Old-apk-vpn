package com.ironsource;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.w0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC5394w0 {

    /* renamed from: a */
    public static final EnumC5394w0 f38111a = new EnumC5394w0("LOAD_REQUEST", 0, 0);

    /* renamed from: b */
    public static final EnumC5394w0 f38112b = new EnumC5394w0("LOAD_SUCCESS", 1, 1);

    /* renamed from: c */
    public static final EnumC5394w0 f38113c = new EnumC5394w0("SHOW_SUCCESS", 2, 2);

    /* renamed from: d */
    public static final EnumC5394w0 f38114d = new EnumC5394w0("SHOW_FAIL", 3, 3);

    /* renamed from: e */
    public static final EnumC5394w0 f38115e = new EnumC5394w0("DESTROYED", 4, 4);

    /* renamed from: f */
    private static final /* synthetic */ EnumC5394w0[] f38116f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f38117g;

    static {
        EnumC5394w0[] m24541a = m24541a();
        f38116f = m24541a;
        f38117g = LV1.m4405s(m24541a);
    }

    private EnumC5394w0(String str, int i, int i2) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5394w0[] m24541a() {
        return new EnumC5394w0[]{f38111a, f38112b, f38113c, f38114d, f38115e};
    }

    /* renamed from: b */
    public static EnumEntries m24542b() {
        return f38117g;
    }

    public static EnumC5394w0 valueOf(String str) {
        return (EnumC5394w0) Enum.valueOf(EnumC5394w0.class, str);
    }

    public static EnumC5394w0[] values() {
        return (EnumC5394w0[]) f38116f.clone();
    }
}
