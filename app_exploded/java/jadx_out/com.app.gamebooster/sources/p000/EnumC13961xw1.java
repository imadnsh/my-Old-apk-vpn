package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC13961xw1 {

    /* renamed from: a */
    public static final EnumC13961xw1 f60817a;

    /* renamed from: b */
    public static final EnumC13961xw1 f60818b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13961xw1[] f60819c;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC13961xw1 EF0;

    static {
        EnumC13961xw1 enumC13961xw1 = new EnumC13961xw1("DEFAULT", 0);
        EnumC13961xw1 enumC13961xw12 = new EnumC13961xw1("IMAGE", 1);
        f60817a = enumC13961xw12;
        EnumC13961xw1 enumC13961xw13 = new EnumC13961xw1("VIDEO", 2);
        f60818b = enumC13961xw13;
        f60819c = new EnumC13961xw1[]{enumC13961xw1, enumC13961xw12, enumC13961xw13};
    }

    public static EnumC13961xw1 valueOf(String str) {
        return (EnumC13961xw1) Enum.valueOf(EnumC13961xw1.class, str);
    }

    public static EnumC13961xw1[] values() {
        return (EnumC13961xw1[]) f60819c.clone();
    }
}
