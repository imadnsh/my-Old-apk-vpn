package p000;

import androidx.media3.common.util.Assertions;
import java.util.TreeSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SM0 {

    /* renamed from: a */
    public final TreeSet f13845a = new TreeSet(new C8579za(18));

    /* renamed from: b */
    public long f13846b;

    /* renamed from: a */
    public final void m6681a(InterfaceC0255Ds interfaceC0255Ds, long j) {
        while (this.f13846b + j > 52428800 && !this.f13845a.isEmpty()) {
            AbstractC1129Qs abstractC1129Qs = (AbstractC1129Qs) this.f13845a.first();
            C13068sU1 c13068sU1 = (C13068sU1) interfaceC0255Ds;
            synchronized (c13068sU1) {
                Assertions.checkState(true);
                c13068sU1.m34253k(abstractC1129Qs);
            }
        }
    }

    /* renamed from: b */
    public final void m6682b(C13068sU1 c13068sU1, C13394uU1 c13394uU1) {
        this.f13845a.add(c13394uU1);
        this.f13846b += c13394uU1.f12737c;
        m6681a(c13068sU1, 0L);
    }
}
