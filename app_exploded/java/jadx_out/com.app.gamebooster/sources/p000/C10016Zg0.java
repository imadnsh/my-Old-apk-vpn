package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Zg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10016Zg0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f19489f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC10488ch0 f19490g;

    /* renamed from: h */
    public final /* synthetic */ Context f19491h;

    /* renamed from: i */
    public final /* synthetic */ int f19492i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10016Zg0(AbstractC10488ch0 abstractC10488ch0, Context context, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19490g = abstractC10488ch0;
        this.f19491h = context;
        this.f19492i = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10016Zg0(this.f19490g, this.f19491h, this.f19492i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10016Zg0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19489f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AbstractC9260Lg0 mo11123b = this.f19490g.mo11123b();
            this.f19489f = 1;
            if (AbstractC9260Lg0.m4461d(mo11123b, this.f19491h, this.f19492i, this) == enumC1281TG) {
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
