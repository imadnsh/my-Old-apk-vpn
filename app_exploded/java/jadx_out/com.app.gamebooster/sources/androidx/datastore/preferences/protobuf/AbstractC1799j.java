package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1799j {
    /* renamed from: a */
    public abstract C1800k mo9761a(Object obj);

    /* renamed from: b */
    public final boolean m9762b(int i, C1793d c1793d, Object obj) {
        int i2 = c1793d.f20900b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            c1793d.m9682w(0);
            ((C1800k) obj).m9765c(i3 << 3, Long.valueOf(c1793d.f20899a.mo9635o()));
            return true;
        }
        if (i4 == 1) {
            c1793d.m9682w(1);
            ((C1800k) obj).m9765c((i3 << 3) | 1, Long.valueOf(c1793d.f20899a.mo9632l()));
            return true;
        }
        if (i4 == 2) {
            ((C1800k) obj).m9765c((i3 << 3) | 2, c1793d.m9664e());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw InvalidProtocolBufferException.m9609b();
            }
            c1793d.m9682w(5);
            ((C1800k) obj).m9765c(5 | (i3 << 3), Integer.valueOf(c1793d.f20899a.mo9631k()));
            return true;
        }
        C1800k c1800k = new C1800k(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c1793d.m9660a() != Integer.MAX_VALUE && m9762b(i7, c1793d, c1800k)) {
        }
        if (i6 != c1793d.f20900b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        if (c1800k.f20930e) {
            c1800k.f20930e = false;
        }
        ((C1800k) obj).m9765c(i5 | 3, c1800k);
        return true;
    }
}
