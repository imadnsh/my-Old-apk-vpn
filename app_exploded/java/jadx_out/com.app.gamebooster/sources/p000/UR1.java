package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15445f;

    /* renamed from: g */
    public /* synthetic */ Object f15446g;

    /* renamed from: h */
    public final /* synthetic */ VD1 f15447h;

    /* renamed from: i */
    public final /* synthetic */ C1437Vg f15448i;

    /* renamed from: j */
    public final /* synthetic */ C11037g02 f15449j;

    /* renamed from: k */
    public final /* synthetic */ Context f15450k;

    /* renamed from: l */
    public final /* synthetic */ KG1 f15451l;

    /* renamed from: m */
    public final /* synthetic */ C9413Ob2 f15452m;

    /* renamed from: n */
    public final /* synthetic */ C9251Lb2 f15453n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UR1(VD1 vd1, C1437Vg c1437Vg, C11037g02 c11037g02, Context context, KG1 kg1, C9413Ob2 c9413Ob2, C9251Lb2 c9251Lb2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15447h = vd1;
        this.f15448i = c1437Vg;
        this.f15449j = c11037g02;
        this.f15450k = context;
        this.f15451l = kg1;
        this.f15452m = c9413Ob2;
        this.f15453n = c9251Lb2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UR1 ur1 = new UR1(this.f15447h, this.f15448i, this.f15449j, this.f15450k, this.f15451l, this.f15452m, this.f15453n, interfaceC8489yF);
        ur1.f15446g = obj;
        return ur1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UR1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15445f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f15446g;
            XE1 xe1 = new XE1();
            VD1 vd1 = this.f15447h;
            xe1.f17533a = vd1.f16133a;
            C11037g02 c11037g02 = vd1.f16154v;
            TR1 tr1 = new TR1(this.f15448i, vd1, xe1, this.f15449j, this.f15450k, this.f15451l, this.f15452m, this.f15453n, interfaceC1218SG, null);
            this.f15445f = 1;
            if (C90.m1106s(c11037g02, tr1, this) == enumC1281TG) {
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
