package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: di1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10656di1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f43544f;

    /* renamed from: g */
    public final /* synthetic */ boolean f43545g;

    /* renamed from: h */
    public final /* synthetic */ V31 f43546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10656di1(boolean z, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43545g = z;
        this.f43546h = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10656di1(this.f43545g, this.f43546h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10656di1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f43544f;
        boolean z = this.f43545g;
        V31 v31 = this.f43546h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            if (((Boolean) v31.getValue()).booleanValue() && !z) {
                this.f43544f = 1;
                if (FB1.m2152Y(300L, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        v31.setValue(Boolean.valueOf(z));
        return Ti2.f14964a;
    }
}
