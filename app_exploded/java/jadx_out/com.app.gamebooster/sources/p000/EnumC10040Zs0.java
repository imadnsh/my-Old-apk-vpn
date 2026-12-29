package p000;

import com.ironsource.C5126m4;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Zs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC10040Zs0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC10040Zs0[] $VALUES;
    public static final EnumC10040Zs0 BROWSER;
    public static final C1714a Companion;
    public static final EnumC10040Zs0 IN_APP_WEBVIEW;
    public static final EnumC10040Zs0 REPLACE_CONTENT;
    private final String text;

    /* renamed from: Zs0$a */
    public static final class C1714a {
        public /* synthetic */ C1714a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1714a() {
        }
    }

    static {
        EnumC10040Zs0 enumC10040Zs0 = new EnumC10040Zs0("IN_APP_WEBVIEW", 0, C5126m4.i.f35938N);
        IN_APP_WEBVIEW = enumC10040Zs0;
        EnumC10040Zs0 enumC10040Zs02 = new EnumC10040Zs0("BROWSER", 1, "browser");
        BROWSER = enumC10040Zs02;
        EnumC10040Zs0 enumC10040Zs03 = new EnumC10040Zs0("REPLACE_CONTENT", 2, "replacement");
        REPLACE_CONTENT = enumC10040Zs03;
        EnumC10040Zs0[] enumC10040Zs0Arr = {enumC10040Zs0, enumC10040Zs02, enumC10040Zs03};
        $VALUES = enumC10040Zs0Arr;
        $ENTRIES = LV1.m4405s(enumC10040Zs0Arr);
        Companion = new C1714a(null);
    }

    private EnumC10040Zs0(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC10040Zs0 valueOf(String str) {
        return (EnumC10040Zs0) Enum.valueOf(EnumC10040Zs0.class, str);
    }

    public static EnumC10040Zs0[] values() {
        return (EnumC10040Zs0[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.text;
    }
}
