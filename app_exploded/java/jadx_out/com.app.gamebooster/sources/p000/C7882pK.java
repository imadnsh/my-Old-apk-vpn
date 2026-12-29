package p000;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: pK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7882pK extends P32 implements Function2 {

    /* renamed from: f */
    public Throwable f54721f;

    /* renamed from: g */
    public int f54722g;

    /* renamed from: h */
    public /* synthetic */ boolean f54723h;

    /* renamed from: i */
    public final /* synthetic */ C0022AK f54724i;

    /* renamed from: j */
    public final /* synthetic */ int f54725j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7882pK(C0022AK c0022ak, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54724i = c0022ak;
        this.f54725j = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7882pK c7882pK = new C7882pK(this.f54724i, this.f54725j, interfaceC8489yF);
        c7882pK.f54723h = ((Boolean) obj).booleanValue();
        return c7882pK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C7882pK) create(bool, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int i;
        boolean z;
        AbstractC10221b02 abstractC10221b02;
        boolean z2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        boolean z3 = this.f54722g;
        C0022AK c0022ak = this.f54724i;
        try {
        } catch (Throwable th2) {
            if (z3 != 0) {
                VU1 m143g = c0022ak.m143g();
                this.f54721f = th2;
                this.f54723h = z3;
                this.f54722g = 2;
                Integer m7631a = m143g.m7631a();
                if (m7631a != enumC1281TG) {
                    z = z3;
                    th = th2;
                    obj = m7631a;
                }
            } else {
                boolean z4 = z3;
                th = th2;
                i = this.f54725j;
                z = z4;
            }
        }
        if (z3 == 0) {
            AbstractC13426uh0.m34954S(obj);
            boolean z5 = this.f54723h;
            this.f54723h = z5;
            this.f54722g = 1;
            obj = C0022AK.m141f(c0022ak, z5, this);
            z3 = z5;
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (z3 != 1) {
                if (z3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.f54723h;
                th = this.f54721f;
                AbstractC13426uh0.m34954S(obj);
                i = ((Number) obj).intValue();
                C10586dD1 c10586dD1 = new C10586dD1(th, i);
                z2 = z;
                abstractC10221b02 = c10586dD1;
                return new Pair(abstractC10221b02, Boolean.valueOf(z2));
            }
            boolean z6 = this.f54723h;
            AbstractC13426uh0.m34954S(obj);
            z3 = z6;
        }
        abstractC10221b02 = (AbstractC10221b02) obj;
        z2 = z3;
        return new Pair(abstractC10221b02, Boolean.valueOf(z2));
    }
}
