package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Wg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1504Wg extends P32 implements Function2 {

    /* renamed from: f */
    public int f17098f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9260Lg0 f17099g;

    /* renamed from: h */
    public final /* synthetic */ Context f17100h;

    /* renamed from: i */
    public final /* synthetic */ C0784Lg f17101i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504Wg(C0784Lg c0784Lg, InterfaceC8489yF interfaceC8489yF, AbstractC9260Lg0 abstractC9260Lg0, Context context) {
        super(2, interfaceC8489yF);
        this.f17099g = abstractC9260Lg0;
        this.f17100h = context;
        this.f17101i = c0784Lg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1504Wg(this.f17101i, interfaceC8489yF, this.f17099g, this.f17100h);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1504Wg) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17098f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f17098f = 1;
        this.f17099g.mo4464c(this.f17100h, this);
        return enumC1281TG;
    }
}
