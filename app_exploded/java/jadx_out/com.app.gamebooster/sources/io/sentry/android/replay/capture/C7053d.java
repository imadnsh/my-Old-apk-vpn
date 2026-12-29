package io.sentry.android.replay.capture;

import com.ironsource.C3629T1;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

/* renamed from: io.sentry.android.replay.capture.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7053d extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f48388i;

    /* renamed from: j */
    public final /* synthetic */ C7054e f48389j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7053d(C7054e c7054e, int i) {
        super(1);
        this.f48388i = i;
        this.f48389j = c7054e;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48388i) {
            case 0:
                AbstractC7059j abstractC7059j = (AbstractC7059j) obj;
                AbstractC10379bz0.m10865q(abstractC7059j, C3629T1.f29871i);
                if (abstractC7059j instanceof C7057h) {
                    C7054e c7054e = this.f48389j;
                    c7054e.f48393y.add(abstractC7059j);
                    c7054e.m30920k(c7054e.m30918i() + 1);
                }
                break;
            default:
                AbstractC7059j abstractC7059j2 = (AbstractC7059j) obj;
                AbstractC10379bz0.m10865q(abstractC7059j2, C3629T1.f29871i);
                if (abstractC7059j2 instanceof C7057h) {
                    C7054e c7054e2 = this.f48389j;
                    c7054e2.f48393y.add(abstractC7059j2);
                    c7054e2.m30920k(c7054e2.m30918i() + 1);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
