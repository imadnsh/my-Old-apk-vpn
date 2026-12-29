package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QQ1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f12464f;

    /* renamed from: g */
    public final /* synthetic */ RQ1 f12465g;

    /* renamed from: h */
    public final /* synthetic */ long f12466h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QQ1(RQ1 rq1, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12465g = rq1;
        this.f12466h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new QQ1(this.f12465g, this.f12466h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QQ1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f12464f;
        RQ1 rq1 = this.f12465g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            rq1.getClass();
            long j = C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS - this.f12466h;
            this.f12464f = 1;
            if (FB1.m2152Y(j, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        C11037g02 c11037g02 = (C11037g02) rq1.f13110b;
        Boolean bool = Boolean.FALSE;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool);
        return Ti2.f14964a;
    }
}
