package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;

/* renamed from: Ax1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8701Ax1 {

    /* renamed from: d */
    public static ArrayList f702d;

    /* renamed from: e */
    public static int f703e;

    /* renamed from: f */
    public static C9063Hp1 f704f;

    /* renamed from: g */
    public static C9063Hp1 f705g;

    /* renamed from: h */
    public static C9063Hp1 f706h;

    /* renamed from: i */
    public static C9063Hp1 f707i;

    /* renamed from: a */
    public final int f708a;

    /* renamed from: b */
    public final C9063Hp1 f709b;

    /* renamed from: c */
    public final double f710c;

    public C8701Ax1(int i, C9063Hp1 c9063Hp1, double d) {
        this.f708a = i;
        this.f709b = c9063Hp1;
        this.f710c = d;
    }

    /* renamed from: a */
    public static double m396a(int i) {
        C9063Hp1 c9063Hp1 = f706h;
        double atan2 = Math.atan2(c9063Hp1.f6002b, c9063Hp1.f6001a) * 57.29577951308232d;
        C9063Hp1 c9063Hp12 = f707i;
        double atan22 = Math.atan2(c9063Hp12.f6002b, c9063Hp12.f6001a) * 57.29577951308232d;
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            return atan22;
        }
        if (m4582A != 1) {
            return m4582A != 2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : atan2;
        }
        if (Math.abs(atan2 - atan22) > 180.0d) {
            atan2 += 360.0d;
        }
        return (atan2 + atan22) / 2.0d;
    }

    /* renamed from: b */
    public static boolean m397b(C9063Hp1 c9063Hp1) {
        return c9063Hp1.f6001a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && c9063Hp1.f6002b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: c */
    public static C9063Hp1 m398c(C9063Hp1 c9063Hp1, C9063Hp1 c9063Hp12) {
        return new C9063Hp1(c9063Hp12.f6001a - c9063Hp1.f6001a, c9063Hp12.f6002b - c9063Hp1.f6002b);
    }
}
