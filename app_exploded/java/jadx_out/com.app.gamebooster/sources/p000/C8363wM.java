package p000;

import android.os.Parcel;

/* renamed from: wM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8363wM {

    /* renamed from: a */
    public Parcel f59671a;

    /* renamed from: a */
    public long m35351a() {
        int i = C8604zz.f62155h;
        long readLong = this.f59671a.readLong();
        long j = 63 & readLong;
        return j < 16 ? readLong : (readLong & (-64)) | (j + 1);
    }

    /* renamed from: b */
    public long m35352b() {
        Parcel parcel = this.f59671a;
        byte readByte = parcel.readByte();
        long j = readByte == 1 ? 4294967296L : readByte == 2 ? 8589934592L : 0L;
        return N92.m4900a(j, 0L) ? M92.f9203c : AbstractC14007yB2.m36013Q(parcel.readFloat(), j);
    }

    /* renamed from: c */
    public void m35353c(byte b) {
        this.f59671a.writeByte(b);
    }

    /* renamed from: d */
    public void m35354d(float f) {
        this.f59671a.writeFloat(f);
    }

    /* renamed from: e */
    public void m35355e(long j) {
        long m4648b = M92.m4648b(j);
        byte b = 0;
        if (!N92.m4900a(m4648b, 0L)) {
            if (N92.m4900a(m4648b, 4294967296L)) {
                b = 1;
            } else if (N92.m4900a(m4648b, 8589934592L)) {
                b = 2;
            }
        }
        m35353c(b);
        if (N92.m4900a(M92.m4648b(j), 0L)) {
            return;
        }
        m35354d(M92.m4649c(j));
    }
}
