package p000;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: fu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11019fu2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45277f;

    /* renamed from: g */
    public final /* synthetic */ VD1 f45278g;

    /* renamed from: h */
    public final /* synthetic */ View f45279h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11019fu2(VD1 vd1, View view, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45278g = vd1;
        this.f45279h = view;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11019fu2(this.f45278g, this.f45279h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11019fu2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45277f;
        Ti2 ti2 = Ti2.f14964a;
        VD1 vd1 = this.f45278g;
        View view = this.f45279h;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                this.f45277f = 1;
                Object m1052D = C90.m1052D(vd1.f16154v, new QD1(2, null), this);
                if (m1052D != enumC1281TG) {
                    m1052D = ti2;
                }
                if (m1052D == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            if (AbstractC12160mu2.m32552b(view) == vd1) {
                view.setTag(2131361895, null);
            }
            return ti2;
        } finally {
            if (AbstractC12160mu2.m32552b(view) == vd1) {
                view.setTag(2131361895, null);
            }
        }
    }
}
