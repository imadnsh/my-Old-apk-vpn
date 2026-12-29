package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Kv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC9237Kv1 {

    /* renamed from: a */
    public static final EnumC9237Kv1 f8278a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC9237Kv1[] f8279b;

    static {
        EnumC9237Kv1 enumC9237Kv1 = new EnumC9237Kv1("DEFAULT", 0);
        f8278a = enumC9237Kv1;
        EnumC9237Kv1 enumC9237Kv12 = new EnumC9237Kv1("UNMETERED_ONLY", 1);
        EnumC9237Kv1 enumC9237Kv13 = new EnumC9237Kv1("UNMETERED_OR_DAILY", 2);
        EnumC9237Kv1 enumC9237Kv14 = new EnumC9237Kv1("FAST_IF_RADIO_AWAKE", 3);
        EnumC9237Kv1 enumC9237Kv15 = new EnumC9237Kv1("NEVER", 4);
        EnumC9237Kv1 enumC9237Kv16 = new EnumC9237Kv1("UNRECOGNIZED", 5);
        f8279b = new EnumC9237Kv1[]{enumC9237Kv1, enumC9237Kv12, enumC9237Kv13, enumC9237Kv14, enumC9237Kv15, enumC9237Kv16};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC9237Kv1);
        sparseArray.put(1, enumC9237Kv12);
        sparseArray.put(2, enumC9237Kv13);
        sparseArray.put(3, enumC9237Kv14);
        sparseArray.put(4, enumC9237Kv15);
        sparseArray.put(-1, enumC9237Kv16);
    }

    public static EnumC9237Kv1 valueOf(String str) {
        return (EnumC9237Kv1) Enum.valueOf(EnumC9237Kv1.class, str);
    }

    public static EnumC9237Kv1[] values() {
        return (EnumC9237Kv1[]) f8279b.clone();
    }
}
