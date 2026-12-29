package io.sentry.android.replay.capture;

import com.ironsource.C3629T1;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

/* renamed from: io.sentry.android.replay.capture.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7061l extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f48397i;

    /* renamed from: j */
    public final /* synthetic */ C7062m f48398j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7061l(C7062m c7062m, int i) {
        super(1);
        this.f48397i = i;
        this.f48398j = c7062m;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48397i) {
            case 0:
                AbstractC7059j abstractC7059j = (AbstractC7059j) obj;
                AbstractC10379bz0.m10865q(abstractC7059j, C3629T1.f29871i);
                if (abstractC7059j instanceof C7057h) {
                    C7057h c7057h = (C7057h) abstractC7059j;
                    C7062m c7062m = this.f48398j;
                    C7057h.m30929a(c7057h, c7062m.f48400w);
                    c7062m.m30920k(c7062m.m30918i() + 1);
                    c7062m.m30922m(c7057h.f48394a.f47573u);
                }
                break;
            default:
                AbstractC7059j abstractC7059j2 = (AbstractC7059j) obj;
                AbstractC10379bz0.m10865q(abstractC7059j2, C3629T1.f29871i);
                if (abstractC7059j2 instanceof C7057h) {
                    C7062m c7062m2 = this.f48398j;
                    C7057h.m30929a((C7057h) abstractC7059j2, c7062m2.f48400w);
                    c7062m2.m30920k(c7062m2.m30918i() + 1);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
