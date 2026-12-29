package p000;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C2013cP implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f22492a;

    /* renamed from: b */
    public final /* synthetic */ Serializable f22493b;

    public /* synthetic */ C2013cP(int i, Serializable serializable) {
        this.f22492a = i;
        this.f22493b = serializable;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        switch (this.f22492a) {
            case 0:
                try {
                    return (InterfaceC12749qY0) ((Class) this.f22493b).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            default:
                return Boolean.valueOf(((AtomicBoolean) this.f22493b).get());
        }
    }
}
