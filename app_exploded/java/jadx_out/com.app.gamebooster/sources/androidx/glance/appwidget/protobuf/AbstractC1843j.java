package androidx.glance.appwidget.protobuf;

/* renamed from: androidx.glance.appwidget.protobuf.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1843j {
    /* renamed from: a */
    public abstract C1844k mo10050a(Object obj);

    /* renamed from: b */
    public final boolean m10051b(Object obj, C1837d c1837d) {
        int i = c1837d.f21112b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            c1837d.m9952v(0);
            ((C1844k) obj).m10054c(i2 << 3, Long.valueOf(c1837d.f21111a.mo9635o()));
            return true;
        }
        if (i3 == 1) {
            c1837d.m9952v(1);
            ((C1844k) obj).m10054c((i2 << 3) | 1, Long.valueOf(c1837d.f21111a.mo9632l()));
            return true;
        }
        if (i3 == 2) {
            ((C1844k) obj).m10054c((i2 << 3) | 2, c1837d.m9935e());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.m9905b();
            }
            c1837d.m9952v(5);
            ((C1844k) obj).m10054c((i2 << 3) | 5, Integer.valueOf(c1837d.f21111a.mo9631k()));
            return true;
        }
        C1844k c1844k = new C1844k(0, new int[8], new Object[8], true);
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (c1837d.m9931a() != Integer.MAX_VALUE && m10051b(c1844k, c1837d)) {
        }
        if (i5 != c1837d.f21112b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        c1844k.f21144e = false;
        ((C1844k) obj).m10054c(i4 | 3, c1844k);
        return true;
    }
}
