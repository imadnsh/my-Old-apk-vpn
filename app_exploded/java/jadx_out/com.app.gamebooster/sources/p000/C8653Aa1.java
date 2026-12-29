package p000;

import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: Aa1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8653Aa1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f299f;

    /* renamed from: g */
    public /* synthetic */ Object f300g;

    /* renamed from: h */
    public final /* synthetic */ TE1 f301h;

    /* renamed from: i */
    public final /* synthetic */ JSONObject f302i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8653Aa1(TE1 te1, JSONObject jSONObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f301h = te1;
        this.f302i = jSONObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8653Aa1 c8653Aa1 = new C8653Aa1(this.f301h, this.f302i, interfaceC8489yF);
        c8653Aa1.f300g = obj;
        return c8653Aa1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8653Aa1) create((C11829kt0) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        TE1 te1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f299f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11829kt0 c11829kt0 = (C11829kt0) this.f300g;
            TE1 te12 = this.f301h;
            this.f300g = te12;
            this.f299f = 1;
            obj = c11829kt0.m32089b(this.f302i, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            te1 = te12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            te1 = (TE1) this.f300g;
            AbstractC13426uh0.m34954S(obj);
        }
        te1.f14597a = ((Boolean) obj).booleanValue();
        return Ti2.f14964a;
    }
}
