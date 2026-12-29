package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.profiling.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7298a implements InterfaceC6831M0 {

    /* renamed from: a */
    public List f49105a = new ArrayList();

    /* renamed from: b */
    public List f49106b = new ArrayList();

    /* renamed from: c */
    public List f49107c = new ArrayList();

    /* renamed from: d */
    public Map f49108d = new HashMap();

    /* renamed from: e */
    public ConcurrentHashMap f49109e;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("samples").mo30647u(iLogger, this.f49105a);
        interfaceC7263p1.mo30639l("stacks").mo30647u(iLogger, this.f49106b);
        interfaceC7263p1.mo30639l("frames").mo30647u(iLogger, this.f49107c);
        interfaceC7263p1.mo30639l("thread_metadata").mo30647u(iLogger, this.f49108d);
        ConcurrentHashMap concurrentHashMap = this.f49109e;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49109e.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
