package io.sentry.android.replay;

import io.sentry.android.replay.capture.InterfaceC7060k;
import io.sentry.protocol.C7307w;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7074m {

    /* renamed from: a */
    public final long f48440a;

    /* renamed from: b */
    public final EnumC7091t f48441b;

    /* renamed from: c */
    public final C7307w f48442c;

    /* renamed from: d */
    public final InterfaceC7060k f48443d;

    public C7074m(long j, EnumC7091t enumC7091t, C7307w c7307w, InterfaceC7060k interfaceC7060k) {
        AbstractC10379bz0.m10865q(enumC7091t, "lifecycleState");
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        this.f48440a = j;
        this.f48441b = enumC7091t;
        this.f48442c = c7307w;
        this.f48443d = interfaceC7060k;
    }

    /* renamed from: a */
    public static C7074m m30939a(C7074m c7074m, EnumC7091t enumC7091t, C7307w c7307w, InterfaceC7060k interfaceC7060k, int i) {
        long j = c7074m.f48440a;
        if ((i & 2) != 0) {
            enumC7091t = c7074m.f48441b;
        }
        EnumC7091t enumC7091t2 = enumC7091t;
        if ((i & 4) != 0) {
            c7307w = c7074m.f48442c;
        }
        C7307w c7307w2 = c7307w;
        if ((i & 8) != 0) {
            interfaceC7060k = c7074m.f48443d;
        }
        AbstractC10379bz0.m10865q(enumC7091t2, "lifecycleState");
        AbstractC10379bz0.m10865q(c7307w2, "replayId");
        return new C7074m(j, enumC7091t2, c7307w2, interfaceC7060k);
    }

    /* renamed from: b */
    public final boolean m30940b() {
        EnumC7091t enumC7091t = EnumC7091t.STARTED;
        EnumC7091t enumC7091t2 = this.f48441b;
        return enumC7091t2.compareTo(enumC7091t) >= 0 && enumC7091t2.compareTo(EnumC7091t.STOPPED) < 0;
    }

    /* renamed from: c */
    public final boolean m30941c(long j, C7307w c7307w) {
        AbstractC10379bz0.m10865q(c7307w, "replayId");
        return m30940b() && this.f48440a == j && AbstractC10379bz0.m10859k(this.f48442c, c7307w);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7074m)) {
            return false;
        }
        C7074m c7074m = (C7074m) obj;
        return this.f48440a == c7074m.f48440a && this.f48441b == c7074m.f48441b && AbstractC10379bz0.m10859k(this.f48442c, c7074m.f48442c) && AbstractC10379bz0.m10859k(this.f48443d, c7074m.f48443d);
    }

    public final int hashCode() {
        int hashCode = (this.f48442c.hashCode() + ((this.f48441b.hashCode() + (Long.hashCode(this.f48440a) * 31)) * 31)) * 31;
        InterfaceC7060k interfaceC7060k = this.f48443d;
        return hashCode + (interfaceC7060k == null ? 0 : interfaceC7060k.hashCode());
    }

    public final String toString() {
        return "ReplayState(generation=" + this.f48440a + ", lifecycleState=" + this.f48441b + ", replayId=" + this.f48442c + ", captureStrategy=" + this.f48443d + ')';
    }
}
