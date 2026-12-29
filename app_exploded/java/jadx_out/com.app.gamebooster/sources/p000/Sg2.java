package p000;

import com.google.android.gms.stats.CodePackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Sg2 {

    /* renamed from: a */
    public static final Sg2 f14063a;

    /* renamed from: b */
    public static final Sg2 f14064b;

    /* renamed from: c */
    public static final /* synthetic */ Sg2[] f14065c;

    static {
        Sg2 sg2 = new Sg2("SUPERTYPE", 0);
        f14063a = sg2;
        Sg2 sg22 = new Sg2(CodePackage.COMMON, 1);
        f14064b = sg22;
        Sg2[] sg2Arr = {sg2, sg22};
        f14065c = sg2Arr;
        LV1.m4405s(sg2Arr);
    }

    public static Sg2 valueOf(String str) {
        return (Sg2) Enum.valueOf(Sg2.class, str);
    }

    public static Sg2[] values() {
        return (Sg2[]) f14065c.clone();
    }
}
