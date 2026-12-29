package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: hb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11288hb2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46395f;

    /* renamed from: g */
    public final /* synthetic */ C0335F7 f46396g;

    /* renamed from: h */
    public final /* synthetic */ float f46397h;

    /* renamed from: i */
    public final /* synthetic */ boolean f46398i;

    /* renamed from: j */
    public final /* synthetic */ V31 f46399j;

    /* renamed from: k */
    public final /* synthetic */ V31 f46400k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11288hb2(C0335F7 c0335f7, float f, boolean z, V31 v31, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46396g = c0335f7;
        this.f46397h = f;
        this.f46398i = z;
        this.f46399j = v31;
        this.f46400k = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11288hb2(this.f46396g, this.f46397h, this.f46398i, this.f46399j, this.f46400k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11288hb2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46395f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            float f = AbstractC13573vb2.f59183a;
            V31 v31 = this.f46399j;
            float m34279d = C13089sd1.m34279d(((C13089sd1) v31.getValue()).f57104a);
            float m34280e = C13089sd1.m34280e(((C13089sd1) v31.getValue()).f57104a);
            long j = ((C14125yx0) this.f46400k.getValue()).f61522a;
            this.f46395f = 1;
            if (AbstractC13573vb2.m35167p(this.f46396g, m34279d, m34280e, this.f46397h, this.f46398i, j, this) == enumC1281TG) {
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
