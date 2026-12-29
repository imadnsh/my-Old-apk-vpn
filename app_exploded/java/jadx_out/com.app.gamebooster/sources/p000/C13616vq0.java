package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Map;

/* renamed from: vq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13616vq0 implements InterfaceC0955OJ {

    /* renamed from: a */
    public final InterfaceC0955OJ f59364a;

    /* renamed from: b */
    public final int f59365b;

    /* renamed from: c */
    public final C9933Xs1 f59366c;

    /* renamed from: d */
    public final byte[] f59367d;

    /* renamed from: e */
    public int f59368e;

    public C13616vq0(InterfaceC0955OJ interfaceC0955OJ, int i, C9933Xs1 c9933Xs1) {
        Assertions.checkArgument(i > 0);
        this.f59364a = interfaceC0955OJ;
        this.f59365b = i;
        this.f59366c = c9933Xs1;
        this.f59367d = new byte[1];
        this.f59368e = i;
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f59364a.addTransferListener(interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        return this.f59364a.getResponseHeaders();
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f59364a.getUri();
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.f59368e;
        InterfaceC0955OJ interfaceC0955OJ = this.f59364a;
        if (i3 == 0) {
            byte[] bArr2 = this.f59367d;
            if (interfaceC0955OJ.read(bArr2, 0, 1) != -1) {
                int i4 = (bArr2[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr3 = new byte[i4];
                    int i5 = i4;
                    int i6 = 0;
                    while (i5 > 0) {
                        int read = interfaceC0955OJ.read(bArr3, i6, i5);
                        if (read != -1) {
                            i6 += read;
                            i5 -= read;
                        }
                    }
                    while (i4 > 0 && bArr3[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr3, i4);
                        C9933Xs1 c9933Xs1 = this.f59366c;
                        long max = !c9933Xs1.f18055l ? c9933Xs1.f18052i : Math.max(c9933Xs1.f18056m.m10752w(true), c9933Xs1.f18052i);
                        int bytesLeft = parsableByteArray.bytesLeft();
                        Yc2 yc2 = (Yc2) Assertions.checkNotNull(c9933Xs1.f18054k);
                        yc2.mo3879b(parsableByteArray, bytesLeft, 0);
                        yc2.mo3878a(max, 1, bytesLeft, 0, null);
                        c9933Xs1.f18055l = true;
                    }
                }
                this.f59368e = this.f59365b;
            }
            return -1;
        }
        int read2 = interfaceC0955OJ.read(bArr, i, Math.min(this.f59368e, i2));
        if (read2 != -1) {
            this.f59368e -= read2;
        }
        return read2;
    }
}
