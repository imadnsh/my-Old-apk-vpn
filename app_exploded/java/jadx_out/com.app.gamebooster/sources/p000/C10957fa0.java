package p000;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* renamed from: fa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10957fa0 implements A90 {

    /* renamed from: a */
    public final /* synthetic */ int f45052a;

    /* renamed from: b */
    public final /* synthetic */ YE1 f45053b;

    public /* synthetic */ C10957fa0(YE1 ye1, int i) {
        this.f45052a = i;
        this.f45053b = ye1;
    }

    @Override // p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        switch (this.f45052a) {
            case 0:
                this.f45053b.f18428a = obj;
                throw new AbortFlowException(this);
            case 1:
                this.f45053b.f18428a = obj;
                throw new AbortFlowException(this);
            default:
                YE1 ye1 = this.f45053b;
                if (ye1.f18428a != Y51.f18240g) {
                    throw new IllegalArgumentException("Flow has more than one element");
                }
                ye1.f18428a = obj;
                return Ti2.f14964a;
        }
    }
}
