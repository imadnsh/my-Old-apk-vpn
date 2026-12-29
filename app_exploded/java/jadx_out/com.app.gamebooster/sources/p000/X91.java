package p000;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X91 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17485f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9112In0 f17486g;

    /* renamed from: h */
    public final /* synthetic */ Context f17487h;

    /* renamed from: i */
    public final /* synthetic */ Intent f17488i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X91(InterfaceC9112In0 interfaceC9112In0, Context context, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17486g = interfaceC9112In0;
        this.f17487h = context;
        this.f17488i = intent;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new X91(this.f17486g, this.f17487h, this.f17488i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((X91) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17485f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f17485f = 1;
            if (((C10003Za1) this.f17486g).m9011c(this.f17487h, this.f17488i, this) == enumC1281TG) {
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
