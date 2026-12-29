package p000;

import androidx.work.CoroutineWorker;
import kotlin.jvm.functions.Function2;

/* renamed from: WG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1477WG extends P32 implements Function2 {

    /* renamed from: f */
    public C10415cB0 f16825f;

    /* renamed from: g */
    public int f16826g;

    /* renamed from: h */
    public final /* synthetic */ C10415cB0 f16827h;

    /* renamed from: i */
    public final /* synthetic */ CoroutineWorker f16828i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1477WG(C10415cB0 c10415cB0, CoroutineWorker coroutineWorker, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16827h = c10415cB0;
        this.f16828i = coroutineWorker;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1477WG(this.f16827h, this.f16828i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1477WG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C10415cB0 c10415cB0;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16826g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C10415cB0 c10415cB02 = this.f16827h;
            this.f16825f = c10415cB02;
            this.f16826g = 1;
            Object foregroundInfo = this.f16828i.getForegroundInfo(this);
            if (foregroundInfo == enumC1281TG) {
                return enumC1281TG;
            }
            c10415cB0 = c10415cB02;
            obj = foregroundInfo;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10415cB0 = this.f16825f;
            AbstractC13426uh0.m34954S(obj);
        }
        c10415cB0.f22305a.m32702h(obj);
        return Ti2.f14964a;
    }
}
