package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;

/* renamed from: gv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11184gv1 {

    /* renamed from: a */
    public final TimestampAdjuster f45922a;

    /* renamed from: b */
    public final ParsableByteArray f45923b;

    /* renamed from: c */
    public boolean f45924c;

    /* renamed from: d */
    public boolean f45925d;

    /* renamed from: e */
    public boolean f45926e;

    /* renamed from: f */
    public long f45927f;

    /* renamed from: g */
    public long f45928g;

    /* renamed from: h */
    public long f45929h;

    public C11184gv1(int i) {
        switch (i) {
            case 1:
                this.f45922a = new TimestampAdjuster(0L);
                this.f45927f = C1848C.TIME_UNSET;
                this.f45928g = C1848C.TIME_UNSET;
                this.f45929h = C1848C.TIME_UNSET;
                this.f45923b = new ParsableByteArray();
                break;
            default:
                this.f45922a = new TimestampAdjuster(0L);
                this.f45927f = C1848C.TIME_UNSET;
                this.f45928g = C1848C.TIME_UNSET;
                this.f45929h = C1848C.TIME_UNSET;
                this.f45923b = new ParsableByteArray();
                break;
        }
    }

    /* renamed from: b */
    public static int m29865b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: c */
    public static long m29866c(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        if (parsableByteArray.bytesLeft() < 9) {
            return C1848C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.readBytes(bArr, 0, 9);
        parsableByteArray.setPosition(position);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
                }
            }
        }
        return C1848C.TIME_UNSET;
    }

    /* renamed from: a */
    public void m29867a(InterfaceC12520p50 interfaceC12520p50) {
        this.f45923b.reset(Util.EMPTY_BYTE_ARRAY);
        this.f45924c = true;
        interfaceC12520p50.mo5272b();
    }
}
