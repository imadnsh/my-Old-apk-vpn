package p000;

import android.util.Log;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.Utils;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Cq2 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f2238f;

    /* renamed from: g */
    public final /* synthetic */ AtomicReference f2239g;

    /* renamed from: h */
    public final /* synthetic */ Nq2 f2240h;

    /* renamed from: i */
    public final /* synthetic */ C12148mq2 f2241i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cq2(AtomicReference atomicReference, Nq2 nq2, C12148mq2 c12148mq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2239g = atomicReference;
        this.f2240h = nq2;
        this.f2241i = c12148mq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Cq2 cq2 = new Cq2(this.f2239g, this.f2240h, this.f2241i, interfaceC8489yF);
        cq2.f2238f = obj;
        return cq2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Cq2 cq2 = (Cq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        cq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f2238f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Log.i("Softrouter service", "app started");
        Nq2 nq2 = this.f2240h;
        InterfaceC12311nq2 interfaceC12311nq2 = nq2.f10469a;
        C12148mq2 c12148mq2 = this.f2241i;
        try {
            P61 p61 = nq2.f10470b;
            boolean z = c12148mq2.f52781k;
            InterfaceC12348o30 interfaceC12348o30 = p61.f11345a;
            Utils.setLauncherRulesEnabled(z);
            AbstractC13426uh0.m34977v(interfaceC1218SG.getCoroutineContext());
            int m16023b = ((SoftrouterService) interfaceC12311nq2).m16023b(c12148mq2);
            AbstractC13426uh0.m34977v(interfaceC1218SG.getCoroutineContext());
            ((SoftrouterService) interfaceC12311nq2).f26615g.f45235e.mo30060l(Wp2.f17211a);
            m34972o = new Integer(((SoftrouterService) interfaceC12311nq2).m16024c(m16023b, c12148mq2));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        this.f2239g.set(new C11574jI1(m34972o));
        try {
            ((SoftrouterService) interfaceC12311nq2).f26615g.f45235e.mo30060l(Xp2.f18006a);
        } catch (Throwable th2) {
            AbstractC13426uh0.m34972o(th2);
        }
        return Ti2.f14964a;
    }
}
