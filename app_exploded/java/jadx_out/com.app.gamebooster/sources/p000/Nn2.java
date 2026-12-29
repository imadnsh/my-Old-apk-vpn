package p000;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Nn2 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f10433f;

    /* renamed from: g */
    public /* synthetic */ Object f10434g;

    /* renamed from: h */
    public final /* synthetic */ View f10435h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nn2(View view, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10435h = view;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Nn2 nn2 = new Nn2(this.f10435h, interfaceC8489yF);
        nn2.f10434g = obj;
        return nn2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Nn2) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3 = EnumC1281TG.f14601a;
        int i = this.f10433f;
        View view = this.f10435h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AbstractC12897rQ1 abstractC12897rQ1 = (AbstractC12897rQ1) this.f10434g;
            this.f10434g = abstractC12897rQ1;
            this.f10433f = 1;
            abstractC12897rQ1.mo33531b(this, view);
            return obj3;
        }
        Object obj4 = Ti2.f14964a;
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj4;
        }
        AbstractC12897rQ1 abstractC12897rQ12 = (AbstractC12897rQ1) this.f10434g;
        AbstractC13426uh0.m34954S(obj);
        if (view instanceof ViewGroup) {
            this.f10434g = null;
            this.f10433f = 2;
            abstractC12897rQ12.getClass();
            Od2 od2 = new Od2(new C6732i1((ViewGroup) view, 10));
            C12734qQ1 c12734qQ1 = (C12734qQ1) abstractC12897rQ12;
            if (od2.f11010b.hasNext()) {
                c12734qQ1.f55516c = od2;
                c12734qQ1.f55514a = 2;
                c12734qQ1.f55517d = this;
                obj2 = obj3;
            } else {
                obj2 = obj4;
            }
            if (obj2 != obj3) {
                obj2 = obj4;
            }
            if (obj2 == obj3) {
                return obj3;
            }
        }
        return obj4;
    }
}
