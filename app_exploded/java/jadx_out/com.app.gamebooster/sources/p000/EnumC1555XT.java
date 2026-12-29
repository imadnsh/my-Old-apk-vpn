package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: XT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1555XT implements Executor {

    /* renamed from: a */
    public static final EnumC1555XT f17686a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC1555XT[] f17687b;

    static {
        EnumC1555XT enumC1555XT = new EnumC1555XT("INSTANCE", 0);
        f17686a = enumC1555XT;
        f17687b = new EnumC1555XT[]{enumC1555XT};
    }

    public static EnumC1555XT valueOf(String str) {
        return (EnumC1555XT) Enum.valueOf(EnumC1555XT.class, str);
    }

    public static EnumC1555XT[] values() {
        return (EnumC1555XT[]) f17687b.clone();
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
