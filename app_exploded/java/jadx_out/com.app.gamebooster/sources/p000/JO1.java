package p000;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JO1 implements InterfaceC10648df2 {

    /* renamed from: a */
    public final IO1 f7089a;

    /* renamed from: b */
    public final ParsableByteArray f7090b = new ParsableByteArray(32);

    /* renamed from: c */
    public int f7091c;

    /* renamed from: d */
    public int f7092d;

    /* renamed from: e */
    public boolean f7093e;

    /* renamed from: f */
    public boolean f7094f;

    public JO1(IO1 io1) {
        this.f7089a = io1;
    }

    @Override // p000.InterfaceC10648df2
    /* renamed from: a */
    public final void mo3319a(int i, ParsableByteArray parsableByteArray) {
        boolean z = (i & 1) != 0;
        int position = z ? parsableByteArray.getPosition() + parsableByteArray.readUnsignedByte() : -1;
        if (this.f7094f) {
            if (!z) {
                return;
            }
            this.f7094f = false;
            parsableByteArray.setPosition(position);
            this.f7092d = 0;
        }
        while (parsableByteArray.bytesLeft() > 0) {
            int i2 = this.f7092d;
            ParsableByteArray parsableByteArray2 = this.f7090b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int readUnsignedByte = parsableByteArray.readUnsignedByte();
                    parsableByteArray.setPosition(parsableByteArray.getPosition() - 1);
                    if (readUnsignedByte == 255) {
                        this.f7094f = true;
                        return;
                    }
                }
                int min = Math.min(parsableByteArray.bytesLeft(), 3 - this.f7092d);
                parsableByteArray.readBytes(parsableByteArray2.getData(), this.f7092d, min);
                int i3 = this.f7092d + min;
                this.f7092d = i3;
                if (i3 == 3) {
                    parsableByteArray2.setPosition(0);
                    parsableByteArray2.setLimit(3);
                    parsableByteArray2.skipBytes(1);
                    int readUnsignedByte2 = parsableByteArray2.readUnsignedByte();
                    int readUnsignedByte3 = parsableByteArray2.readUnsignedByte();
                    this.f7093e = (readUnsignedByte2 & 128) != 0;
                    this.f7091c = (((readUnsignedByte2 & 15) << 8) | readUnsignedByte3) + 3;
                    int capacity = parsableByteArray2.capacity();
                    int i4 = this.f7091c;
                    if (capacity < i4) {
                        parsableByteArray2.ensureCapacity(Math.min(4098, Math.max(i4, parsableByteArray2.capacity() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(parsableByteArray.bytesLeft(), this.f7091c - this.f7092d);
                parsableByteArray.readBytes(parsableByteArray2.getData(), this.f7092d, min2);
                int i5 = this.f7092d + min2;
                this.f7092d = i5;
                int i6 = this.f7091c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f7093e) {
                        parsableByteArray2.setLimit(i6);
                    } else {
                        if (Util.crc32(parsableByteArray2.getData(), 0, this.f7091c, -1) != 0) {
                            this.f7094f = true;
                            return;
                        }
                        parsableByteArray2.setLimit(this.f7091c - 4);
                    }
                    parsableByteArray2.setPosition(0);
                    this.f7089a.mo1147a(parsableByteArray2);
                    this.f7092d = 0;
                }
            }
        }
    }

    @Override // p000.InterfaceC10648df2
    /* renamed from: b */
    public final void mo3320b(TimestampAdjuster timestampAdjuster, InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        this.f7089a.mo1148b(timestampAdjuster, interfaceC12846r50, c1350ul);
        this.f7094f = true;
    }

    @Override // p000.InterfaceC10648df2
    /* renamed from: c */
    public final void mo3321c() {
        this.f7094f = true;
    }
}
