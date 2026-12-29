package p000;

import com.ironsource.sdk.controller.InterfaceC5312f;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: UT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1358UT implements Executor {

    /* renamed from: a */
    public static final EnumC1358UT f15458a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC1358UT[] f15459b;

    static {
        EnumC1358UT enumC1358UT = new EnumC1358UT("INSTANCE", 0);
        f15458a = enumC1358UT;
        f15459b = new EnumC1358UT[]{enumC1358UT};
    }

    public static EnumC1358UT valueOf(String str) {
        return (EnumC1358UT) Enum.valueOf(EnumC1358UT.class, str);
    }

    public static EnumC1358UT[] values() {
        return (EnumC1358UT[]) f15459b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
