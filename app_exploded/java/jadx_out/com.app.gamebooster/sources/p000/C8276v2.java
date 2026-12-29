package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8276v2 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final ParsableBitArray f58781a;

    /* renamed from: b */
    public final ParsableByteArray f58782b;

    /* renamed from: c */
    public final String f58783c;

    /* renamed from: d */
    public final int f58784d;

    /* renamed from: e */
    public String f58785e;

    /* renamed from: f */
    public Yc2 f58786f;

    /* renamed from: g */
    public int f58787g;

    /* renamed from: h */
    public int f58788h;

    /* renamed from: i */
    public boolean f58789i;

    /* renamed from: j */
    public boolean f58790j;

    /* renamed from: k */
    public long f58791k;

    /* renamed from: l */
    public Format f58792l;

    /* renamed from: m */
    public int f58793m;

    /* renamed from: n */
    public long f58794n;

    public C8276v2(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[16]);
        this.f58781a = parsableBitArray;
        this.f58782b = new ParsableByteArray(parsableBitArray.data);
        this.f58787g = 0;
        this.f58788h = 0;
        this.f58789i = false;
        this.f58790j = false;
        this.f58794n = C1848C.TIME_UNSET;
        this.f58783c = str;
        this.f58784d = i;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    public final void mo429a(ParsableByteArray parsableByteArray) {
        Assertions.checkStateNotNull(this.f58786f);
        while (parsableByteArray.bytesLeft() > 0) {
            int i = this.f58787g;
            ParsableByteArray parsableByteArray2 = this.f58782b;
            if (i == 0) {
                while (parsableByteArray.bytesLeft() > 0) {
                    if (this.f58789i) {
                        int readUnsignedByte = parsableByteArray.readUnsignedByte();
                        this.f58789i = readUnsignedByte == 172;
                        if (readUnsignedByte == 64 || readUnsignedByte == 65) {
                            this.f58790j = readUnsignedByte == 65;
                            this.f58787g = 1;
                            parsableByteArray2.getData()[0] = -84;
                            parsableByteArray2.getData()[1] = (byte) (this.f58790j ? 65 : 64);
                            this.f58788h = 2;
                        }
                    } else {
                        this.f58789i = parsableByteArray.readUnsignedByte() == 172;
                    }
                }
            } else if (i == 1) {
                byte[] data = parsableByteArray2.getData();
                int min = Math.min(parsableByteArray.bytesLeft(), 16 - this.f58788h);
                parsableByteArray.readBytes(data, this.f58788h, min);
                int i2 = this.f58788h + min;
                this.f58788h = i2;
                if (i2 == 16) {
                    ParsableBitArray parsableBitArray = this.f58781a;
                    parsableBitArray.setPosition(0);
                    C8343w2 m35634b = AbstractC8406x2.m35634b(parsableBitArray);
                    int i3 = m35634b.f59473a;
                    Format format = this.f58792l;
                    if (format == null || 2 != format.channelCount || i3 != format.sampleRate || !MimeTypes.AUDIO_AC4.equals(format.sampleMimeType)) {
                        Format build = new Format.Builder().setId(this.f58785e).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(2).setSampleRate(i3).setLanguage(this.f58783c).setRoleFlags(this.f58784d).build();
                        this.f58792l = build;
                        this.f58786f.mo3880c(build);
                    }
                    this.f58793m = m35634b.f59474b;
                    this.f58791k = (m35634b.f59475c * C1848C.MICROS_PER_SECOND) / this.f58792l.sampleRate;
                    parsableByteArray2.setPosition(0);
                    this.f58786f.mo3879b(parsableByteArray2, 16, 0);
                    this.f58787g = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(parsableByteArray.bytesLeft(), this.f58793m - this.f58788h);
                this.f58786f.mo3879b(parsableByteArray, min2, 0);
                int i4 = this.f58788h + min2;
                this.f58788h = i4;
                if (i4 == this.f58793m) {
                    Assertions.checkState(this.f58794n != C1848C.TIME_UNSET);
                    this.f58786f.mo3878a(this.f58794n, 1, this.f58793m, 0, null);
                    this.f58794n += this.f58791k;
                    this.f58787g = 0;
                }
            }
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f58787g = 0;
        this.f58788h = 0;
        this.f58789i = false;
        this.f58790j = false;
        this.f58794n = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f58785e = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f58786f = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f58794n = j;
    }
}
