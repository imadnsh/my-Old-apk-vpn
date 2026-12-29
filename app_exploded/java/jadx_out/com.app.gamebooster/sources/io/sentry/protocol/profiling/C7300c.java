package io.sentry.protocol.profiling;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.protocol.profiling.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7300c implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49114a;

    /* renamed from: b */
    public int f49115b;

    /* renamed from: c */
    public HashMap f49116c;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49114a != null) {
            interfaceC7263p1.mo30639l("name").mo30647u(iLogger, this.f49114a);
        }
        interfaceC7263p1.mo30639l(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).mo30647u(iLogger, Integer.valueOf(this.f49115b));
        HashMap hashMap = this.f49116c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49116c.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
