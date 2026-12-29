package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: IB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0541IB extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f6225f;

    /* renamed from: g */
    public int f6226g;

    /* renamed from: h */
    public int f6227h;

    /* renamed from: i */
    public int f6228i;

    /* renamed from: j */
    public /* synthetic */ Object f6229j;

    /* renamed from: k */
    public final /* synthetic */ C0605JB f6230k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0541IB(C0605JB c0605jb, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6230k = c0605jb;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0541IB c0541ib = new C0541IB(this.f6230k, interfaceC8489yF);
        c0541ib.f6229j = obj;
        return c0541ib;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0541IB) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC12897rQ1 abstractC12897rQ1;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        String str2;
        C0605JB c0605jb = this.f6230k;
        E31 e31 = c0605jb.f6947a;
        C12349o31 c12349o31 = c0605jb.f6949c;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i6 = this.f6228i;
        if (i6 == 0) {
            AbstractC13426uh0.m34954S(obj);
            abstractC12897rQ1 = (AbstractC12897rQ1) this.f6229j;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.f6227h;
            i2 = this.f6226g;
            i3 = this.f6225f;
            abstractC12897rQ1 = (AbstractC12897rQ1) this.f6229j;
            AbstractC13426uh0.m34954S(obj);
        }
        if (i3 >= Math.min(c0605jb.f6950d + 10, c12349o31.f53714b)) {
            return Ti2.f14964a;
        }
        int i7 = i3 + 1;
        int m32902c = c12349o31.m32902c(i3);
        switch (m32902c) {
            case 0:
                str = "up";
                break;
            case 1:
                String m35201l = AbstractC8323vk.m35201l(e31.m1773f(i2), "down ");
                i2++;
                str = m35201l;
                break;
            case 2:
                str = "remove " + c12349o31.m32902c(i7) + ' ' + c12349o31.m32902c(i3 + 2);
                i7 = i3 + 3;
                break;
            case 3:
                str = "move " + c12349o31.m32902c(i7) + ' ' + c12349o31.m32902c(i3 + 2) + ' ' + c12349o31.m32902c(i3 + 3);
                i7 = i3 + 4;
                break;
            case 4:
                str = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int m32902c2 = c12349o31.m32902c(i7);
                i5 = i2 + 1;
                str2 = "insertBottomUp " + m32902c2 + ' ' + e31.m1773f(i2);
                int i8 = i4;
                str = str2;
                i7 = i8;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int m32902c3 = c12349o31.m32902c(i7);
                i5 = i2 + 1;
                str2 = "insertTopDown " + m32902c3 + ' ' + e31.m1773f(i2);
                int i82 = i4;
                str = str2;
                i7 = i82;
                i2 = i5;
                break;
            case 7:
                Object m1773f = e31.m1773f(i2);
                AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                Cg2.m1340p(2, m1773f);
                i2 += 2;
                str = "apply " + ((Function2) m1773f);
                break;
            case 8:
                str = "reuse " + c0605jb.f6948b.m1773f(i);
                i++;
                break;
            case 9:
                str = "recompose pending";
                break;
            default:
                str = AbstractC9327Mm1.m4805l(m32902c, "unknown op: ");
                break;
        }
        this.f6229j = abstractC12897rQ1;
        this.f6225f = i7;
        this.f6226g = i2;
        this.f6227h = i;
        this.f6228i = 1;
        abstractC12897rQ1.mo33531b(this, i3 + ": " + str);
        return enumC1281TG;
    }
}
