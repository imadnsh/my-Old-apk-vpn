package p000;

import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: yQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14037yQ1 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public Object f61113f;

    /* renamed from: g */
    public Iterator f61114g;

    /* renamed from: h */
    public int f61115h;

    /* renamed from: i */
    public /* synthetic */ Object f61116i;

    /* renamed from: j */
    public final /* synthetic */ Pair f61117j;

    /* renamed from: k */
    public final /* synthetic */ B70 f61118k;

    /* renamed from: l */
    public final /* synthetic */ C0307Eg f61119l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14037yQ1(Pair pair, B70 b70, C0307Eg c0307Eg, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61117j = pair;
        this.f61118k = b70;
        this.f61119l = c0307Eg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C14037yQ1 c14037yQ1 = new C14037yQ1(this.f61117j, this.f61118k, this.f61119l, interfaceC8489yF);
        c14037yQ1.f61116i = obj;
        return c14037yQ1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14037yQ1) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        AbstractC12897rQ1 abstractC12897rQ1 = (AbstractC12897rQ1) this.f61116i;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61115h;
        Object obj2 = this.f61117j;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f61116i = abstractC12897rQ1;
            this.f61115h = 1;
            abstractC12897rQ1.mo33531b(this, obj2);
            return enumC1281TG;
        }
        if (i == 1) {
            AbstractC13426uh0.m34954S(obj);
            it = this.f61118k.iterator();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f61114g;
            obj2 = this.f61113f;
            AbstractC13426uh0.m34954S(obj);
        }
        if (!it.hasNext()) {
            return Ti2.f14964a;
        }
        Object invoke = this.f61119l.invoke(obj2, it.next());
        this.f61116i = abstractC12897rQ1;
        this.f61113f = invoke;
        this.f61114g = it;
        this.f61115h = 2;
        abstractC12897rQ1.mo33531b(this, invoke);
        return enumC1281TG;
    }
}
