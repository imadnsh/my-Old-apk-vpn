package p000;

import java.security.KeyStore;
import java.util.List;

/* renamed from: vM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13541vM1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f59019a;

    /* renamed from: b */
    public final Object f59020b;

    public /* synthetic */ C13541vM1(Object obj, int i) {
        this.f59019a = i;
        this.f59020b = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f59019a) {
            case 0:
                return (InterfaceC10139aZ0) ((C13704wM1) this.f59020b).f59677b.invoke(C14182zI0.f61762a);
            case 1:
                SO1 so1 = (SO1) this.f59020b;
                so1.f13856f = new C11437iV1(so1.m6695j(), so1.m32571b().f46450a);
                so1.f13855e = new C13893xZ1(so1.m6695j(), so1.f13853c);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                so1.f13854d = keyStore;
                return Ti2.f14964a;
            case 2:
                return AbstractC13019s81.m34097g0((Eg2) ((IZ1) this.f59020b).f6466b);
            case 3:
                Og2 m6078f = ((Qg2) this.f59020b).m6078f();
                m6078f.getClass();
                return new Qg2(m6078f);
            case 4:
                N22 n22 = (N22) this.f59020b;
                return n22.m4883i(AbstractC12937rh0.m33930x(n22.f9842b, null, 3));
            case 5:
                return X10.m8101c(W10.f16673y, ((HU1) this.f59020b).toString());
            default:
                return (List) ((Ll2) this.f59020b).f8925m.getValue();
        }
    }
}
