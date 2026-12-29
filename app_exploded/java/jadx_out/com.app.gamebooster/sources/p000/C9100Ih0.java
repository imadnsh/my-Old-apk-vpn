package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function1;

/* renamed from: Ih0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9100Ih0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f6534a;

    /* renamed from: b */
    public final Function1 f6535b;

    public /* synthetic */ C9100Ih0(Function1 function1, int i) {
        this.f6534a = i;
        this.f6535b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        switch (this.f6534a) {
            case 0:
                TW1 tw1 = (TW1) obj;
                synchronized (VW1.f16303c) {
                    j = VW1.f16305e;
                    VW1.f16305e = 1 + j;
                }
                return new C13197tD1(j, tw1, this.f6535b);
            case 1:
                Function1 function1 = this.f6535b;
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                return function1.invoke(abstractC13206tI0).toString();
            default:
                return this.f6535b.invoke(Long.valueOf(((Number) obj).longValue() / C1848C.MICROS_PER_SECOND));
        }
    }
}
