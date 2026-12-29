package io.sentry.android.replay;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.protocol.C7307w;
import java.io.File;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7069h extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f48423i;

    /* renamed from: j */
    public final /* synthetic */ C7070i f48424j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7069h(C7070i c7070i, int i) {
        super(0);
        this.f48423i = i;
        this.f48424j = c7070i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f48423i) {
            case 0:
                C7070i c7070i = this.f48424j;
                if (c7070i.m30936g() == null) {
                    return null;
                }
                File file = new File(c7070i.m30936g(), ".ongoing_segment");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            default:
                C7070i c7070i2 = this.f48424j;
                C6864U2 c6864u2 = c7070i2.f48425a;
                C7307w c7307w = c7070i2.f48426b;
                AbstractC10379bz0.m10865q(c6864u2, "options");
                AbstractC10379bz0.m10865q(c7307w, "replayId");
                String cacheDirPath = c6864u2.getCacheDirPath();
                if (cacheDirPath == null || cacheDirPath.length() == 0) {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                    return null;
                }
                String cacheDirPath2 = c6864u2.getCacheDirPath();
                AbstractC10379bz0.m10862n(cacheDirPath2);
                File file2 = new File(cacheDirPath2, "replay_" + c7307w);
                file2.mkdirs();
                return file2;
        }
    }
}
