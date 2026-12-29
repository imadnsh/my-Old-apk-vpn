package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O71 {

    /* renamed from: a */
    public static final SparseArray f10677a;

    /* renamed from: b */
    public static final /* synthetic */ O71[] f10678b;

    /* JADX INFO: Fake field, exist only in values array */
    O71 EF1;

    static {
        O71 o71 = new O71("MOBILE", 0);
        O71 o712 = new O71("WIFI", 1);
        O71 o713 = new O71("MOBILE_MMS", 2);
        O71 o714 = new O71("MOBILE_SUPL", 3);
        O71 o715 = new O71("MOBILE_DUN", 4);
        O71 o716 = new O71("MOBILE_HIPRI", 5);
        O71 o717 = new O71("WIMAX", 6);
        O71 o718 = new O71("BLUETOOTH", 7);
        O71 o719 = new O71("DUMMY", 8);
        O71 o7110 = new O71("ETHERNET", 9);
        O71 o7111 = new O71("MOBILE_FOTA", 10);
        O71 o7112 = new O71("MOBILE_IMS", 11);
        O71 o7113 = new O71("MOBILE_CBS", 12);
        O71 o7114 = new O71("WIFI_P2P", 13);
        O71 o7115 = new O71("MOBILE_IA", 14);
        O71 o7116 = new O71("MOBILE_EMERGENCY", 15);
        O71 o7117 = new O71("PROXY", 16);
        O71 o7118 = new O71("VPN", 17);
        O71 o7119 = new O71("NONE", 18);
        f10678b = new O71[]{o71, o712, o713, o714, o715, o716, o717, o718, o719, o7110, o7111, o7112, o7113, o7114, o7115, o7116, o7117, o7118, o7119};
        SparseArray sparseArray = new SparseArray();
        f10677a = sparseArray;
        sparseArray.put(0, o71);
        sparseArray.put(1, o712);
        sparseArray.put(2, o713);
        sparseArray.put(3, o714);
        sparseArray.put(4, o715);
        sparseArray.put(5, o716);
        sparseArray.put(6, o717);
        sparseArray.put(7, o718);
        sparseArray.put(8, o719);
        sparseArray.put(9, o7110);
        sparseArray.put(10, o7111);
        sparseArray.put(11, o7112);
        sparseArray.put(12, o7113);
        sparseArray.put(13, o7114);
        sparseArray.put(14, o7115);
        sparseArray.put(15, o7116);
        sparseArray.put(16, o7117);
        sparseArray.put(17, o7118);
        sparseArray.put(-1, o7119);
    }

    public static O71 valueOf(String str) {
        return (O71) Enum.valueOf(O71.class, str);
    }

    public static O71[] values() {
        return (O71[]) f10678b.clone();
    }
}
