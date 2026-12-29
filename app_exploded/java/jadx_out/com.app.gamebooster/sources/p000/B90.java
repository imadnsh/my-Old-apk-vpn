package p000;

import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B90 extends C13215tM1 {

    /* renamed from: e */
    public final /* synthetic */ int f887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B90(InterfaceC0481HG interfaceC0481HG, InterfaceC8489yF interfaceC8489yF, int i) {
        super(interfaceC8489yF, interfaceC0481HG);
        this.f887e = i;
    }

    @Override // p000.C12209nB0
    /* renamed from: x */
    public final boolean mo457x(Throwable th) {
        switch (this.f887e) {
            case 0:
                if (th instanceof ChildCancelledException) {
                    return true;
                }
                return m32634t(th);
            default:
                return false;
        }
    }
}
