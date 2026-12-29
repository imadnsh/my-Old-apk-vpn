package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;
import java.util.AbstractMap;

/* renamed from: io.sentry.protocol.profiling.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7299b implements InterfaceC6831M0 {

    /* renamed from: a */
    public double f49110a;

    /* renamed from: b */
    public int f49111b;

    /* renamed from: c */
    public String f49112c;

    /* renamed from: d */
    public AbstractMap f49113d;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f49110a));
        interfaceC7263p1.mo30639l("stack_id").mo30647u(iLogger, Integer.valueOf(this.f49111b));
        if (this.f49112c != null) {
            interfaceC7263p1.mo30639l("thread_id").mo30647u(iLogger, this.f49112c);
        }
        AbstractMap abstractMap = this.f49113d;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49113d.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
