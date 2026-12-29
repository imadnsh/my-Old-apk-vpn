package p000;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: Zg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1701Zg extends P32 implements Function2 {

    /* renamed from: f */
    public int f19484f;

    /* renamed from: g */
    public /* synthetic */ Object f19485g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC9260Lg0 f19486h;

    /* renamed from: i */
    public final /* synthetic */ Context f19487i;

    /* renamed from: j */
    public final /* synthetic */ C0784Lg f19488j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1701Zg(C0784Lg c0784Lg, InterfaceC8489yF interfaceC8489yF, AbstractC9260Lg0 abstractC9260Lg0, Context context) {
        super(2, interfaceC8489yF);
        this.f19486h = abstractC9260Lg0;
        this.f19487i = context;
        this.f19488j = c0784Lg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1701Zg c1701Zg = new C1701Zg(this.f19488j, interfaceC8489yF, this.f19486h, this.f19487i);
        c1701Zg.f19485g = obj;
        return c1701Zg;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1701Zg) create((InterfaceC14273zs1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19484f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1635Yg c1635Yg = new C1635Yg(new AtomicReference(null), (InterfaceC14273zs1) this.f19485g);
            C1504Wg c1504Wg = new C1504Wg(this.f19488j, null, this.f19486h, this.f19487i);
            this.f19484f = 1;
            if (AbstractC13263th0.m34711c0(c1635Yg, c1504Wg, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
