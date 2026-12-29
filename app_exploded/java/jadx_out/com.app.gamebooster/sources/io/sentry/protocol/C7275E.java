package io.sentry.protocol;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.E */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7275E implements InterfaceC6831M0 {

    /* renamed from: a */
    public Long f48948a;

    /* renamed from: b */
    public Integer f48949b;

    /* renamed from: c */
    public String f48950c;

    /* renamed from: d */
    public String f48951d;

    /* renamed from: e */
    public Boolean f48952e;

    /* renamed from: f */
    public Boolean f48953f;

    /* renamed from: g */
    public Boolean f48954g;

    /* renamed from: h */
    public Boolean f48955h;

    /* renamed from: i */
    public C7273C f48956i;

    /* renamed from: j */
    public Map f48957j;

    /* renamed from: k */
    public ConcurrentHashMap f48958k;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48948a != null) {
            interfaceC7263p1.mo30639l("id").mo30645s(this.f48948a);
        }
        if (this.f48949b != null) {
            interfaceC7263p1.mo30639l(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).mo30645s(this.f48949b);
        }
        if (this.f48950c != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f48950c);
        }
        if (this.f48951d != null) {
            interfaceC7263p1.mo30639l("state").mo30640n(this.f48951d);
        }
        if (this.f48952e != null) {
            interfaceC7263p1.mo30639l("crashed").mo30648v(this.f48952e);
        }
        if (this.f48953f != null) {
            interfaceC7263p1.mo30639l("current").mo30648v(this.f48953f);
        }
        if (this.f48954g != null) {
            interfaceC7263p1.mo30639l("daemon").mo30648v(this.f48954g);
        }
        if (this.f48955h != null) {
            interfaceC7263p1.mo30639l(C5126m4.i.f35958c0).mo30648v(this.f48955h);
        }
        if (this.f48956i != null) {
            interfaceC7263p1.mo30639l("stacktrace").mo30647u(iLogger, this.f48956i);
        }
        if (this.f48957j != null) {
            interfaceC7263p1.mo30639l("held_locks").mo30647u(iLogger, this.f48957j);
        }
        ConcurrentHashMap concurrentHashMap = this.f48958k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48958k, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
