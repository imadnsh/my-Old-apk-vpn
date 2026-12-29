package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N71 {

    /* renamed from: a */
    public static final SparseArray f9924a;

    /* renamed from: b */
    public static final /* synthetic */ N71[] f9925b;

    /* JADX INFO: Fake field, exist only in values array */
    N71 EF1;

    static {
        N71 n71 = new N71("UNKNOWN_MOBILE_SUBTYPE", 0);
        N71 n712 = new N71("GPRS", 1);
        N71 n713 = new N71("EDGE", 2);
        N71 n714 = new N71("UMTS", 3);
        N71 n715 = new N71("CDMA", 4);
        N71 n716 = new N71("EVDO_0", 5);
        N71 n717 = new N71("EVDO_A", 6);
        N71 n718 = new N71("RTT", 7);
        N71 n719 = new N71("HSDPA", 8);
        N71 n7110 = new N71("HSUPA", 9);
        N71 n7111 = new N71("HSPA", 10);
        N71 n7112 = new N71("IDEN", 11);
        N71 n7113 = new N71("EVDO_B", 12);
        N71 n7114 = new N71("LTE", 13);
        N71 n7115 = new N71("EHRPD", 14);
        N71 n7116 = new N71("HSPAP", 15);
        N71 n7117 = new N71("GSM", 16);
        N71 n7118 = new N71("TD_SCDMA", 17);
        N71 n7119 = new N71("IWLAN", 18);
        N71 n7120 = new N71("LTE_CA", 19);
        f9925b = new N71[]{n71, n712, n713, n714, n715, n716, n717, n718, n719, n7110, n7111, n7112, n7113, n7114, n7115, n7116, n7117, n7118, n7119, n7120, new N71("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f9924a = sparseArray;
        sparseArray.put(0, n71);
        sparseArray.put(1, n712);
        sparseArray.put(2, n713);
        sparseArray.put(3, n714);
        sparseArray.put(4, n715);
        sparseArray.put(5, n716);
        sparseArray.put(6, n717);
        sparseArray.put(7, n718);
        sparseArray.put(8, n719);
        sparseArray.put(9, n7110);
        sparseArray.put(10, n7111);
        sparseArray.put(11, n7112);
        sparseArray.put(12, n7113);
        sparseArray.put(13, n7114);
        sparseArray.put(14, n7115);
        sparseArray.put(15, n7116);
        sparseArray.put(16, n7117);
        sparseArray.put(17, n7118);
        sparseArray.put(18, n7119);
        sparseArray.put(19, n7120);
    }

    public static N71 valueOf(String str) {
        return (N71) Enum.valueOf(N71.class, str);
    }

    public static N71[] values() {
        return (N71[]) f9925b.clone();
    }
}
