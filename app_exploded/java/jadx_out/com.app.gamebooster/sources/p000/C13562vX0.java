package p000;

import android.net.Uri;
import kotlin.jvm.functions.Function2;

/* renamed from: vX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13562vX0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f59096f;

    /* renamed from: g */
    public final /* synthetic */ C13725wX0 f59097g;

    /* renamed from: h */
    public final /* synthetic */ Uri f59098h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13562vX0(C13725wX0 c13725wX0, Uri uri, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59097g = c13725wX0;
        this.f59098h = uri;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13562vX0(this.f59097g, this.f59098h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13562vX0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59096f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AX0 ax0 = this.f59097g.f59767a;
            this.f59096f = 1;
            if (ax0.m204i(this.f59098h, this) == enumC1281TG) {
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
