package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C22 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ C22[] $VALUES;
    public static final C22 ANDROID_PUSH;
    public static final C22 CHROME_EXTENSION;
    public static final C22 CHROME_PUSH;
    public static final C0135a Companion;
    public static final C22 EMAIL;
    public static final C22 FIREFOX_PUSH;
    public static final C22 FIREOS_PUSH;
    public static final C22 HUAWEI_PUSH;
    public static final C22 IOS_PUSH;
    public static final C22 MACOS_PUSH;
    public static final C22 SAFARI_PUSH;
    public static final C22 SAFARI_PUSH_LEGACY;
    public static final C22 SMS;
    public static final C22 WINDOWS_PUSH;
    private final String value;

    /* renamed from: C22$a */
    public static final class C0135a {
        public /* synthetic */ C0135a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static C22 m999a(EnumC11971lm0 enumC11971lm0) {
            AbstractC10379bz0.m10865q(enumC11971lm0, "type");
            int i = B22.f789a[enumC11971lm0.ordinal()];
            if (i == 1) {
                return C22.ANDROID_PUSH;
            }
            if (i == 2) {
                return C22.FIREOS_PUSH;
            }
            if (i == 3) {
                return C22.HUAWEI_PUSH;
            }
            throw new NoWhenBranchMatchedException();
        }

        private C0135a() {
        }
    }

    static {
        C22 c22 = new C22("IOS_PUSH", 0, "iOSPush");
        IOS_PUSH = c22;
        C22 c222 = new C22("ANDROID_PUSH", 1, "AndroidPush");
        ANDROID_PUSH = c222;
        C22 c223 = new C22("FIREOS_PUSH", 2, "FireOSPush");
        FIREOS_PUSH = c223;
        C22 c224 = new C22("CHROME_EXTENSION", 3, "ChromeExtensionPush");
        CHROME_EXTENSION = c224;
        C22 c225 = new C22("CHROME_PUSH", 4, "ChromePush");
        CHROME_PUSH = c225;
        C22 c226 = new C22("WINDOWS_PUSH", 5, "WindowsPush");
        WINDOWS_PUSH = c226;
        C22 c227 = new C22("SAFARI_PUSH", 6, "SafariPush");
        SAFARI_PUSH = c227;
        C22 c228 = new C22("SAFARI_PUSH_LEGACY", 7, "SafariLegacyPush");
        SAFARI_PUSH_LEGACY = c228;
        C22 c229 = new C22("FIREFOX_PUSH", 8, "FirefoxPush");
        FIREFOX_PUSH = c229;
        C22 c2210 = new C22("MACOS_PUSH", 9, "macOSPush");
        MACOS_PUSH = c2210;
        C22 c2211 = new C22("EMAIL", 10, "Email");
        EMAIL = c2211;
        C22 c2212 = new C22("HUAWEI_PUSH", 11, "HuaweiPush");
        HUAWEI_PUSH = c2212;
        C22 c2213 = new C22("SMS", 12, "SMS");
        SMS = c2213;
        C22[] c22Arr = {c22, c222, c223, c224, c225, c226, c227, c228, c229, c2210, c2211, c2212, c2213};
        $VALUES = c22Arr;
        $ENTRIES = LV1.m4405s(c22Arr);
        Companion = new C0135a(null);
    }

    private C22(String str, int i, String str2) {
        this.value = str2;
    }

    public static C22 valueOf(String str) {
        return (C22) Enum.valueOf(C22.class, str);
    }

    public static C22[] values() {
        return (C22[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final String m998a() {
        return this.value;
    }
}
