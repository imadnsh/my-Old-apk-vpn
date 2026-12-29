package p000;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function2;

/* renamed from: LB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0751LB extends P32 implements Function2 {

    /* renamed from: f */
    public int f8474f;

    /* renamed from: g */
    public final /* synthetic */ ScrollCaptureCallbackC0947OB f8475g;

    /* renamed from: h */
    public final /* synthetic */ ScrollCaptureSession f8476h;

    /* renamed from: i */
    public final /* synthetic */ Rect f8477i;

    /* renamed from: j */
    public final /* synthetic */ Consumer f8478j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0751LB(ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8475g = scrollCaptureCallbackC0947OB;
        this.f8476h = scrollCaptureSession;
        this.f8477i = rect;
        this.f8478j = consumer;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0751LB(this.f8475g, this.f8476h, this.f8477i, this.f8478j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0751LB) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8474f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            ScrollCaptureSession scrollCaptureSession = this.f8476h;
            Rect rect = this.f8477i;
            C8808Cx0 c8808Cx0 = new C8808Cx0(rect.left, rect.top, rect.right, rect.bottom);
            this.f8474f = 1;
            obj = ScrollCaptureCallbackC0947OB.m5184a(this.f8475g, scrollCaptureSession, c8808Cx0, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        this.f8478j.accept(AbstractC10369bv2.m10773L((C8808Cx0) obj));
        return Ti2.f14964a;
    }
}
