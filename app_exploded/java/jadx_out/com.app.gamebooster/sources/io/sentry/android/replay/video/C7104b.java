package io.sentry.android.replay.video;

import android.media.MediaMuxer;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.replay.video.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7104b {

    /* renamed from: a */
    public final long f48538a;

    /* renamed from: b */
    public final MediaMuxer f48539b;

    /* renamed from: c */
    public boolean f48540c;

    /* renamed from: d */
    public int f48541d;

    /* renamed from: e */
    public int f48542e;

    /* renamed from: f */
    public long f48543f;

    public C7104b(String str, float f) {
        this.f48538a = (long) (TimeUnit.SECONDS.toMicros(1L) / f);
        this.f48539b = new MediaMuxer(str, 0);
    }

    /* renamed from: a */
    public final void m30949a() {
        boolean z = this.f48540c;
        MediaMuxer mediaMuxer = this.f48539b;
        if (z && this.f48542e > 0) {
            mediaMuxer.stop();
        }
        mediaMuxer.release();
    }
}
