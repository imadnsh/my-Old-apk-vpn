package p000;

import java.lang.reflect.Field;

/* renamed from: Dt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0256Dt extends AbstractC0456Gt implements InterfaceC1380Up {

    /* renamed from: e */
    public final Object f2978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0256Dt(Field field, Object obj) {
        super(field, false);
        AbstractC10379bz0.m10865q(field, "field");
        this.f2978e = obj;
    }

    @Override // p000.AbstractC0456Gt, p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        mo2436d(objArr);
        return ((Field) this.f13420a).get(this.f2978e);
    }
}
