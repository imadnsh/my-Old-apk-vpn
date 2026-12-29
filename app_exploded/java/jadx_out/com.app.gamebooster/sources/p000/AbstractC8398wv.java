package p000;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: wv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8398wv implements InterfaceC12276nf0 {

    /* renamed from: a */
    public final InterfaceC0481HG f60015a;

    /* renamed from: b */
    public final int f60016b;

    /* renamed from: c */
    public final EnumC6392cr f60017c;

    public AbstractC8398wv(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        this.f60015a = interfaceC0481HG;
        this.f60016b = i;
        this.f60017c = enumC6392cr;
    }

    @Override // p000.InterfaceC12276nf0
    /* renamed from: a */
    public final InterfaceC13999y90 mo29679a(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        InterfaceC0481HG interfaceC0481HG2 = this.f60015a;
        InterfaceC0481HG plus = interfaceC0481HG.plus(interfaceC0481HG2);
        EnumC6392cr enumC6392cr2 = EnumC6392cr.f42842a;
        EnumC6392cr enumC6392cr3 = this.f60017c;
        int i2 = this.f60016b;
        if (enumC6392cr == enumC6392cr2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            enumC6392cr = enumC6392cr3;
        }
        return (AbstractC10379bz0.m10859k(plus, interfaceC0481HG2) && i == i2 && enumC6392cr == enumC6392cr3) ? this : mo928f(plus, i, enumC6392cr);
    }

    @Override // p000.InterfaceC13999y90
    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        Object m8934m = AbstractC1676ZI.m8934m(new C8267uv(a90, this, null), interfaceC8489yF);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }

    /* renamed from: d */
    public String mo926d() {
        return null;
    }

    /* renamed from: e */
    public abstract Object mo927e(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF);

    /* renamed from: f */
    public abstract AbstractC8398wv mo928f(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr);

    /* renamed from: g */
    public InterfaceC13999y90 mo2030g() {
        return null;
    }

    /* renamed from: h */
    public C13786ws1 mo929h(InterfaceC1218SG interfaceC1218SG) {
        int i = this.f60016b;
        if (i == -3) {
            i = -2;
        }
        EnumC1408VG enumC1408VG = EnumC1408VG.f16169c;
        Function2 c8334vv = new C8334vv(this, null);
        C13786ws1 c13786ws1 = new C13786ws1(AbstractC0677K8.m4022T(interfaceC1218SG, this.f60015a), AbstractC13426uh0.m34960a(i, 4, this.f60017c));
        c13786ws1.m33463i0(enumC1408VG, c13786ws1, c8334vv);
        return c13786ws1;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String mo926d = mo926d();
        if (mo926d != null) {
            arrayList.add(mo926d);
        }
        C12505p00 c12505p00 = C12505p00.f54523a;
        InterfaceC0481HG interfaceC0481HG = this.f60015a;
        if (interfaceC0481HG != c12505p00) {
            arrayList.add("context=" + interfaceC0481HG);
        }
        int i = this.f60016b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        EnumC6392cr enumC6392cr = EnumC6392cr.f42842a;
        EnumC6392cr enumC6392cr2 = this.f60017c;
        if (enumC6392cr2 != enumC6392cr) {
            arrayList.add("onBufferOverflow=" + enumC6392cr2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return GD0.m2531m(sb, AbstractC8207tz.m34802X0(arrayList, ", ", null, null, null, 62), ']');
    }
}
