package p000;

import android.content.res.Configuration;
import androidx.fragment.app.AbstractC1831x;
import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.p011ad.C2769a;

/* renamed from: ed0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C10803ed0 implements InterfaceC0082BE {

    /* renamed from: a */
    public final /* synthetic */ int f44270a;

    /* renamed from: b */
    public final /* synthetic */ Object f44271b;

    public /* synthetic */ C10803ed0(Object obj, int i) {
        this.f44270a = i;
        this.f44271b = obj;
    }

    @Override // p000.InterfaceC0082BE
    public final void accept(Object obj) {
        switch (this.f44270a) {
            case 0:
                AbstractC1831x abstractC1831x = (AbstractC1831x) this.f44271b;
                Configuration configuration = (Configuration) obj;
                if (abstractC1831x.m9854O()) {
                    abstractC1831x.m9880i(false, configuration);
                    break;
                }
                break;
            case 1:
                AbstractC1831x abstractC1831x2 = (AbstractC1831x) this.f44271b;
                Integer num = (Integer) obj;
                if (abstractC1831x2.m9854O() && num.intValue() == 80) {
                    abstractC1831x2.m9885m(false);
                    break;
                }
                break;
            case 2:
                AbstractC1831x abstractC1831x3 = (AbstractC1831x) this.f44271b;
                Z21 z21 = (Z21) obj;
                if (abstractC1831x3.m9854O()) {
                    abstractC1831x3.m9886n(z21.f18964a, false);
                    break;
                }
                break;
            case 3:
                AbstractC1831x abstractC1831x4 = (AbstractC1831x) this.f44271b;
                C9329Mn1 c9329Mn1 = (C9329Mn1) obj;
                if (abstractC1831x4.m9854O()) {
                    abstractC1831x4.m9891s(c9329Mn1.f9634a, false);
                    break;
                }
                break;
            default:
                ((C2769a) this.f44271b).m14234o((C2648m5) obj);
                break;
        }
    }
}
