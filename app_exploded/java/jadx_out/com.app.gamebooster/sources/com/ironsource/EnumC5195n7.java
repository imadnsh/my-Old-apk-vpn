package com.ironsource;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.n7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC5195n7 {

    /* renamed from: b */
    public static final a f36691b;

    /* renamed from: c */
    public static final EnumC5195n7 f36692c = new EnumC5195n7("SendEvent", 0, 0);

    /* renamed from: d */
    public static final EnumC5195n7 f36693d = new EnumC5195n7("NativeController", 1, 1);

    /* renamed from: e */
    private static final /* synthetic */ EnumC5195n7[] f36694e;

    /* renamed from: f */
    private static final /* synthetic */ EnumEntries f36695f;

    /* renamed from: a */
    private final int f36696a;

    /* renamed from: com.ironsource.n7$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC5195n7 m23117a(int i) {
            EnumC5195n7 enumC5195n7;
            EnumC5195n7[] values = EnumC5195n7.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC5195n7 = null;
                    break;
                }
                enumC5195n7 = values[i2];
                if (enumC5195n7.m23116c() == i) {
                    break;
                }
                i2++;
            }
            return enumC5195n7 == null ? EnumC5195n7.f36692c : enumC5195n7;
        }

        private a() {
        }
    }

    static {
        EnumC5195n7[] m23114a = m23114a();
        f36694e = m23114a;
        f36695f = LV1.m4405s(m23114a);
        f36691b = new a(null);
    }

    private EnumC5195n7(String str, int i, int i2) {
        this.f36696a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5195n7[] m23114a() {
        return new EnumC5195n7[]{f36692c, f36693d};
    }

    /* renamed from: b */
    public static EnumEntries m23115b() {
        return f36695f;
    }

    public static EnumC5195n7 valueOf(String str) {
        return (EnumC5195n7) Enum.valueOf(EnumC5195n7.class, str);
    }

    public static EnumC5195n7[] values() {
        return (EnumC5195n7[]) f36694e.clone();
    }

    /* renamed from: c */
    public final int m23116c() {
        return this.f36696a;
    }
}
