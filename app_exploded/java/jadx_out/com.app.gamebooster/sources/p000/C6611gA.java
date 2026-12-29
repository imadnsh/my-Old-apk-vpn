package p000;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* renamed from: gA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6611gA extends P32 implements Function2 {

    /* renamed from: f */
    public int f45405f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13999y90[] f45406g;

    /* renamed from: h */
    public final /* synthetic */ int f45407h;

    /* renamed from: i */
    public final /* synthetic */ AtomicInteger f45408i;

    /* renamed from: j */
    public final /* synthetic */ C7496jr f45409j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6611gA(InterfaceC13999y90[] interfaceC13999y90Arr, int i, AtomicInteger atomicInteger, C7496jr c7496jr, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45406g = interfaceC13999y90Arr;
        this.f45407h = i;
        this.f45408i = atomicInteger;
        this.f45409j = c7496jr;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C6611gA(this.f45406g, this.f45407h, this.f45408i, this.f45409j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6611gA) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45405f;
        AtomicInteger atomicInteger = this.f45408i;
        C7496jr c7496jr = this.f45409j;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90[] interfaceC13999y90Arr = this.f45406g;
                int i2 = this.f45407h;
                InterfaceC13999y90 interfaceC13999y90 = interfaceC13999y90Arr[i2];
                C6546fA c6546fA = new C6546fA(c7496jr, i2);
                this.f45405f = 1;
                if (interfaceC13999y90.collect(c6546fA, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                c7496jr.m31798h(null);
            }
            return Ti2.f14964a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                c7496jr.m31798h(null);
            }
        }
    }
}
