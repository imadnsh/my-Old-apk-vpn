package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: Cg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8775Cg1 extends AbstractC11040g12 {

    /* renamed from: o */
    public static final byte[] f2132o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p */
    public static final byte[] f2133p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n */
    public boolean f2134n;

    /* renamed from: e */
    public static boolean m1284e(ParsableByteArray parsableByteArray, byte[] bArr) {
        if (parsableByteArray.bytesLeft() < bArr.length) {
            return false;
        }
        int position = parsableByteArray.getPosition();
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.readBytes(bArr2, 0, bArr.length);
        parsableByteArray.setPosition(position);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: b */
    public final long mo1285b(ParsableByteArray parsableByteArray) {
        byte[] data = parsableByteArray.getData();
        return (this.f45348i * AbstractC12586pY0.m33291s(data[0], data.length > 1 ? data[1] : (byte) 0)) / C1848C.MICROS_PER_SECOND;
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: c */
    public final boolean mo1286c(ParsableByteArray parsableByteArray, long j, HU1 hu1) {
        if (m1284e(parsableByteArray, f2132o)) {
            byte[] copyOf = Arrays.copyOf(parsableByteArray.getData(), parsableByteArray.limit());
            int i = copyOf[9] & 255;
            ArrayList m33277e = AbstractC12586pY0.m33277e(copyOf);
            if (((Format) hu1.f5806a) == null) {
                hu1.f5806a = new Format.Builder().setSampleMimeType(MimeTypes.AUDIO_OPUS).setChannelCount(i).setSampleRate(48000).setInitializationData(m33277e).build();
                return true;
            }
        } else {
            if (!m1284e(parsableByteArray, f2133p)) {
                Assertions.checkStateNotNull((Format) hu1.f5806a);
                return false;
            }
            Assertions.checkStateNotNull((Format) hu1.f5806a);
            if (!this.f2134n) {
                this.f2134n = true;
                parsableByteArray.skipBytes(8);
                Metadata m7425a = Up2.m7425a(AbstractC12315ns0.m32844r((String[]) Up2.m7426b(parsableByteArray, false, false).f5026a));
                if (m7425a != null) {
                    hu1.f5806a = ((Format) hu1.f5806a).buildUpon().setMetadata(m7425a.copyWithAppendedEntriesFrom(((Format) hu1.f5806a).metadata)).build();
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: d */
    public final void mo1287d(boolean z) {
        super.mo1287d(z);
        if (z) {
            this.f2134n = false;
        }
    }
}
