package com.ironsource;

import com.ironsource.InterfaceC3473K6;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC5207o0 {

    /* renamed from: b */
    public static final a f36795b;

    /* renamed from: c */
    public static final EnumC5207o0 f36796c = new EnumC5207o0("PUBLISHER_LOAD", 0, 1);

    /* renamed from: d */
    public static final EnumC5207o0 f36797d = new EnumC5207o0("INTERNAL_LOAD_AFTER_SHOW", 1, 2);

    /* renamed from: e */
    public static final EnumC5207o0 f36798e = new EnumC5207o0("INTERNAL_LOAD_AFTER_LOAD", 2, 3);

    /* renamed from: f */
    private static final /* synthetic */ EnumC5207o0[] f36799f;

    /* renamed from: g */
    private static final /* synthetic */ EnumEntries f36800g;

    /* renamed from: a */
    private final int f36801a;

    /* renamed from: com.ironsource.o0$a */
    public static final class a {

        /* renamed from: com.ironsource.o0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C8636a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f36802a;

            static {
                int[] iArr = new int[InterfaceC3473K6.c.values().length];
                try {
                    iArr[InterfaceC3473K6.c.f28831b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InterfaceC3473K6.c.f28832c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InterfaceC3473K6.c.f28833d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f36802a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC5207o0 m23192a(boolean z, InterfaceC3473K6.c cVar) {
            int i;
            AbstractC10379bz0.m10865q(cVar, "loadingStrategy");
            if (!z && (i = C8636a.f36802a[cVar.ordinal()]) != 1) {
                if (i == 2) {
                    return EnumC5207o0.f36797d;
                }
                if (i == 3) {
                    return EnumC5207o0.f36798e;
                }
                throw new NoWhenBranchMatchedException();
            }
            return EnumC5207o0.f36796c;
        }

        private a() {
        }
    }

    static {
        EnumC5207o0[] m23189a = m23189a();
        f36799f = m23189a;
        f36800g = LV1.m4405s(m23189a);
        f36795b = new a(null);
    }

    private EnumC5207o0(String str, int i, int i2) {
        this.f36801a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5207o0[] m23189a() {
        return new EnumC5207o0[]{f36796c, f36797d, f36798e};
    }

    /* renamed from: b */
    public static EnumEntries m23190b() {
        return f36800g;
    }

    public static EnumC5207o0 valueOf(String str) {
        return (EnumC5207o0) Enum.valueOf(EnumC5207o0.class, str);
    }

    public static EnumC5207o0[] values() {
        return (EnumC5207o0[]) f36799f.clone();
    }

    /* renamed from: c */
    public final int m23191c() {
        return this.f36801a;
    }
}
