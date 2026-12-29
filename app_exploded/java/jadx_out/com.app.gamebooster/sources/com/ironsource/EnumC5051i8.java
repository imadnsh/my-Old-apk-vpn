package com.ironsource;

import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.E12;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.i8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC5051i8 {

    /* renamed from: b */
    public static final a f35245b;

    /* renamed from: c */
    public static final EnumC5051i8 f35246c = new EnumC5051i8("UnknownProvider", 0, 0);

    /* renamed from: d */
    public static final EnumC5051i8 f35247d = new EnumC5051i8("DeliverySonic", 1, 1);

    /* renamed from: e */
    public static final EnumC5051i8 f35248e = new EnumC5051i8("MarketPlaceISX", 2, 3);

    /* renamed from: f */
    private static final /* synthetic */ EnumC5051i8[] f35249f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f35250g;

    /* renamed from: a */
    private final int f35251a;

    /* renamed from: com.ironsource.i8$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC5051i8 m22022a(Integer num) {
            EnumC5051i8 enumC5051i8;
            EnumC5051i8[] values = EnumC5051i8.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC5051i8 = null;
                    break;
                }
                enumC5051i8 = values[i];
                int m22021c = enumC5051i8.m22021c();
                if (num != null && m22021c == num.intValue()) {
                    break;
                }
                i++;
            }
            return enumC5051i8 == null ? EnumC5051i8.f35246c : enumC5051i8;
        }

        private a() {
        }

        /* renamed from: a */
        public final EnumC5051i8 m22023a(String str) {
            AbstractC10379bz0.m10865q(str, "dynamicDemandSourceId");
            List m35612X0 = AbstractC13814x12.m35612X0(str, new String[]{"_"}, 6);
            return m35612X0.size() < 2 ? EnumC5051i8.f35246c : m22022a(E12.m1736w0((String) m35612X0.get(1)));
        }
    }

    static {
        EnumC5051i8[] m22019a = m22019a();
        f35249f = m22019a;
        f35250g = LV1.m4405s(m22019a);
        f35245b = new a(null);
    }

    private EnumC5051i8(String str, int i, int i2) {
        this.f35251a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5051i8[] m22019a() {
        return new EnumC5051i8[]{f35246c, f35247d, f35248e};
    }

    /* renamed from: b */
    public static EnumEntries m22020b() {
        return f35250g;
    }

    public static EnumC5051i8 valueOf(String str) {
        return (EnumC5051i8) Enum.valueOf(EnumC5051i8.class, str);
    }

    public static EnumC5051i8[] values() {
        return (EnumC5051i8[]) f35249f.clone();
    }

    /* renamed from: c */
    public final int m22021c() {
        return this.f35251a;
    }
}
