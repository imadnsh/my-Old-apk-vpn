package p000;

import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: V4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1396V4 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16017f;

    /* renamed from: g */
    public final /* synthetic */ C9568Qz0 f16018g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1396V4(C9568Qz0 c9568Qz0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16018g = c9568Qz0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1396V4(this.f16018g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1396V4) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16017f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f16017f = 1;
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
            c7770nu.m32863t();
            C9568Qz0 c9568Qz0 = this.f16018g;
            C1333U4 c1333u4 = new C1333U4(c7770nu, c9568Qz0, c9568Qz0);
            C11197gz2 c11197gz2 = (C11197gz2) c9568Qz0.f12838b;
            ((CopyOnWriteArrayList) c11197gz2.f45979b).add(c1333u4);
            AppCompatActivity appCompatActivity = (AppCompatActivity) ((WeakReference) c11197gz2.f45980c).get();
            if (appCompatActivity != null) {
                appCompatActivity.runOnUiThread(new RunnableC7579l(8, c1333u4, appCompatActivity));
            }
            c7770nu.m32865v(new C6405d2(2, c9568Qz0, c1333u4));
            if (c7770nu.m32862s() == enumC1281TG) {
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
