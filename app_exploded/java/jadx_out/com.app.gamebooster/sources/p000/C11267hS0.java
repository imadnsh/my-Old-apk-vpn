package p000;

import java.util.Locale;

/* renamed from: hS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11267hS0 {

    /* renamed from: a */
    public static final C11267hS0 f46301a = new C11267hS0();

    private C11267hS0() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static Object m30064a(InterfaceC11322hn0 interfaceC11322hn0, String str, String str2, String str3, String str4, String str5, NS0 ns0) {
        EnumC11756kS0 enumC11756kS0;
        GV0 gv0 = new GV0();
        gv0.put("log.message", str2);
        gv0.put("log.level", str);
        if (str3 != null) {
            gv0.put("exception.type", str3);
        }
        if (str4 != null) {
            gv0.put("exception.message", str4);
        }
        if (str5 != null) {
            gv0.put("exception.stacktrace", str5);
        }
        GV0 m2639b = gv0.m2639b();
        EnumC11756kS0.Companion.getClass();
        AbstractC10379bz0.m10865q(str, "level");
        String upperCase = str.toUpperCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 2251950:
                if (upperCase.equals("INFO")) {
                    enumC11756kS0 = EnumC11756kS0.INFO;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            case 2656902:
                if (upperCase.equals("WARN")) {
                    enumC11756kS0 = EnumC11756kS0.WARN;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            case 64921139:
                if (upperCase.equals("DEBUG")) {
                    enumC11756kS0 = EnumC11756kS0.DEBUG;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            case 66247144:
                if (upperCase.equals("ERROR")) {
                    enumC11756kS0 = EnumC11756kS0.ERROR;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            case 66665700:
                if (upperCase.equals("FATAL")) {
                    enumC11756kS0 = EnumC11756kS0.FATAL;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            case 1069090146:
                if (upperCase.equals("VERBOSE")) {
                    enumC11756kS0 = EnumC11756kS0.TRACE;
                    break;
                }
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
            default:
                enumC11756kS0 = EnumC11756kS0.INFO;
                break;
        }
        Object mo30126a = interfaceC11322hn0.mo30126a(new C11430iS0(enumC11756kS0, str2, m2639b, null, null, 24, null), ns0);
        return mo30126a == EnumC1281TG.f14601a ? mo30126a : Ti2.f14964a;
    }
}
