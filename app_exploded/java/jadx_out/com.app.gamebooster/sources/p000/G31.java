package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G31 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C9852Wf0 f4754f;

    /* renamed from: g */
    public H31 f4755g;

    /* renamed from: h */
    public long[] f4756h;

    /* renamed from: i */
    public int f4757i;

    /* renamed from: j */
    public int f4758j;

    /* renamed from: k */
    public /* synthetic */ Object f4759k;

    /* renamed from: l */
    public final /* synthetic */ H31 f4760l;

    /* renamed from: m */
    public final /* synthetic */ C9852Wf0 f4761m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G31(H31 h31, C9852Wf0 c9852Wf0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4760l = h31;
        this.f4761m = c9852Wf0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        G31 g31 = new G31(this.f4760l, this.f4761m, interfaceC8489yF);
        g31.f4759k = obj;
        return g31;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((G31) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC12897rQ1 abstractC12897rQ1;
        H31 h31;
        long[] jArr;
        int i;
        C9852Wf0 c9852Wf0;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i2 = this.f4758j;
        if (i2 == 0) {
            AbstractC13426uh0.m34954S(obj);
            abstractC12897rQ1 = (AbstractC12897rQ1) this.f4759k;
            h31 = this.f4760l;
            F31 f31 = h31.f5445b;
            jArr = f31.f3936c;
            i = f31.f3938e;
            c9852Wf0 = this.f4761m;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.f4757i;
            jArr = this.f4756h;
            h31 = this.f4755g;
            c9852Wf0 = this.f4754f;
            abstractC12897rQ1 = (AbstractC12897rQ1) this.f4759k;
            AbstractC13426uh0.m34954S(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return Ti2.f14964a;
        }
        int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
        c9852Wf0.f17093b = i;
        Object obj2 = h31.f5445b.f3935b[i];
        this.f4759k = abstractC12897rQ1;
        this.f4754f = c9852Wf0;
        this.f4755g = h31;
        this.f4756h = jArr;
        this.f4757i = i3;
        this.f4758j = 1;
        abstractC12897rQ1.mo33531b(this, obj2);
        return enumC1281TG;
    }
}
