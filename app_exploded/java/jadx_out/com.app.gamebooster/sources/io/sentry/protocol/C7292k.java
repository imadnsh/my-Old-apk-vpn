package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.AbstractMap;
import java.util.Arrays;

/* renamed from: io.sentry.protocol.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7292k implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49065a;

    /* renamed from: b */
    public String f49066b;

    /* renamed from: c */
    public String f49067c;

    /* renamed from: d */
    public C7307w f49068d;

    /* renamed from: e */
    public C7307w f49069e;

    /* renamed from: f */
    public String f49070f;

    /* renamed from: g */
    public AbstractMap f49071g;

    public C7292k(String str) {
        if (str.length() > 4096) {
            this.f49065a = str.substring(0, 4096);
        } else {
            this.f49065a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7292k)) {
            return false;
        }
        C7292k c7292k = (C7292k) obj;
        return AbstractC7386b.m31268i(this.f49065a, c7292k.f49065a) && AbstractC7386b.m31268i(this.f49066b, c7292k.f49066b) && AbstractC7386b.m31268i(this.f49067c, c7292k.f49067c) && AbstractC7386b.m31268i(this.f49068d, c7292k.f49068d) && AbstractC7386b.m31268i(this.f49069e, c7292k.f49069e) && AbstractC7386b.m31268i(this.f49070f, c7292k.f49070f) && AbstractC7386b.m31268i(this.f49071g, c7292k.f49071g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49065a, this.f49066b, this.f49067c, this.f49068d, this.f49069e, this.f49070f, this.f49071g});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("message").mo30640n(this.f49065a);
        if (this.f49066b != null) {
            interfaceC7263p1.mo30639l("contact_email").mo30640n(this.f49066b);
        }
        if (this.f49067c != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49067c);
        }
        if (this.f49068d != null) {
            interfaceC7263p1.mo30639l("associated_event_id");
            this.f49068d.serialize(interfaceC7263p1, iLogger);
        }
        if (this.f49069e != null) {
            interfaceC7263p1.mo30639l("replay_id");
            this.f49069e.serialize(interfaceC7263p1, iLogger);
        }
        if (this.f49070f != null) {
            interfaceC7263p1.mo30639l("url").mo30640n(this.f49070f);
        }
        AbstractMap abstractMap = this.f49071g;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49071g.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }

    public final String toString() {
        return "Feedback{message='" + this.f49065a + "', contactEmail='" + this.f49066b + "', name='" + this.f49067c + "', associatedEventId=" + this.f49068d + ", replayId=" + this.f49069e + ", url='" + this.f49070f + "', unknown=" + this.f49071g + '}';
    }
}
