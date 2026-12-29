package p000;

import android.content.Context;
import androidx.glance.session.SessionWorker;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f11575f;

    /* renamed from: g */
    public /* synthetic */ Object f11576g;

    /* renamed from: h */
    public final /* synthetic */ SessionWorker f11577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PR1(SessionWorker sessionWorker, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11577h = sessionWorker;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PR1 pr1 = new PR1(this.f11577h, interfaceC8489yF);
        pr1.f11576g = obj;
        return pr1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PR1) create((C9413Ob2) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11575f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C9413Ob2 c9413Ob2 = (C9413Ob2) this.f11576g;
        SessionWorker sessionWorker = this.f11577h;
        Context applicationContext = sessionWorker.getApplicationContext();
        KR1 kr1 = new KR1(null, c9413Ob2, sessionWorker);
        OR1 or1 = new OR1(null, c9413Ob2, sessionWorker);
        this.f11575f = 1;
        Object m8934m = AbstractC1676ZI.m8934m(new C9712Tq0(applicationContext, or1, kr1, null), this);
        return m8934m == enumC1281TG ? enumC1281TG : m8934m;
    }
}
