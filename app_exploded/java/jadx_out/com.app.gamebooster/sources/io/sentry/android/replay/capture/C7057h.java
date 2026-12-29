package io.sentry.android.replay.capture;

import io.sentry.C6792C1;
import io.sentry.C6826L;
import io.sentry.C6872W2;
import io.sentry.InterfaceC7182h0;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.capture.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7057h extends AbstractC7059j {

    /* renamed from: a */
    public final C6872W2 f48394a;

    /* renamed from: b */
    public final C6792C1 f48395b;

    public C7057h(C6872W2 c6872w2, C6792C1 c6792c1) {
        this.f48394a = c6872w2;
        this.f48395b = c6792c1;
    }

    /* renamed from: a */
    public static void m30929a(C7057h c7057h, InterfaceC7182h0 interfaceC7182h0) {
        C6826L c6826l = new C6826L();
        if (interfaceC7182h0 == null) {
            c7057h.getClass();
            return;
        }
        C6872W2 c6872w2 = c7057h.f48394a;
        c6826l.f47470h = c7057h.f48395b;
        interfaceC7182h0.mo30569t(c6872w2, c6826l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7057h)) {
            return false;
        }
        C7057h c7057h = (C7057h) obj;
        return AbstractC10379bz0.m10859k(this.f48394a, c7057h.f48394a) && AbstractC10379bz0.m10859k(this.f48395b, c7057h.f48395b);
    }

    public final int hashCode() {
        return this.f48395b.hashCode() + (this.f48394a.hashCode() * 31);
    }

    public final String toString() {
        return "Created(replay=" + this.f48394a + ", recording=" + this.f48395b + ')';
    }
}
