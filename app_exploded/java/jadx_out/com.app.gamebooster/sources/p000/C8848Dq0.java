package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: Dq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8848Dq0 implements InterfaceC7746nZ {

    /* renamed from: b */
    public Yc2 f2953b;

    /* renamed from: c */
    public boolean f2954c;

    /* renamed from: e */
    public int f2956e;

    /* renamed from: f */
    public int f2957f;

    /* renamed from: a */
    public final ParsableByteArray f2952a = new ParsableByteArray(10);

    /* renamed from: d */
    public long f2955d = C1848C.TIME_UNSET;

    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    public final void mo429a(ParsableByteArray parsableByteArray) {
        Assertions.checkStateNotNull(this.f2953b);
        if (this.f2954c) {
            int bytesLeft = parsableByteArray.bytesLeft();
            int i = this.f2957f;
            if (i < 10) {
                int min = Math.min(bytesLeft, 10 - i);
                byte[] data = parsableByteArray.getData();
                int position = parsableByteArray.getPosition();
                ParsableByteArray parsableByteArray2 = this.f2952a;
                System.arraycopy(data, position, parsableByteArray2.getData(), this.f2957f, min);
                if (this.f2957f + min == 10) {
                    parsableByteArray2.setPosition(0);
                    if (73 != parsableByteArray2.readUnsignedByte() || 68 != parsableByteArray2.readUnsignedByte() || 51 != parsableByteArray2.readUnsignedByte()) {
                        Log.m10132w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f2954c = false;
                        return;
                    } else {
                        parsableByteArray2.skipBytes(3);
                        this.f2956e = parsableByteArray2.readSynchSafeInt() + 10;
                    }
                }
            }
            int min2 = Math.min(bytesLeft, this.f2956e - this.f2957f);
            this.f2953b.mo3879b(parsableByteArray, min2, 0);
            this.f2957f += min2;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f2954c = false;
        this.f2955d = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        int i;
        Assertions.checkStateNotNull(this.f2953b);
        if (this.f2954c && (i = this.f2956e) != 0 && this.f2957f == i) {
            Assertions.checkState(this.f2955d != C1848C.TIME_UNSET);
            this.f2953b.mo3878a(this.f2955d, 1, this.f2956e, 0, null);
            this.f2954c = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 5);
        this.f2953b = mo4490n;
        Format.Builder builder = new Format.Builder();
        c1350ul.m7302c();
        mo4490n.mo3880c(builder.setId((String) c1350ul.f15343e).setSampleMimeType(MimeTypes.APPLICATION_ID3).build());
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        if ((i & 4) == 0) {
            return;
        }
        this.f2954c = true;
        this.f2955d = j;
        this.f2956e = 0;
        this.f2957f = 0;
    }
}
