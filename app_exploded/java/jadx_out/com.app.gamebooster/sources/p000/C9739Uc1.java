package p000;

import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.replay.C7092u;
import io.sentry.android.replay.C7102v;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: Uc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9739Uc1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f15597i;

    /* renamed from: j */
    public final /* synthetic */ Object f15598j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9739Uc1(Object obj, int i) {
        super(1);
        this.f15597i = i;
        this.f15598j = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15597i) {
            case 0:
                return obj == ((E31) this.f15598j) ? "(this)" : String.valueOf(obj);
            case 1:
                return obj == ((F31) this.f15598j) ? "(this)" : String.valueOf(obj);
            case 2:
                ((AbstractC11317hl1) this.f15598j).mo9455e((InterfaceC0562IW) obj);
                return Ti2.f14964a;
            case 3:
                return obj == ((P31) this.f15598j) ? "(this)" : String.valueOf(obj);
            case 4:
                WP1.m7941d((YP1) obj, ((C12720qJ1) this.f15598j).f55431a);
                return Ti2.f14964a;
            case 5:
                ((List) obj).add((Float) ((C10766eM0) this.f15598j).invoke());
                return true;
            case 6:
                ((ZA0) this.f15598j).mo8854c(null);
                return Ti2.f14964a;
            case 7:
                C13227tS1 c13227tS1 = (C13227tS1) this.f15598j;
                BI1 bi1 = (BI1) ((InterfaceC13592vi0) obj);
                bi1.m505t(bi1.getDensity() * c13227tS1.f57705a);
                bi1.m506v(c13227tS1.f57706b);
                bi1.m501k(c13227tS1.f57707c);
                bi1.m499f(c13227tS1.f57708d);
                bi1.m507w(c13227tS1.f57709e);
                return Ti2.f14964a;
            case 8:
                BU1 bu1 = (BU1) this.f15598j;
                BI1 bi12 = (BI1) ((InterfaceC13592vi0) obj);
                bi12.m503o(bu1.f1092a);
                bi12.m504q(bu1.f1093b);
                bi12.m497c(bu1.f1094c);
                bi12.m509y(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                bi12.m505t(bu1.f1095d);
                bi12.m502m(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                float f = bu1.f1096e;
                if (bi12.f954j != f) {
                    bi12.f945a |= 1024;
                    bi12.f954j = f;
                }
                bi12.m500j(bu1.f1097f);
                bi12.m508x(bu1.f1098g);
                bi12.m506v(bu1.f1099h);
                bi12.m501k(bu1.f1100i);
                bi12.m499f(bu1.f1101j);
                bi12.m507w(bu1.f1102k);
                if (bi12.f959o != 0) {
                    bi12.f945a |= 32768;
                    bi12.f959o = 0;
                }
                int i = bu1.f1103l;
                if (bi12.f963s != i) {
                    bi12.f945a |= 524288;
                    bi12.f963s = i;
                }
                return Ti2.f14964a;
            case 9:
                Throwable th = (Throwable) obj;
                X32 x32 = (X32) this.f15598j;
                C7770nu c7770nu = x32.f17383c;
                if (c7770nu != null) {
                    c7770nu.mo30169j(th);
                }
                x32.f17383c = null;
                return Ti2.f14964a;
            default:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC10379bz0.m10865q(arrayList, "mViews");
                C7102v c7102v = (C7102v) this.f15598j;
                C7385a c7385a = c7102v.f48529b;
                c7385a.m31259c();
                try {
                    C7092u c7092u = c7102v.f48531d;
                    c7092u.addAll(arrayList);
                    IK1.m3472U(c7385a, null);
                    return c7092u;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        IK1.m3472U(c7385a, th2);
                        throw th3;
                    }
                }
        }
    }
}
