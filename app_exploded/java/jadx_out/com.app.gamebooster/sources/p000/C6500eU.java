package p000;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import java.io.EOFException;

/* renamed from: eU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6500eU implements Yc2 {

    /* renamed from: a */
    public final byte[] f44112a = new byte[4096];

    @Override // p000.Yc2
    /* renamed from: a */
    public final void mo3878a(long j, int i, int i2, int i3, Xc2 xc2) {
    }

    @Override // p000.Yc2
    /* renamed from: b */
    public final void mo3879b(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.skipBytes(i);
    }

    @Override // p000.Yc2
    /* renamed from: c */
    public final void mo3880c(Format format) {
    }

    @Override // p000.Yc2
    /* renamed from: d */
    public final int mo3881d(DataReader dataReader, int i, boolean z) {
        byte[] bArr = this.f44112a;
        int read = dataReader.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }
}
