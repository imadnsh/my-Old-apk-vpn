package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: YC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1602YC extends AbstractC10695dv1 {

    /* renamed from: b */
    public final /* synthetic */ int f18346b = 0;

    /* renamed from: c */
    public final Object f18347c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1602YC(InterfaceC13254te0 interfaceC13254te0) {
        super(interfaceC13254te0);
        U81 u81 = U81.f15242l;
        this.f18347c = u81;
    }

    @Override // p000.AbstractC10695dv1
    /* renamed from: a */
    public final C11021fv1 mo1432a(Object obj) {
        switch (this.f18346b) {
            case 0:
                return new C11021fv1(this, obj, obj == null, null, true);
            default:
                return new C11021fv1(this, obj, obj == null, (InterfaceC10299bX1) this.f18347c, true);
        }
    }

    @Override // p000.AbstractC10695dv1
    /* renamed from: b */
    public El2 mo8473b() {
        switch (this.f18346b) {
            case 0:
                return (C1670ZC) this.f18347c;
            default:
                return super.mo8473b();
        }
    }

    public C1602YC(Function1 function1) {
        super(new C8475y2(16));
        this.f18347c = new C1670ZC(function1);
    }
}
