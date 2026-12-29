package p000;

import java.util.UUID;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC12625pl2 {

    /* renamed from: a */
    public static final /* synthetic */ EnumC12625pl2[] f55072a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12625pl2 EF0;

    static {
        new UUID(7757371264673321425L, -9172705715073830712L);
        EnumC12625pl2 enumC12625pl2 = new EnumC12625pl2("NAMESPACE_DNS", 0);
        new UUID(7757371268968288721L, -9172705715073830712L);
        EnumC12625pl2 enumC12625pl22 = new EnumC12625pl2("NAMESPACE_URL", 1);
        new UUID(7757371273263256017L, -9172705715073830712L);
        EnumC12625pl2 enumC12625pl23 = new EnumC12625pl2("NAMESPACE_OID", 2);
        new UUID(7757371281853190609L, -9172705715073830712L);
        f55072a = new EnumC12625pl2[]{enumC12625pl2, enumC12625pl22, enumC12625pl23, new EnumC12625pl2("NAMESPACE_X500", 3)};
    }

    public static EnumC12625pl2 valueOf(String str) {
        return (EnumC12625pl2) Enum.valueOf(EnumC12625pl2.class, str);
    }

    public static EnumC12625pl2[] values() {
        return (EnumC12625pl2[]) f55072a.clone();
    }
}
