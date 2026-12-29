package p000;

import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SR1 extends P32 implements Function2 {

    /* renamed from: f */
    public Throwable f13882f;

    /* renamed from: g */
    public int f13883g;

    /* renamed from: h */
    public final /* synthetic */ C0752LC f13884h;

    /* renamed from: i */
    public final /* synthetic */ C1437Vg f13885i;

    /* renamed from: j */
    public final /* synthetic */ Context f13886j;

    /* renamed from: k */
    public final /* synthetic */ VD1 f13887k;

    /* renamed from: l */
    public final /* synthetic */ C9413Ob2 f13888l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SR1(C0752LC c0752lc, C1437Vg c1437Vg, Context context, VD1 vd1, C9413Ob2 c9413Ob2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13884h = c0752lc;
        this.f13885i = c1437Vg;
        this.f13886j = context;
        this.f13887k = vd1;
        this.f13888l = c9413Ob2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new SR1(this.f13884h, this.f13885i, this.f13886j, this.f13887k, this.f13888l, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SR1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f13883g;
        Ti2 ti2 = Ti2.f14964a;
        Context context = this.f13886j;
        C1437Vg c1437Vg = this.f13885i;
        try {
        } catch (CancellationException unused) {
        } catch (Throwable th2) {
            this.f13882f = th2;
            this.f13883g = 2;
            c1437Vg.m7720a(context, th2);
            if (ti2 != enumC1281TG) {
                th = th2;
            }
        }
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0752LC c0752lc = this.f13884h;
            c1437Vg.getClass();
            c0752lc.m4287A(new C8352wB(new C1308Tg(context, c1437Vg), true, -1784282257));
            VD1 vd1 = this.f13887k;
            this.f13883g = 1;
            return vd1.m7615M(this) == enumC1281TG ? enumC1281TG : ti2;
        }
        if (i == 1) {
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        th = this.f13882f;
        AbstractC13426uh0.m34954S(obj);
        AbstractC1676ZI.m8932k(this.f13888l, AbstractC0492HP.m3120b("Error in recomposition coroutine", th));
    }
}
