package p000;

import androidx.datastore.preferences.protobuf.AbstractC1794e;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;

/* renamed from: Jf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9150Jf0 implements Cloneable {

    /* renamed from: a */
    public final AbstractC1794e f7324a;

    /* renamed from: b */
    public AbstractC1794e f7325b;

    public AbstractC9150Jf0(AbstractC1794e abstractC1794e) {
        this.f7324a = abstractC1794e;
        if (abstractC1794e.m9689g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f7325b = abstractC1794e.m9691i();
    }

    /* renamed from: a */
    public final AbstractC1794e m3862a() {
        AbstractC1794e m3863b = m3863b();
        m3863b.getClass();
        if (AbstractC1794e.m9686f(m3863b, true)) {
            return m3863b;
        }
        throw new UninitializedMessageException();
    }

    /* renamed from: b */
    public final AbstractC1794e m3863b() {
        if (!this.f7325b.m9689g()) {
            return this.f7325b;
        }
        AbstractC1794e abstractC1794e = this.f7325b;
        abstractC1794e.getClass();
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        c10045Zu1.getClass();
        c10045Zu1.m9091a(abstractC1794e.getClass()).mo9716c(abstractC1794e);
        abstractC1794e.m9690h();
        return this.f7325b;
    }

    /* renamed from: c */
    public final void m3864c() {
        if (this.f7325b.m9689g()) {
            return;
        }
        AbstractC1794e m9691i = this.f7324a.m9691i();
        AbstractC1794e abstractC1794e = this.f7325b;
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        c10045Zu1.getClass();
        c10045Zu1.m9091a(m9691i.getClass()).mo9715b(m9691i, abstractC1794e);
        this.f7325b = m9691i;
    }

    public final Object clone() {
        AbstractC9150Jf0 abstractC9150Jf0 = (AbstractC9150Jf0) this.f7324a.mo9688c(5);
        abstractC9150Jf0.f7325b = m3863b();
        return abstractC9150Jf0;
    }
}
