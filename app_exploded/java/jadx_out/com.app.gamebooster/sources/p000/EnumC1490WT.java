package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: WT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1490WT implements Executor {

    /* renamed from: a */
    public static final EnumC1490WT f16950a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC1490WT[] f16951b;

    static {
        EnumC1490WT enumC1490WT = new EnumC1490WT("INSTANCE", 0);
        f16950a = enumC1490WT;
        f16951b = new EnumC1490WT[]{enumC1490WT};
    }

    public static EnumC1490WT valueOf(String str) {
        return (EnumC1490WT) Enum.valueOf(EnumC1490WT.class, str);
    }

    public static EnumC1490WT[] values() {
        return (EnumC1490WT[]) f16951b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
