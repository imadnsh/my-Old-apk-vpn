package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import kotlin.jvm.functions.Function1;

/* renamed from: gj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11148gj1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ Context f45791f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11148gj1(Context context, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f45791f = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11148gj1(this.f45791f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11148gj1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Context context = this.f45791f;
        AbstractC10379bz0.m10865q(context, "context");
        Object systemService = context.getSystemService("activity");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem / 1048576;
        if (j < 1) {
            j = 1;
        }
        long j2 = j - (memoryInfo.availMem / 1048576);
        if (j2 < 0) {
            j2 = 0;
        }
        int m29587r = C10987fk0.m29587r((int) ((j2 * 100) / j), 0, 100);
        Debug.getPss();
        Runtime runtime = Runtime.getRuntime();
        runtime.totalMemory();
        runtime.freeMemory();
        runtime.maxMemory();
        return new C13596vj1(null, null, "RAM ", "RAM", AbstractC8323vk.m35198i(m29587r, "%"), null, Integer.valueOf(m29587r >= 75 ? 2131100777 : m29587r >= 50 ? 2131100843 : 2131099882), 35);
    }
}
