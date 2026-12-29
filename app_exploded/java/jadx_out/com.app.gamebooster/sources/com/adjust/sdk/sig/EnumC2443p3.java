package com.adjust.sdk.sig;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.adjust.sdk.sig.p3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC2443p3 {

    /* renamed from: c */
    public static final EnumC2443p3 f23031c;

    /* renamed from: d */
    public static final EnumC2443p3 f23032d;

    /* renamed from: e */
    public static final EnumC2443p3 f23033e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC2443p3[] f23034f;

    /* renamed from: g */
    public static final /* synthetic */ C2390f0 f23035g;

    /* renamed from: a */
    public final char f23036a;

    /* renamed from: b */
    public final char f23037b;

    static {
        EnumC2443p3 enumC2443p3 = new EnumC2443p3("OBJ", 0, '{', '}');
        f23031c = enumC2443p3;
        EnumC2443p3 enumC2443p32 = new EnumC2443p3("LIST", 1, '[', ']');
        f23032d = enumC2443p32;
        EnumC2443p3 enumC2443p33 = new EnumC2443p3("MAP", 2, '{', '}');
        f23033e = enumC2443p33;
        EnumC2443p3[] enumC2443p3Arr = {enumC2443p3, enumC2443p32, enumC2443p33, new EnumC2443p3("POLY_OBJ", 3, '[', ']')};
        f23034f = enumC2443p3Arr;
        f23035g = new C2390f0(enumC2443p3Arr);
    }

    public EnumC2443p3(String str, int i, char c, char c2) {
        this.f23036a = c;
        this.f23037b = c2;
    }

    public static EnumC2443p3 valueOf(String str) {
        return (EnumC2443p3) Enum.valueOf(EnumC2443p3.class, str);
    }

    public static EnumC2443p3[] values() {
        return (EnumC2443p3[]) f23034f.clone();
    }
}
