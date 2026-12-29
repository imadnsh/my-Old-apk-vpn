package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: nq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7766nq {

    /* renamed from: a */
    public static final EnumC7766nq f53540a;

    /* renamed from: b */
    public static final EnumC7766nq f53541b;

    /* renamed from: c */
    public static final EnumC7766nq f53542c;

    /* renamed from: d */
    public static final EnumC7766nq f53543d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC7766nq[] f53544e;

    static {
        EnumC7766nq enumC7766nq = new EnumC7766nq("Init", 0);
        f53540a = enumC7766nq;
        EnumC7766nq enumC7766nq2 = new EnumC7766nq("Creating", 1);
        f53541b = enumC7766nq2;
        EnumC7766nq enumC7766nq3 = new EnumC7766nq("Success", 2);
        f53542c = enumC7766nq3;
        EnumC7766nq enumC7766nq4 = new EnumC7766nq("Failure", 3);
        f53543d = enumC7766nq4;
        EnumC7766nq[] enumC7766nqArr = {enumC7766nq, enumC7766nq2, enumC7766nq3, enumC7766nq4};
        f53544e = enumC7766nqArr;
        LV1.m4405s(enumC7766nqArr);
    }

    public static EnumC7766nq valueOf(String str) {
        return (EnumC7766nq) Enum.valueOf(EnumC7766nq.class, str);
    }

    public static EnumC7766nq[] values() {
        return (EnumC7766nq[]) f53544e.clone();
    }
}
