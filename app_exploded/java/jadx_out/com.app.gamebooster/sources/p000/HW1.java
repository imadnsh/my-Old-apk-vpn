package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class HW1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f5826a;

    /* renamed from: b */
    public final /* synthetic */ float f5827b;

    /* renamed from: c */
    public final /* synthetic */ VE1 f5828c;

    /* renamed from: d */
    public final /* synthetic */ FN1 f5829d;

    /* renamed from: e */
    public final /* synthetic */ Function1 f5830e;

    public /* synthetic */ HW1(float f, VE1 ve1, FN1 fn1, Function1 function1, int i) {
        this.f5826a = i;
        this.f5827b = f;
        this.f5828c = ve1;
        this.f5829d = fn1;
        this.f5830e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        switch (this.f5826a) {
            case 0:
                C6706hd c6706hd = (C6706hd) obj;
                C9433Ol1 c9433Ol1 = c6706hd.f46409e;
                float abs = Math.abs(((Number) c9433Ol1.getValue()).floatValue());
                float f2 = this.f5827b;
                float abs2 = Math.abs(f2);
                VE1 ve1 = this.f5828c;
                FN1 fn1 = this.f5829d;
                Function1 function1 = this.f5830e;
                if (abs >= abs2) {
                    float m4144d = KW1.m4144d(((Number) c9433Ol1.getValue()).floatValue(), f2);
                    KW1.m4143c(c6706hd, fn1, function1, m4144d - ve1.f16160a);
                    c6706hd.m30078a();
                    ve1.f16160a = m4144d;
                } else {
                    KW1.m4143c(c6706hd, fn1, function1, ((Number) c9433Ol1.getValue()).floatValue() - ve1.f16160a);
                    ve1.f16160a = ((Number) c9433Ol1.getValue()).floatValue();
                }
                break;
            default:
                FN1 fn12 = this.f5829d;
                C6706hd c6706hd2 = (C6706hd) obj;
                float m4144d2 = KW1.m4144d(((Number) c6706hd2.f46409e.getValue()).floatValue(), this.f5827b);
                VE1 ve12 = this.f5828c;
                float f3 = m4144d2 - ve12.f16160a;
                try {
                    f = fn12.mo1881a(f3);
                } catch (CancellationException unused) {
                    c6706hd2.m30078a();
                    f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                this.f5830e.invoke(Float.valueOf(f));
                if (Math.abs(f3 - f) > 0.5f || m4144d2 != ((Number) c6706hd2.f46409e.getValue()).floatValue()) {
                    c6706hd2.m30078a();
                }
                ve12.f16160a += f;
                break;
        }
        return Ti2.f14964a;
    }
}
