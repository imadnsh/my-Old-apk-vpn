package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: ma0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12098ma0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f52574f;

    /* renamed from: g */
    public /* synthetic */ Object f52575g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13999y90 f52576h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1926b2 f52577i;

    /* renamed from: j */
    public final /* synthetic */ Object f52578j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12098ma0(InterfaceC13999y90 interfaceC13999y90, S31 s31, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f52576h = interfaceC13999y90;
        this.f52577i = (AbstractC1926b2) s31;
        this.f52578j = obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S31, b2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C12098ma0 c12098ma0 = new C12098ma0(this.f52576h, this.f52577i, this.f52578j, interfaceC8489yF);
        c12098ma0.f52575g = obj;
        return c12098ma0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12098ma0) create((ET1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [A90, S31, b2] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f52574f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            int ordinal = ((ET1) this.f52575g).ordinal();
            ?? r1 = this.f52577i;
            if (ordinal == 0) {
                this.f52574f = 1;
                if (this.f52576h.collect(r1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                C7894pV c7894pV = U51.f15183e;
                Object obj2 = this.f52578j;
                if (obj2 == c7894pV) {
                    r1.mo6631c();
                } else {
                    r1.mo6630b(obj2);
                }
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
