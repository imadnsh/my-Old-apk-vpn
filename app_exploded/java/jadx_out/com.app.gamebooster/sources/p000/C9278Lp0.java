package p000;

import java.net.UnknownHostException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;

/* renamed from: Lp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9278Lp0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8962f;

    /* renamed from: g */
    public final /* synthetic */ String f8963g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9278Lp0(String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8963g = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9278Lp0(this.f8963g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9278Lp0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        String str = this.f8963g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8962f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                if (AbstractC13814x12.m35599K0(str)) {
                    new UnknownHostException("Cannot resolve empty host");
                    return new C9008Gp0();
                }
                C9224Kp0 c9224Kp0 = new C9224Kp0(str, null);
                this.f8962f = 1;
                obj = C90.m1098l0(1000L, c9224Kp0, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return (AbstractC9170Jp0) obj;
        } catch (SecurityException unused) {
            return new C8900Ep0();
        } catch (UnknownHostException unused2) {
            return new C9008Gp0();
        } catch (TimeoutCancellationException unused3) {
            return new C8954Fp0();
        }
    }
}
