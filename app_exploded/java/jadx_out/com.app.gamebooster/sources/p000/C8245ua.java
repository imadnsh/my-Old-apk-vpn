package p000;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function1;

/* renamed from: ua */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8245ua extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f58531i;

    /* renamed from: j */
    public final /* synthetic */ C13943xq1 f58532j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8245ua(C13943xq1 c13943xq1, int i) {
        super(1);
        this.f58531i = i;
        this.f58532j = c13943xq1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f58531i) {
            case 0:
                YI0 mo8550T = ((YI0) obj).mo8550T();
                AbstractC10379bz0.m10862n(mo8550T);
                this.f58532j.m35880h(mo8550T);
                break;
            case 1:
                C9024Gx0 c9024Gx0 = new C9024Gx0(((C9024Gx0) obj).f5379a);
                C13943xq1 c13943xq1 = this.f58532j;
                c13943xq1.m37047setPopupContentSizefhxjrPA(c9024Gx0);
                c13943xq1.m35881i();
                break;
            default:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj;
                C13943xq1 c13943xq12 = this.f58532j;
                Handler handler = c13943xq12.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC13254te0.invoke();
                } else {
                    Handler handler2 = c13943xq12.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC7441j(interfaceC13254te0, 7));
                    }
                }
                break;
        }
        return Ti2.f14964a;
    }
}
