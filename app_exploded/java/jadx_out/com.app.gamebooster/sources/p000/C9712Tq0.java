package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Tq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9712Tq0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15010f;

    /* renamed from: g */
    public /* synthetic */ Object f15011g;

    /* renamed from: h */
    public final /* synthetic */ Context f15012h;

    /* renamed from: i */
    public final /* synthetic */ OR1 f15013i;

    /* renamed from: j */
    public final /* synthetic */ KR1 f15014j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9712Tq0(Context context, OR1 or1, KR1 kr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15012h = context;
        this.f15013i = or1;
        this.f15014j = kr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9712Tq0 c9712Tq0 = new C9712Tq0(this.f15012h, this.f15013i, this.f15014j, interfaceC8489yF);
        c9712Tq0.f15011g = obj;
        return c9712Tq0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9712Tq0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C9604Rq0 c9604Rq0;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15010f;
        Context context = this.f15012h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9604Rq0 c9604Rq02 = new C9604Rq0(new C6539f3(10, (InterfaceC1218SG) this.f15011g, this.f15014j));
            context.registerReceiver(c9604Rq02, C9604Rq0.f13384c);
            try {
                c9604Rq02.m6478a(context);
                OR1 or1 = this.f15013i;
                this.f15011g = c9604Rq02;
                this.f15010f = 1;
                obj = or1.invoke(this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
                c9604Rq0 = c9604Rq02;
            } catch (Throwable th) {
                th = th;
                c9604Rq0 = c9604Rq02;
                context.unregisterReceiver(c9604Rq0);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9604Rq0 = (C9604Rq0) this.f15011g;
            try {
                AbstractC13426uh0.m34954S(obj);
            } catch (Throwable th2) {
                th = th2;
                context.unregisterReceiver(c9604Rq0);
                throw th;
            }
        }
        context.unregisterReceiver(c9604Rq0);
        return obj;
    }
}
