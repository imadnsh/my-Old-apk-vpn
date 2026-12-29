package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13878xS0 {

    /* renamed from: b */
    public static final C10381bz2 f60386b;

    /* renamed from: c */
    public static final EnumC13878xS0 f60387c;

    /* renamed from: d */
    public static final EnumC13878xS0 f60388d;

    /* renamed from: e */
    public static final EnumC13878xS0 f60389e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC13878xS0[] f60390f;

    /* renamed from: a */
    public final String f60391a;

    static {
        EnumC13878xS0 enumC13878xS0 = new EnumC13878xS0("Trace", 0, "trace");
        EnumC13878xS0 enumC13878xS02 = new EnumC13878xS0("Timer", 1, "timer");
        EnumC13878xS0 enumC13878xS03 = new EnumC13878xS0("Stacktrace", 2, "stacktrace");
        EnumC13878xS0 enumC13878xS04 = new EnumC13878xS0("Debug", 3, "debug");
        EnumC13878xS0 enumC13878xS05 = new EnumC13878xS0("Info", 4, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH);
        f60387c = enumC13878xS05;
        EnumC13878xS0 enumC13878xS06 = new EnumC13878xS0("Warn", 5, "warn");
        f60388d = enumC13878xS06;
        EnumC13878xS0 enumC13878xS07 = new EnumC13878xS0("Error", 6, "error");
        f60389e = enumC13878xS07;
        EnumC13878xS0[] enumC13878xS0Arr = {enumC13878xS0, enumC13878xS02, enumC13878xS03, enumC13878xS04, enumC13878xS05, enumC13878xS06, enumC13878xS07, new EnumC13878xS0("Fatal", 7, "fatal")};
        f60390f = enumC13878xS0Arr;
        LV1.m4405s(enumC13878xS0Arr);
        f60386b = new C10381bz2(27);
    }

    public EnumC13878xS0(String str, int i, String str2) {
        this.f60391a = str2;
    }

    public static EnumC13878xS0 valueOf(String str) {
        return (EnumC13878xS0) Enum.valueOf(EnumC13878xS0.class, str);
    }

    public static EnumC13878xS0[] values() {
        return (EnumC13878xS0[]) f60390f.clone();
    }
}
