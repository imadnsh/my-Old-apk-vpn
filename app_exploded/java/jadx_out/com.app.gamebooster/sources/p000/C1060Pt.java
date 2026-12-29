package p000;

import java.lang.reflect.Method;

/* renamed from: Pt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1060Pt extends AbstractC1130Qt {

    /* renamed from: f */
    public final /* synthetic */ int f11953f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060Pt(Method method, int i) {
        super(method, false, 6);
        this.f11953f = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(method, "method");
                super(method, true, 4);
                break;
            case 2:
                AbstractC10379bz0.m10865q(method, "method");
                super(method, false, 6);
                break;
            default:
                AbstractC10379bz0.m10865q(method, "method");
                break;
        }
    }

    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        switch (this.f11953f) {
            case 0:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                return m6106f(objArr[0], objArr.length <= 1 ? new Object[0] : AbstractC7626li.m32296o0(objArr, 1, objArr.length));
            case 1:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                m6487e(AbstractC7626li.m32304w0(objArr));
                return m6106f(null, objArr.length <= 1 ? new Object[0] : AbstractC7626li.m32296o0(objArr, 1, objArr.length));
            default:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                return m6106f(null, objArr);
        }
    }
}
