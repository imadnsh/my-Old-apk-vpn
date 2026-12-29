package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7296o implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49090a;

    /* renamed from: b */
    public String f49091b;

    /* renamed from: c */
    public String f49092c;

    /* renamed from: d */
    public Boolean f49093d;

    /* renamed from: e */
    public AbstractMap f49094e;

    /* renamed from: f */
    public ConcurrentHashMap f49095f;

    /* renamed from: g */
    public Boolean f49096g;

    /* renamed from: h */
    public Integer f49097h;

    /* renamed from: i */
    public Integer f49098i;

    /* renamed from: j */
    public Boolean f49099j;

    /* renamed from: k */
    public HashMap f49100k;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49090a != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.f49090a);
        }
        if (this.f49091b != null) {
            interfaceC7263p1.mo30639l("description").mo30640n(this.f49091b);
        }
        if (this.f49092c != null) {
            interfaceC7263p1.mo30639l("help_link").mo30640n(this.f49092c);
        }
        if (this.f49093d != null) {
            interfaceC7263p1.mo30639l("handled").mo30648v(this.f49093d);
        }
        if (this.f49094e != null) {
            interfaceC7263p1.mo30639l("meta").mo30647u(iLogger, this.f49094e);
        }
        if (this.f49095f != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49095f);
        }
        if (this.f49096g != null) {
            interfaceC7263p1.mo30639l("synthetic").mo30648v(this.f49096g);
        }
        if (this.f49097h != null) {
            interfaceC7263p1.mo30639l("exception_id").mo30647u(iLogger, this.f49097h);
        }
        if (this.f49098i != null) {
            interfaceC7263p1.mo30639l("parent_id").mo30647u(iLogger, this.f49098i);
        }
        if (this.f49099j != null) {
            interfaceC7263p1.mo30639l("is_exception_group").mo30648v(this.f49099j);
        }
        HashMap hashMap = this.f49100k;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49100k.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
