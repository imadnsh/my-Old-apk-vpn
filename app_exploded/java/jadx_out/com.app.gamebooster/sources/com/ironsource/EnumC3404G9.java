package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.G9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3404G9 {

    /* renamed from: b */
    public static final a f28525b;

    /* renamed from: c */
    public static final EnumC3404G9 f28526c = new EnumC3404G9("APP_ACTIVITY", 0, 0);

    /* renamed from: d */
    public static final EnumC3404G9 f28527d = new EnumC3404G9("DIRECT_INTENT", 1, 1);

    /* renamed from: e */
    private static final /* synthetic */ EnumC3404G9[] f28528e;

    /* renamed from: f */
    private static final /* synthetic */ EnumEntries f28529f;

    /* renamed from: a */
    private final int f28530a;

    /* renamed from: com.ironsource.G9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC3404G9 m18429a(int i) {
            EnumC3404G9 enumC3404G9;
            EnumC3404G9[] values = EnumC3404G9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC3404G9 = null;
                    break;
                }
                enumC3404G9 = values[i2];
                if (enumC3404G9.m18428c() == i) {
                    break;
                }
                i2++;
            }
            return enumC3404G9 == null ? EnumC3404G9.f28526c : enumC3404G9;
        }

        private a() {
        }
    }

    static {
        EnumC3404G9[] m18426a = m18426a();
        f28528e = m18426a;
        f28529f = LV1.m4405s(m18426a);
        f28525b = new a(null);
    }

    private EnumC3404G9(String str, int i, int i2) {
        this.f28530a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3404G9[] m18426a() {
        return new EnumC3404G9[]{f28526c, f28527d};
    }

    /* renamed from: b */
    public static EnumEntries m18427b() {
        return f28529f;
    }

    public static EnumC3404G9 valueOf(String str) {
        return (EnumC3404G9) Enum.valueOf(EnumC3404G9.class, str);
    }

    public static EnumC3404G9[] values() {
        return (EnumC3404G9[]) f28528e.clone();
    }

    /* renamed from: c */
    public final int m18428c() {
        return this.f28530a;
    }
}
