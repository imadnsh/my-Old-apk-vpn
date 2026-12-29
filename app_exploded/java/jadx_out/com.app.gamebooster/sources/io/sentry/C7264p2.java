package io.sentry;

import androidx.media3.common.C1848C;
import java.time.Instant;

/* renamed from: io.sentry.p2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7264p2 extends AbstractC7120b2 {

    /* renamed from: a */
    public final Instant f48908a = Instant.now();

    @Override // io.sentry.AbstractC7120b2
    /* renamed from: d */
    public final long mo30442d() {
        return (this.f48908a.getEpochSecond() * C1848C.NANOS_PER_SECOND) + r0.getNano();
    }
}
