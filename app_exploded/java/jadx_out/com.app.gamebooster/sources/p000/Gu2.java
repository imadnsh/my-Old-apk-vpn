package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Gu2 {
    /* renamed from: a */
    public static Integer m2812a(int i) {
        if (i < -120 || i > -24) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: b */
    public static Integer m2813b(int i) {
        if (i < 0 || i > 4) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: c */
    public static boolean m2814c(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }
}
