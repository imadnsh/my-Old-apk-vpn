package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G80 extends AbstractC11040g12 {

    /* renamed from: n */
    public H80 f4788n;

    /* renamed from: o */
    public F80 f4789o;

    @Override // p000.AbstractC11040g12
    /* renamed from: b */
    public final long mo1285b(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.getData()[0] != -1) {
            return -1L;
        }
        int i = (parsableByteArray.getData()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.skipBytes(4);
            parsableByteArray.readUtf8EncodedLong();
        }
        int m10770I = AbstractC10369bv2.m10770I(i, parsableByteArray);
        parsableByteArray.setPosition(0);
        return m10770I;
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: c */
    public final boolean mo1286c(ParsableByteArray parsableByteArray, long j, HU1 hu1) {
        byte[] data = parsableByteArray.getData();
        H80 h80 = this.f4788n;
        if (h80 == null) {
            H80 h802 = new H80(data, 17);
            this.f4788n = h802;
            hu1.f5806a = h802.m2982c(Arrays.copyOfRange(data, 9, parsableByteArray.limit()), null);
            return true;
        }
        byte b = data[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            F80 f80 = this.f4789o;
            if (f80 != null) {
                f80.f4044c = j;
                hu1.f5807b = f80;
            }
            Assertions.checkNotNull((Format) hu1.f5806a);
            return false;
        }
        C9568Qz0 m7495b0 = Uv2.m7495b0(parsableByteArray);
        H80 h803 = new H80(h80.f5487a, h80.f5488b, h80.f5489c, h80.f5490d, h80.f5491e, h80.f5493g, h80.f5494h, h80.f5496j, m7495b0, h80.f5498l);
        this.f4788n = h803;
        F80 f802 = new F80();
        f802.f4042a = h803;
        f802.f4043b = m7495b0;
        f802.f4044c = -1L;
        f802.f4045d = -1L;
        this.f4789o = f802;
        return true;
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: d */
    public final void mo1287d(boolean z) {
        super.mo1287d(z);
        if (z) {
            this.f4788n = null;
            this.f4789o = null;
        }
    }
}
