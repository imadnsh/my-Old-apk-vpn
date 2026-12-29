package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: VT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1421VT implements Executor {

    /* renamed from: a */
    public static final EnumC1421VT f16264a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC1421VT[] f16265b;

    static {
        EnumC1421VT enumC1421VT = new EnumC1421VT("INSTANCE", 0);
        f16264a = enumC1421VT;
        f16265b = new EnumC1421VT[]{enumC1421VT};
    }

    public static EnumC1421VT valueOf(String str) {
        return (EnumC1421VT) Enum.valueOf(EnumC1421VT.class, str);
    }

    public static EnumC1421VT[] values() {
        return (EnumC1421VT[]) f16265b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
