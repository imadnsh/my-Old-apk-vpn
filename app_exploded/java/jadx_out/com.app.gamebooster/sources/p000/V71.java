package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class V71 {

    /* renamed from: a */
    public static String f16047a;

    static {
        EnumC12856r81[] enumC12856r81Arr = EnumC12856r81.f55976a;
        f16047a = "Unknown";
    }

    /* renamed from: a */
    public static String m7572a(int i) {
        if (i == 1 || i == 2) {
            EnumC12856r81[] enumC12856r81Arr = EnumC12856r81.f55976a;
            return "2G";
        }
        if (i == 13) {
            EnumC12856r81[] enumC12856r81Arr2 = EnumC12856r81.f55976a;
            return "4G";
        }
        if (i != 15) {
            if (i == 20) {
                EnumC12856r81[] enumC12856r81Arr3 = EnumC12856r81.f55976a;
                return "5G";
            }
            switch (i) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    EnumC12856r81[] enumC12856r81Arr4 = EnumC12856r81.f55976a;
                    return "Unknown";
            }
        }
        EnumC12856r81[] enumC12856r81Arr5 = EnumC12856r81.f55976a;
        return "3G";
    }
}
