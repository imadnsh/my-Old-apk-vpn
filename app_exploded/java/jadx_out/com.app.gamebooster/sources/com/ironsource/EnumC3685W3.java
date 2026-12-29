package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.W3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3685W3 {

    /* renamed from: c */
    public static final a f30103c;

    /* renamed from: d */
    public static final EnumC3685W3 f30104d = new EnumC3685W3("Day", 0, "d", 86400000);

    /* renamed from: e */
    public static final EnumC3685W3 f30105e = new EnumC3685W3("Hour", 1, "h", 3600000);

    /* renamed from: f */
    public static final EnumC3685W3 f30106f = new EnumC3685W3("Second", 2, "s", 1000);

    /* renamed from: g */
    private static final /* synthetic */ EnumC3685W3[] f30107g;

    /* renamed from: h */
    private static final /* synthetic */ EnumEntries f30108h;

    /* renamed from: a */
    private final String f30109a;

    /* renamed from: b */
    private final long f30110b;

    /* renamed from: com.ironsource.W3$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC3685W3 m20034a(String str) {
            for (EnumC3685W3 enumC3685W3 : EnumC3685W3.values()) {
                if (AbstractC10379bz0.m10859k(enumC3685W3.f30109a, str)) {
                    return enumC3685W3;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
        EnumC3685W3[] m20031a = m20031a();
        f30107g = m20031a;
        f30108h = LV1.m4405s(m20031a);
        f30103c = new a(null);
    }

    private EnumC3685W3(String str, int i, String str2, long j) {
        this.f30109a = str2;
        this.f30110b = j;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3685W3[] m20031a() {
        return new EnumC3685W3[]{f30104d, f30105e, f30106f};
    }

    /* renamed from: b */
    public static EnumEntries m20032b() {
        return f30108h;
    }

    public static EnumC3685W3 valueOf(String str) {
        return (EnumC3685W3) Enum.valueOf(EnumC3685W3.class, str);
    }

    public static EnumC3685W3[] values() {
        return (EnumC3685W3[]) f30107g.clone();
    }

    /* renamed from: a */
    public final long m20033a(Integer num) {
        return (num != null ? num.intValue() : 1) * this.f30110b;
    }

    /* renamed from: a */
    public static /* synthetic */ long m20029a(EnumC3685W3 enumC3685W3, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inMilliseconds");
        }
        if ((i & 1) != 0) {
            num = 1;
        }
        return enumC3685W3.m20033a(num);
    }
}
