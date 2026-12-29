package io.sentry;

/* renamed from: io.sentry.b2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7120b2 implements Comparable {
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC7120b2 abstractC7120b2) {
        return Long.compare(mo30442d(), abstractC7120b2.mo30442d());
    }

    /* renamed from: b */
    public long mo30440b(AbstractC7120b2 abstractC7120b2) {
        return mo30442d() - abstractC7120b2.mo30442d();
    }

    /* renamed from: c */
    public long mo30441c(AbstractC7120b2 abstractC7120b2) {
        return (abstractC7120b2 == null || compareTo(abstractC7120b2) >= 0) ? mo30442d() : abstractC7120b2.mo30442d();
    }

    /* renamed from: d */
    public abstract long mo30442d();
}
