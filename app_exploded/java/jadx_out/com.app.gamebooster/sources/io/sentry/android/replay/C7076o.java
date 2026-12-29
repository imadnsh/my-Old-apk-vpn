package io.sentry.android.replay;

import io.sentry.protocol.C7307w;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;
import p000.YE1;

/* renamed from: io.sentry.android.replay.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7076o extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ ReplayIntegration f48449i;

    /* renamed from: j */
    public final /* synthetic */ long f48450j;

    /* renamed from: k */
    public final /* synthetic */ C7307w f48451k;

    /* renamed from: l */
    public final /* synthetic */ YE1 f48452l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7076o(ReplayIntegration replayIntegration, long j, C7307w c7307w, YE1 ye1) {
        super(1);
        this.f48449i = replayIntegration;
        this.f48450j = j;
        this.f48451k = c7307w;
        this.f48452l = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Date date = (Date) obj;
        AbstractC10379bz0.m10865q(date, "newTimestamp");
        ReplayIntegration replayIntegration = this.f48449i;
        replayIntegration.f48341n.m30642p(new RunnableC7075n(replayIntegration, this.f48450j, this.f48451k, this.f48452l, date));
        return Ti2.f14964a;
    }
}
