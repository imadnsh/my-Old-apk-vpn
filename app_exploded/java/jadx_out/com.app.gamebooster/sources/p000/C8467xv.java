package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: xv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8467xv extends AbstractC8398wv {

    /* renamed from: d */
    public final /* synthetic */ int f60740d = 1;

    /* renamed from: e */
    public final Object f60741e;

    public C8467xv(Iterable iterable, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        super(interfaceC0481HG, i, enumC6392cr);
        this.f60741e = iterable;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC8398wv
    /* renamed from: e */
    public Object mo927e(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        switch (this.f60740d) {
            case 0:
                Object invoke = ((P32) this.f60741e).invoke(interfaceC14273zs1, interfaceC8489yF);
                if (invoke != EnumC1281TG.f14601a) {
                    break;
                }
                break;
            default:
                C11427iQ1 c11427iQ1 = new C11427iQ1(interfaceC14273zs1);
                Iterator it = ((Iterable) this.f60741e).iterator();
                while (it.hasNext()) {
                    AbstractC13263th0.m34687G(interfaceC14273zs1, null, null, new C0662Jv((InterfaceC13999y90) it.next(), c11427iQ1, null), 3);
                }
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC8398wv
    /* renamed from: f */
    public AbstractC8398wv mo928f(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        switch (this.f60740d) {
            case 0:
                return new C8467xv((Function2) this.f60741e, interfaceC0481HG, i, enumC6392cr);
            default:
                return new C8467xv((Iterable) this.f60741e, interfaceC0481HG, i, enumC6392cr);
        }
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: h */
    public C13786ws1 mo929h(InterfaceC1218SG interfaceC1218SG) {
        switch (this.f60740d) {
            case 1:
                Function2 c8334vv = new C8334vv(this, null);
                EnumC6392cr enumC6392cr = EnumC6392cr.f42842a;
                EnumC1408VG enumC1408VG = EnumC1408VG.f16167a;
                C13786ws1 c13786ws1 = new C13786ws1(AbstractC0677K8.m4022T(interfaceC1218SG, this.f60015a), AbstractC13426uh0.m34960a(this.f60016b, 4, enumC6392cr));
                c13786ws1.m33463i0(enumC1408VG, c13786ws1, c8334vv);
                return c13786ws1;
            default:
                return super.mo929h(interfaceC1218SG);
        }
    }

    @Override // p000.AbstractC8398wv
    public String toString() {
        switch (this.f60740d) {
            case 0:
                return "block[" + ((P32) this.f60741e) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8467xv(Function2 function2, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        super(interfaceC0481HG, i, enumC6392cr);
        this.f60741e = (P32) function2;
    }
}
