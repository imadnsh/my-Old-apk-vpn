package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.io.EOFException;

/* renamed from: Bd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8715Bd1 {

    /* renamed from: a */
    public final C8769Cd1 f1186a = new C8769Cd1();

    /* renamed from: b */
    public final ParsableByteArray f1187b = new ParsableByteArray(new byte[65025], 0);

    /* renamed from: c */
    public int f1188c = -1;

    /* renamed from: d */
    public int f1189d;

    /* renamed from: e */
    public boolean f1190e;

    /* renamed from: a */
    public final int m705a(int i) {
        int i2;
        int i3 = 0;
        this.f1189d = 0;
        do {
            int i4 = this.f1189d;
            int i5 = i + i4;
            C8769Cd1 c8769Cd1 = this.f1186a;
            if (i5 >= c8769Cd1.f2100c) {
                break;
            }
            int[] iArr = c8769Cd1.f2103f;
            this.f1189d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: b */
    public final boolean m706b(InterfaceC12520p50 interfaceC12520p50) {
        int i;
        Assertions.checkState(interfaceC12520p50 != null);
        boolean z = this.f1190e;
        ParsableByteArray parsableByteArray = this.f1187b;
        if (z) {
            this.f1190e = false;
            parsableByteArray.reset(0);
        }
        while (!this.f1190e) {
            int i2 = this.f1188c;
            C8769Cd1 c8769Cd1 = this.f1186a;
            if (i2 < 0) {
                if (c8769Cd1.m1268b(interfaceC12520p50, -1L) && c8769Cd1.m1267a(interfaceC12520p50, true)) {
                    int i3 = c8769Cd1.f2101d;
                    if ((c8769Cd1.f2098a & 1) == 1 && parsableByteArray.limit() == 0) {
                        i3 += m705a(0);
                        i = this.f1189d;
                    } else {
                        i = 0;
                    }
                    try {
                        interfaceC12520p50.mo5279i(i3);
                        this.f1188c = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int m705a = m705a(this.f1188c);
            int i4 = this.f1188c + this.f1189d;
            if (m705a > 0) {
                parsableByteArray.ensureCapacity(parsableByteArray.limit() + m705a);
                try {
                    interfaceC12520p50.readFully(parsableByteArray.getData(), parsableByteArray.limit(), m705a);
                    parsableByteArray.setLimit(parsableByteArray.limit() + m705a);
                    this.f1190e = c8769Cd1.f2103f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i4 == c8769Cd1.f2100c) {
                i4 = -1;
            }
            this.f1188c = i4;
        }
        return true;
    }
}
