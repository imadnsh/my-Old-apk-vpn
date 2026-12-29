package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: na1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12262na1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f53320f;

    /* renamed from: g */
    public final /* synthetic */ C12754qa1 f53321g;

    /* renamed from: h */
    public final /* synthetic */ C10964fc1 f53322h;

    /* renamed from: i */
    public final /* synthetic */ TE1 f53323i;

    /* renamed from: j */
    public final /* synthetic */ H91 f53324j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12262na1(C12754qa1 c12754qa1, C10964fc1 c10964fc1, TE1 te1, H91 h91, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53321g = c12754qa1;
        this.f53322h = c10964fc1;
        this.f53323i = te1;
        this.f53324j = h91;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12262na1(this.f53321g, this.f53322h, this.f53323i, this.f53324j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12262na1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53320f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C14217zZ1 m4356L = LV1.m4356L(new C12099ma1(this.f53321g, this.f53322h, this.f53323i, this.f53324j, null));
            this.f53320f = 1;
            if (m4356L.mo8850C(this) == enumC1281TG) {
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
