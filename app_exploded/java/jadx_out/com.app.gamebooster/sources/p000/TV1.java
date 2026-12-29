package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TV1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f14742i;

    /* renamed from: j */
    public final /* synthetic */ C10297bW1 f14743j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TV1(C10297bW1 c10297bW1, int i) {
        super(1);
        this.f14742i = i;
        this.f14743j = c10297bW1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        switch (this.f14742i) {
            case 0:
                this.f14743j.f21843i.m4182i((int) (((C9024Gx0) obj).f5379a >> 32));
                return Ti2.f14964a;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C10297bW1 c10297bW1 = this.f14743j;
                C9217Kl1 c9217Kl1 = c10297bW1.f21837c;
                C1986bz c1986bz = c10297bW1.f21836b;
                float f = c1986bz.f22177a;
                float f2 = c1986bz.f22178b;
                float m29585q = C10987fk0.m29585q(floatValue, f, f2);
                int i2 = c10297bW1.f21835a;
                boolean z = false;
                if (i2 > 0 && (i = i2 + 1) >= 0) {
                    float f3 = m29585q;
                    float f4 = f3;
                    int i3 = 0;
                    while (true) {
                        float m29056a0 = AbstractC6490eM.m29056a0(c1986bz.f22177a, f2, i3 / i);
                        float f5 = m29056a0 - m29585q;
                        if (Math.abs(f5) <= f3) {
                            f3 = Math.abs(f5);
                            f4 = m29056a0;
                        }
                        if (i3 != i) {
                            i3++;
                        } else {
                            m29585q = f4;
                        }
                    }
                }
                if (m29585q != c9217Kl1.m4181h()) {
                    if (m29585q != c9217Kl1.m4181h()) {
                        Function1 function1 = c10297bW1.f21838d;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(m29585q));
                        } else {
                            c10297bW1.m10662b(m29585q);
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                long j = ((C13089sd1) obj).f57104a;
                C10297bW1 c10297bW12 = this.f14743j;
                c10297bW12.m10661a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                c10297bW12.f21845k.invoke();
                return Ti2.f14964a;
        }
    }
}
