package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;

/* renamed from: Hn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9059Hn1 implements InterfaceC10648df2 {

    /* renamed from: a */
    public final InterfaceC7746nZ f5978a;

    /* renamed from: b */
    public final ParsableBitArray f5979b = new ParsableBitArray(new byte[10]);

    /* renamed from: c */
    public int f5980c = 0;

    /* renamed from: d */
    public int f5981d;

    /* renamed from: e */
    public TimestampAdjuster f5982e;

    /* renamed from: f */
    public boolean f5983f;

    /* renamed from: g */
    public boolean f5984g;

    /* renamed from: h */
    public boolean f5985h;

    /* renamed from: i */
    public int f5986i;

    /* renamed from: j */
    public int f5987j;

    /* renamed from: k */
    public boolean f5988k;

    /* renamed from: l */
    public long f5989l;

    public C9059Hn1(InterfaceC7746nZ interfaceC7746nZ) {
        this.f5978a = interfaceC7746nZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [androidx.media3.common.util.ParsableBitArray] */
    /* JADX WARN: Type inference failed for: r4v0, types: [nZ] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // p000.InterfaceC10648df2
    /* renamed from: a */
    public final void mo3319a(int i, ParsableByteArray parsableByteArray) {
        int i2;
        int i3;
        int i4;
        Assertions.checkStateNotNull(this.f5982e);
        int i5 = i & 1;
        ?? r4 = this.f5978a;
        int i6 = 2;
        ?? r8 = 0;
        if (i5 != 0) {
            int i7 = this.f5980c;
            if (i7 != 0 && i7 != 1) {
                if (i7 == 2) {
                    Log.m10132w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f5987j != -1) {
                        Log.m10132w("PesReader", "Unexpected start indicator: expected " + this.f5987j + " more bytes");
                    }
                    r4.mo431d(parsableByteArray.limit() == 0);
                }
            }
            this.f5980c = 1;
            this.f5981d = 0;
        }
        int i8 = i;
        while (parsableByteArray.bytesLeft() > 0) {
            int i9 = this.f5980c;
            if (i9 != 0) {
                ?? r11 = this.f5979b;
                if (i9 != 1) {
                    if (i9 == i6) {
                        if (m3322d(parsableByteArray, r11.data, Math.min(10, this.f5986i)) && m3322d(parsableByteArray, null, this.f5986i)) {
                            r11.setPosition(r8);
                            this.f5989l = C1848C.TIME_UNSET;
                            if (this.f5983f) {
                                r11.skipBits(4);
                                r11.skipBits(1);
                                r11.skipBits(1);
                                long readBits = (r11.readBits(15) << 15) | (r11.readBits(3) << 30) | r11.readBits(15);
                                r11.skipBits(1);
                                if (!this.f5985h && this.f5984g) {
                                    r11.skipBits(4);
                                    r11.skipBits(1);
                                    r11.skipBits(1);
                                    r11.skipBits(1);
                                    this.f5982e.adjustTsTimestamp((r11.readBits(3) << 30) | (r11.readBits(15) << 15) | r11.readBits(15));
                                    this.f5985h = true;
                                }
                                this.f5989l = this.f5982e.adjustTsTimestamp(readBits);
                            }
                            i8 |= this.f5988k ? 4 : 0;
                            r4.mo433f(i8, this.f5989l);
                            this.f5980c = 3;
                            this.f5981d = 0;
                            r8 = 0;
                            i6 = 2;
                        }
                    } else {
                        if (i9 != 3) {
                            throw new IllegalStateException();
                        }
                        int bytesLeft = parsableByteArray.bytesLeft();
                        int i10 = this.f5987j;
                        int i11 = i10 == -1 ? r8 : bytesLeft - i10;
                        if (i11 > 0) {
                            bytesLeft -= i11;
                            parsableByteArray.setLimit(parsableByteArray.getPosition() + bytesLeft);
                        }
                        r4.mo429a(parsableByteArray);
                        int i12 = this.f5987j;
                        if (i12 != -1) {
                            int i13 = i12 - bytesLeft;
                            this.f5987j = i13;
                            if (i13 == 0) {
                                r4.mo431d(r8);
                                this.f5980c = 1;
                                this.f5981d = r8;
                            }
                        }
                    }
                    i2 = i6;
                    i3 = r8;
                } else {
                    i3 = r8;
                    if (m3322d(parsableByteArray, r11.data, 9)) {
                        r11.setPosition(i3);
                        int readBits2 = r11.readBits(24);
                        if (readBits2 != 1) {
                            GD0.m2535q(readBits2, "Unexpected start code prefix: ", "PesReader");
                            this.f5987j = -1;
                            i4 = 0;
                            i2 = 2;
                        } else {
                            r11.skipBits(8);
                            int readBits3 = r11.readBits(16);
                            r11.skipBits(5);
                            this.f5988k = r11.readBit();
                            i2 = 2;
                            r11.skipBits(2);
                            this.f5983f = r11.readBit();
                            this.f5984g = r11.readBit();
                            r11.skipBits(6);
                            int readBits4 = r11.readBits(8);
                            this.f5986i = readBits4;
                            if (readBits3 == 0) {
                                this.f5987j = -1;
                            } else {
                                int i14 = (readBits3 - 3) - readBits4;
                                this.f5987j = i14;
                                if (i14 < 0) {
                                    Log.m10132w("PesReader", "Found negative packet payload size: " + this.f5987j);
                                    this.f5987j = -1;
                                }
                            }
                            i4 = 2;
                        }
                        this.f5980c = i4;
                        i3 = 0;
                        this.f5981d = 0;
                    } else {
                        i2 = 2;
                    }
                }
            } else {
                i2 = i6;
                i3 = r8;
                parsableByteArray.skipBytes(parsableByteArray.bytesLeft());
            }
            r8 = i3;
            i6 = i2;
        }
    }

    @Override // p000.InterfaceC10648df2
    /* renamed from: b */
    public final void mo3320b(TimestampAdjuster timestampAdjuster, InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        this.f5982e = timestampAdjuster;
        this.f5978a.mo432e(interfaceC12846r50, c1350ul);
    }

    @Override // p000.InterfaceC10648df2
    /* renamed from: c */
    public final void mo3321c() {
        this.f5980c = 0;
        this.f5981d = 0;
        this.f5985h = false;
        this.f5978a.mo430c();
    }

    /* renamed from: d */
    public final boolean m3322d(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.bytesLeft(), i - this.f5981d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.skipBytes(min);
        } else {
            parsableByteArray.readBytes(bArr, this.f5981d, min);
        }
        int i2 = this.f5981d + min;
        this.f5981d = i2;
        return i2 == i;
    }
}
