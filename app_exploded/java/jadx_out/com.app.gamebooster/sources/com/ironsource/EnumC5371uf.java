package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.uf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC5371uf {

    /* renamed from: b */
    public static final a f38007b;

    /* renamed from: c */
    public static final EnumC5371uf f38008c = new EnumC5371uf("Off", 0, 0);

    /* renamed from: d */
    public static final EnumC5371uf f38009d = new EnumC5371uf("CurrentlyLoadedAds", 1, 1);

    /* renamed from: e */
    public static final EnumC5371uf f38010e = new EnumC5371uf("CurrentlyLoadedAdsAndFullHistory", 2, 2);

    /* renamed from: f */
    private static final /* synthetic */ EnumC5371uf[] f38011f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f38012g;

    /* renamed from: a */
    private final int f38013a;

    /* renamed from: com.ironsource.uf$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC5371uf m24420a(int i) {
            EnumC5371uf enumC5371uf;
            EnumC5371uf[] values = EnumC5371uf.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC5371uf = null;
                    break;
                }
                enumC5371uf = values[i2];
                if (enumC5371uf.f38013a == i) {
                    break;
                }
                i2++;
            }
            return enumC5371uf == null ? EnumC5371uf.f38009d : enumC5371uf;
        }

        private a() {
        }
    }

    static {
        EnumC5371uf[] m24417a = m24417a();
        f38011f = m24417a;
        f38012g = LV1.m4405s(m24417a);
        f38007b = new a(null);
    }

    private EnumC5371uf(String str, int i, int i2) {
        this.f38013a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5371uf[] m24417a() {
        return new EnumC5371uf[]{f38008c, f38009d, f38010e};
    }

    /* renamed from: b */
    public static EnumEntries m24418b() {
        return f38012g;
    }

    public static EnumC5371uf valueOf(String str) {
        return (EnumC5371uf) Enum.valueOf(EnumC5371uf.class, str);
    }

    public static EnumC5371uf[] values() {
        return (EnumC5371uf[]) f38011f.clone();
    }

    /* renamed from: c */
    public final int m24419c() {
        return this.f38013a;
    }
}
