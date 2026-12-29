package p000;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* renamed from: Vq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9821Vq1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16505f;

    /* renamed from: g */
    public /* synthetic */ Object f16506g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f16507h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9821Vq1(Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16507h = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9821Vq1 c9821Vq1 = new C9821Vq1(this.f16507h, interfaceC8489yF);
        c9821Vq1.f16506g = obj;
        return c9821Vq1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9821Vq1) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16505f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AbstractC10356br1 abstractC10356br1 = (AbstractC10356br1) this.f16506g;
            this.f16505f = 1;
            obj = this.f16507h.invoke(abstractC10356br1, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC10356br1 abstractC10356br12 = (AbstractC10356br1) obj;
        AbstractC10379bz0.m10863o(abstractC10356br12, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) ((I31) abstractC10356br12).f6170b.f7670b).set(true);
        return abstractC10356br12;
    }
}
