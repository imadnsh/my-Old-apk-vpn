package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.K4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3471K4 {

    /* renamed from: b */
    public static final a f28820b;

    /* renamed from: c */
    public static final EnumC3471K4 f28821c = new EnumC3471K4("IADS", 0, "iads");

    /* renamed from: d */
    public static final EnumC3471K4 f28822d = new EnumC3471K4("UADS", 1, "uads");

    /* renamed from: e */
    public static final EnumC3471K4 f28823e = new EnumC3471K4("SHARED", 2, "shared");

    /* renamed from: f */
    public static final EnumC3471K4 f28824f = new EnumC3471K4("NONE", 3, "none");

    /* renamed from: g */
    private static final /* synthetic */ EnumC3471K4[] f28825g;

    /* renamed from: h */
    private static final /* synthetic */ EnumEntries f28826h;

    /* renamed from: a */
    private final String f28827a;

    /* renamed from: com.ironsource.K4$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC3471K4 m18795a(String str) {
            EnumC3471K4 enumC3471K4;
            EnumC3471K4[] values = EnumC3471K4.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC3471K4 = null;
                    break;
                }
                enumC3471K4 = values[i];
                if (AbstractC10379bz0.m10859k(enumC3471K4.m18794c(), str)) {
                    break;
                }
                i++;
            }
            return enumC3471K4 == null ? EnumC3471K4.f28824f : enumC3471K4;
        }

        private a() {
        }
    }

    static {
        EnumC3471K4[] m18792a = m18792a();
        f28825g = m18792a;
        f28826h = LV1.m4405s(m18792a);
        f28820b = new a(null);
    }

    private EnumC3471K4(String str, int i, String str2) {
        this.f28827a = str2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3471K4[] m18792a() {
        return new EnumC3471K4[]{f28821c, f28822d, f28823e, f28824f};
    }

    /* renamed from: b */
    public static EnumEntries m18793b() {
        return f28826h;
    }

    public static EnumC3471K4 valueOf(String str) {
        return (EnumC3471K4) Enum.valueOf(EnumC3471K4.class, str);
    }

    public static EnumC3471K4[] values() {
        return (EnumC3471K4[]) f28825g.clone();
    }

    /* renamed from: c */
    public final String m18794c() {
        return this.f28827a;
    }

    /* renamed from: a */
    public static final EnumC3471K4 m18791a(String str) {
        return f28820b.m18795a(str);
    }
}
