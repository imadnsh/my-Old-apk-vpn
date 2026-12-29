package p000;

import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: g6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6606g6 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final /* synthetic */ int f45375a;

    /* renamed from: b */
    public final Object f45376b;

    public /* synthetic */ C6606g6(InterfaceC13460us1 interfaceC13460us1, int i) {
        this.f45375a = i;
        this.f45376b = interfaceC13460us1;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        switch (this.f45375a) {
            case 0:
                ((InterfaceC13460us1) this.f45376b).mo1850b(new C6542f6(abstractC7491jm, 0), interfaceC13623vs1);
                break;
            case 1:
                AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
                AbstractC10379bz0.m10865q(interfaceC13623vs1, "context");
                ((InterfaceC13460us1) this.f45376b).mo1850b(new C6542f6(abstractC7491jm, 2), interfaceC13623vs1);
                break;
            case 2:
                ((InterfaceC13460us1) this.f45376b).mo1850b(new C6542f6(abstractC7491jm, 3), interfaceC13623vs1);
                break;
            default:
                if (((C0249Dm) interfaceC13623vs1).f2887a.f6642h != null) {
                    if (!m29733c(0, abstractC7491jm, interfaceC13623vs1)) {
                        abstractC7491jm.m31768g(1, null);
                        break;
                    }
                } else {
                    abstractC7491jm.m31768g(1, null);
                    break;
                }
                break;
        }
    }

    /* renamed from: c */
    public boolean m29733c(int i, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        InterfaceC8708Ba2[] interfaceC8708Ba2Arr = (InterfaceC8708Ba2[]) this.f45376b;
        FH1 fh1 = ((C0249Dm) interfaceC13623vs1).f2887a.f6642h;
        while (true) {
            if (i >= interfaceC8708Ba2Arr.length) {
                i = -1;
                break;
            }
            if (interfaceC8708Ba2Arr[i].mo692a(fh1)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return false;
        }
        interfaceC8708Ba2Arr[i].mo1850b(new C8654Aa2(this, abstractC7491jm, interfaceC13623vs1, i), interfaceC13623vs1);
        return true;
    }

    public C6606g6(InterfaceC8708Ba2[] interfaceC8708Ba2Arr) {
        this.f45375a = 3;
        InterfaceC8708Ba2[] interfaceC8708Ba2Arr2 = interfaceC8708Ba2Arr;
        this.f45376b = interfaceC8708Ba2Arr2;
        int length = interfaceC8708Ba2Arr2.length;
        if (length <= 0) {
            if (length < 0) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(length, "negative size: "));
            }
            throw new IndexOutOfBoundsException(AbstractC8978Ga2.m2671D("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, 0, Integer.valueOf(length)));
        }
    }
}
