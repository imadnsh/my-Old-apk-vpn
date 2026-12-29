package p000;

import androidx.work.CoroutineWorker;
import kotlin.jvm.functions.Function2;

/* renamed from: XG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1542XG extends P32 implements Function2 {

    /* renamed from: f */
    public int f17540f;

    /* renamed from: g */
    public final /* synthetic */ CoroutineWorker f17541g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1542XG(CoroutineWorker coroutineWorker, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17541g = coroutineWorker;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1542XG(this.f17541g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1542XG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17540f;
        CoroutineWorker coroutineWorker = this.f17541g;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                this.f17540f = 1;
                obj = coroutineWorker.doWork(this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            coroutineWorker.getFuture().m32702h((AP0) obj);
        } catch (Throwable th) {
            coroutineWorker.getFuture().m32703i(th);
        }
        return Ti2.f14964a;
    }
}
