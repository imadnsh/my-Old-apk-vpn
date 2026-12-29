package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.J9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC3458J9 {

    /* renamed from: b */
    public static final a f28763b;

    /* renamed from: c */
    public static final EnumC3458J9 f28764c = new EnumC3458J9("NonBidder", 0, 1);

    /* renamed from: d */
    public static final EnumC3458J9 f28765d = new EnumC3458J9("Bidder", 1, 2);

    /* renamed from: e */
    public static final EnumC3458J9 f28766e = new EnumC3458J9("NotSupported", 2, -1);

    /* renamed from: f */
    private static final /* synthetic */ EnumC3458J9[] f28767f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f28768g;

    /* renamed from: a */
    private final int f28769a;

    /* renamed from: com.ironsource.J9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC3458J9 m18707a(int i) {
            EnumC3458J9 enumC3458J9;
            EnumC3458J9[] values = EnumC3458J9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC3458J9 = null;
                    break;
                }
                enumC3458J9 = values[i2];
                if (enumC3458J9.f28769a == i) {
                    break;
                }
                i2++;
            }
            return enumC3458J9 == null ? EnumC3458J9.f28766e : enumC3458J9;
        }

        private a() {
        }
    }

    static {
        EnumC3458J9[] m18703a = m18703a();
        f28767f = m18703a;
        f28768g = LV1.m4405s(m18703a);
        f28763b = new a(null);
    }

    private EnumC3458J9(String str, int i, int i2) {
        this.f28769a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3458J9[] m18703a() {
        return new EnumC3458J9[]{f28764c, f28765d, f28766e};
    }

    /* renamed from: b */
    public static EnumEntries m18704b() {
        return f28768g;
    }

    public static EnumC3458J9 valueOf(String str) {
        return (EnumC3458J9) Enum.valueOf(EnumC3458J9.class, str);
    }

    public static EnumC3458J9[] values() {
        return (EnumC3458J9[]) f28767f.clone();
    }

    /* renamed from: c */
    public final int m18706c() {
        return this.f28769a;
    }

    /* renamed from: b */
    public final boolean m18705b(EnumC3458J9 enumC3458J9) {
        AbstractC10379bz0.m10865q(enumC3458J9, "instanceType");
        return enumC3458J9.m18706c() == this.f28769a;
    }
}
