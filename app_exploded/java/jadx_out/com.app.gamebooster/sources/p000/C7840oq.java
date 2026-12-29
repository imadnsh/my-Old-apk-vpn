package p000;

/* renamed from: oq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7840oq {

    /* renamed from: a */
    public volatile Object f54303a;

    /* renamed from: b */
    public final Object f54304b;

    /* renamed from: c */
    public volatile EnumC7766nq f54305c = EnumC7766nq.f53540a;

    /* renamed from: d */
    public volatile String f54306d = "";

    public C7840oq(C12851r62 c12851r62) {
        this.f54303a = c12851r62;
        this.f54304b = this.f54303a;
    }

    /* renamed from: a */
    public final synchronized Object m33083a() {
        Object obj;
        obj = this.f54303a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    /* renamed from: b */
    public final synchronized Object m33084b() {
        return this.f54303a;
    }

    /* renamed from: c */
    public final Object m33085c(C9461Oz1 c9461Oz1) {
        boolean z;
        Object m33083a;
        Object m33083a2;
        synchronized (this) {
            EnumC7766nq enumC7766nq = this.f54305c;
            EnumC7766nq enumC7766nq2 = EnumC7766nq.f53542c;
            if (enumC7766nq == enumC7766nq2) {
                return m33083a();
            }
            if (this.f54305c == EnumC7766nq.f53543d) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f54306d);
            }
            EnumC7766nq enumC7766nq3 = this.f54305c;
            EnumC7766nq enumC7766nq4 = EnumC7766nq.f53541b;
            boolean z2 = false;
            if (enumC7766nq3 != enumC7766nq4) {
                this.f54305c = enumC7766nq4;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    this.f54303a = c9461Oz1.m5473a();
                    synchronized (this) {
                        this.f54305c = enumC7766nq2;
                        notifyAll();
                        m33083a = m33083a();
                    }
                    return m33083a;
                } catch (RuntimeException e) {
                    synchronized (this) {
                        this.f54305c = EnumC7766nq.f53543d;
                        this.f54306d = String.valueOf(e.getMessage());
                        notifyAll();
                        throw new RuntimeException("BridgelessAtomicRef: Failed to create object.", e);
                    }
                }
            }
            synchronized (this) {
                while (this.f54305c == EnumC7766nq.f53541b) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                if (this.f54305c == EnumC7766nq.f53543d) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f54306d);
                }
                m33083a2 = m33083a();
            }
            return m33083a2;
        }
    }

    /* renamed from: d */
    public final synchronized void m33086d() {
        this.f54303a = this.f54304b;
        this.f54305c = EnumC7766nq.f53540a;
        this.f54306d = "";
    }
}
