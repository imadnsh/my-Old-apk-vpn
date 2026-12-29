package p000;

import android.app.Activity;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: ya1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14057ya1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f61252f;

    /* renamed from: g */
    public /* synthetic */ Object f61253g;

    /* renamed from: h */
    public final /* synthetic */ TE1 f61254h;

    /* renamed from: i */
    public final /* synthetic */ Activity f61255i;

    /* renamed from: j */
    public final /* synthetic */ JSONObject f61256j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14057ya1(TE1 te1, Activity activity, JSONObject jSONObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61254h = te1;
        this.f61255i = activity;
        this.f61256j = jSONObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C14057ya1 c14057ya1 = new C14057ya1(this.f61254h, this.f61255i, this.f61256j, interfaceC8489yF);
        c14057ya1.f61253g = obj;
        return c14057ya1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14057ya1) create((C11829kt0) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        TE1 te1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61252f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11829kt0 c11829kt0 = (C11829kt0) this.f61253g;
            TE1 te12 = this.f61254h;
            this.f61253g = te12;
            this.f61252f = 1;
            obj = c11829kt0.m32088a(this.f61255i, this.f61256j, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            te1 = te12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            te1 = (TE1) this.f61253g;
            AbstractC13426uh0.m34954S(obj);
        }
        te1.f14597a = ((Boolean) obj).booleanValue();
        return Ti2.f14964a;
    }
}
