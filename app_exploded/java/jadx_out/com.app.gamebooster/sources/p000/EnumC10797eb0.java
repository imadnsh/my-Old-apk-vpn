package p000;

import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: eb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC10797eb0 implements InterfaceC10634db0 {

    /* renamed from: a */
    public static final EnumC10797eb0 f44250a;

    /* renamed from: b */
    public static final EnumC10797eb0 f44251b;

    /* renamed from: c */
    public static final EnumC10797eb0 f44252c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC10797eb0[] f44253d;

    static {
        EnumC10797eb0 enumC10797eb0 = new EnumC10797eb0("Active", 0);
        f44250a = enumC10797eb0;
        EnumC10797eb0 enumC10797eb02 = new EnumC10797eb0("ActiveParent", 1);
        f44251b = enumC10797eb02;
        EnumC10797eb0 enumC10797eb03 = new EnumC10797eb0("Captured", 2);
        EnumC10797eb0 enumC10797eb04 = new EnumC10797eb0("Inactive", 3);
        f44252c = enumC10797eb04;
        EnumC10797eb0[] enumC10797eb0Arr = {enumC10797eb0, enumC10797eb02, enumC10797eb03, enumC10797eb04};
        f44253d = enumC10797eb0Arr;
        LV1.m4405s(enumC10797eb0Arr);
    }

    public static EnumC10797eb0 valueOf(String str) {
        return (EnumC10797eb0) Enum.valueOf(EnumC10797eb0.class, str);
    }

    public static EnumC10797eb0[] values() {
        return (EnumC10797eb0[]) f44253d.clone();
    }

    /* renamed from: a */
    public final boolean m29161a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }
}
