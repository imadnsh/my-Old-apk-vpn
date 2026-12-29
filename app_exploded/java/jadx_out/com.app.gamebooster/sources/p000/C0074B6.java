package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.Collections;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: B6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0074B6 implements InterfaceC7746nZ {

    /* renamed from: w */
    public static final byte[] f825w = {73, 68, 51};

    /* renamed from: a */
    public final boolean f826a;

    /* renamed from: d */
    public final String f829d;

    /* renamed from: e */
    public final int f830e;

    /* renamed from: f */
    public String f831f;

    /* renamed from: g */
    public Yc2 f832g;

    /* renamed from: h */
    public Yc2 f833h;

    /* renamed from: l */
    public boolean f837l;

    /* renamed from: m */
    public boolean f838m;

    /* renamed from: p */
    public int f841p;

    /* renamed from: q */
    public boolean f842q;

    /* renamed from: s */
    public int f844s;

    /* renamed from: u */
    public Yc2 f846u;

    /* renamed from: v */
    public long f847v;

    /* renamed from: b */
    public final ParsableBitArray f827b = new ParsableBitArray(new byte[7]);

    /* renamed from: c */
    public final ParsableByteArray f828c = new ParsableByteArray(Arrays.copyOf(f825w, 10));

    /* renamed from: i */
    public int f834i = 0;

    /* renamed from: j */
    public int f835j = 0;

    /* renamed from: k */
    public int f836k = 256;

    /* renamed from: n */
    public int f839n = -1;

    /* renamed from: o */
    public int f840o = -1;

    /* renamed from: r */
    public long f843r = C1848C.TIME_UNSET;

    /* renamed from: t */
    public long f845t = C1848C.TIME_UNSET;

    public C0074B6(int i, String str, boolean z) {
        this.f826a = z;
        this.f829d = str;
        this.f830e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    public final void mo429a(ParsableByteArray parsableByteArray) {
        int i;
        int i2;
        byte b;
        char c;
        ?? r4;
        int i3;
        char c2;
        char c3;
        int i4;
        Assertions.checkNotNull(this.f832g);
        Util.castNonNull(this.f846u);
        Util.castNonNull(this.f833h);
        while (parsableByteArray.bytesLeft() > 0) {
            int i5 = this.f834i;
            char c4 = 65535;
            ParsableByteArray parsableByteArray2 = this.f828c;
            int i6 = 3;
            ParsableBitArray parsableBitArray = this.f827b;
            int i7 = 4;
            int i8 = 1;
            if (i5 == 0) {
                byte[] data = parsableByteArray.getData();
                int position = parsableByteArray.getPosition();
                int limit = parsableByteArray.limit();
                while (true) {
                    if (position >= limit) {
                        parsableByteArray.setPosition(position);
                        break;
                    }
                    i = position + 1;
                    i2 = i6;
                    b = data[position];
                    int i9 = b & 255;
                    if (this.f836k != 512 || (((65280 | ((((byte) i9) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        c = c4;
                        r4 = i8;
                    } else {
                        if (this.f838m) {
                            break;
                        }
                        int i10 = position - 1;
                        parsableByteArray.setPosition(position);
                        byte[] bArr = parsableBitArray.data;
                        if (parsableByteArray.bytesLeft() >= i8) {
                            parsableByteArray.readBytes(bArr, 0, i8);
                            parsableBitArray.setPosition(i7);
                            int readBits = parsableBitArray.readBits(i8);
                            int i11 = this.f839n;
                            if (i11 == -1 || readBits == i11) {
                                if (this.f840o != -1) {
                                    byte[] bArr2 = parsableBitArray.data;
                                    if (parsableByteArray.bytesLeft() < i8) {
                                        break;
                                    }
                                    parsableByteArray.readBytes(bArr2, 0, i8);
                                    parsableBitArray.setPosition(2);
                                    i4 = 4;
                                    if (parsableBitArray.readBits(4) == this.f840o) {
                                        parsableByteArray.setPosition(i);
                                    }
                                } else {
                                    i4 = 4;
                                }
                                byte[] bArr3 = parsableBitArray.data;
                                if (parsableByteArray.bytesLeft() >= i4) {
                                    parsableByteArray.readBytes(bArr3, 0, i4);
                                    parsableBitArray.setPosition(14);
                                    int readBits2 = parsableBitArray.readBits(13);
                                    if (readBits2 >= 7) {
                                        byte[] data2 = parsableByteArray.getData();
                                        int limit2 = parsableByteArray.limit();
                                        int i12 = i10 + readBits2;
                                        if (i12 < limit2) {
                                            byte b2 = data2[i12];
                                            c = 65535;
                                            if (b2 != -1) {
                                                if (b2 == 73) {
                                                    int i13 = i12 + 1;
                                                    if (i13 != limit2) {
                                                        if (data2[i13] == 68) {
                                                            int i14 = i12 + 2;
                                                            if (i14 != limit2) {
                                                                if (data2[i14] == 51) {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i15 = i12 + 1;
                                                if (i15 != limit2) {
                                                    byte b3 = data2[i15];
                                                    if ((((65280 | ((b3 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b3 & 8) >> 3) == readBits) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                c = 65535;
                            }
                            r4 = true;
                        }
                        c = 65535;
                        r4 = true;
                    }
                    int i16 = this.f836k;
                    int i17 = i9 | i16;
                    if (i17 == 329) {
                        i3 = 3;
                        c2 = 256;
                        c3 = 2;
                        this.f836k = 768;
                    } else if (i17 == 511) {
                        i3 = 3;
                        c2 = 256;
                        c3 = 2;
                        this.f836k = 512;
                    } else if (i17 == 836) {
                        i3 = 3;
                        c2 = 256;
                        c3 = 2;
                        this.f836k = 1024;
                    } else {
                        if (i17 == 1075) {
                            this.f834i = 2;
                            this.f835j = 3;
                            this.f844s = 0;
                            parsableByteArray2.setPosition(0);
                            parsableByteArray.setPosition(i);
                            break;
                        }
                        c2 = 256;
                        if (i16 != 256) {
                            this.f836k = 256;
                            i3 = 3;
                            c3 = 2;
                            i8 = r4;
                            i6 = i3;
                            c4 = c;
                            i7 = 4;
                        } else {
                            i3 = 3;
                            c3 = 2;
                        }
                    }
                    position = i;
                    i8 = r4;
                    i6 = i3;
                    c4 = c;
                    i7 = 4;
                }
                this.f841p = (b & 8) >> 3;
                this.f837l = (b & 1) == 0;
                if (this.f838m) {
                    this.f834i = i2;
                    this.f835j = 0;
                } else {
                    this.f834i = 1;
                    this.f835j = 0;
                }
                parsableByteArray.setPosition(i);
            } else if (i5 != 1) {
                if (i5 == 2) {
                    byte[] data3 = parsableByteArray2.getData();
                    int min = Math.min(parsableByteArray.bytesLeft(), 10 - this.f835j);
                    parsableByteArray.readBytes(data3, this.f835j, min);
                    int i18 = this.f835j + min;
                    this.f835j = i18;
                    if (i18 == 10) {
                        this.f833h.mo3879b(parsableByteArray2, 10, 0);
                        parsableByteArray2.setPosition(6);
                        Yc2 yc2 = this.f833h;
                        int readSynchSafeInt = parsableByteArray2.readSynchSafeInt() + 10;
                        this.f834i = 4;
                        this.f835j = 10;
                        this.f846u = yc2;
                        this.f847v = 0L;
                        this.f844s = readSynchSafeInt;
                    }
                } else if (i5 == 3) {
                    int i19 = this.f837l ? 7 : 5;
                    byte[] bArr4 = parsableBitArray.data;
                    int min2 = Math.min(parsableByteArray.bytesLeft(), i19 - this.f835j);
                    parsableByteArray.readBytes(bArr4, this.f835j, min2);
                    int i20 = this.f835j + min2;
                    this.f835j = i20;
                    if (i20 == i19) {
                        parsableBitArray.setPosition(0);
                        if (this.f842q) {
                            parsableBitArray.skipBits(10);
                        } else {
                            int readBits3 = parsableBitArray.readBits(2) + 1;
                            if (readBits3 != 2) {
                                Log.m10132w("AdtsReader", "Detected audio object type: " + readBits3 + ", but assuming AAC LC.");
                                readBits3 = 2;
                            }
                            parsableBitArray.skipBits(5);
                            int readBits4 = parsableBitArray.readBits(3);
                            int i21 = this.f840o;
                            byte[] bArr5 = {(byte) (((readBits3 << 3) & TelnetCommand.f54356EL) | ((i21 >> 1) & 7)), (byte) (((readBits4 << 3) & 120) | ((i21 << 7) & 128))};
                            C7930q m4361Q = LV1.m4361Q(new ParsableBitArray(bArr5), false);
                            Format build = new Format.Builder().setId(this.f831f).setSampleMimeType(MimeTypes.AUDIO_AAC).setCodecs(m4361Q.f55244a).setChannelCount(m4361Q.f55246c).setSampleRate(m4361Q.f55245b).setInitializationData(Collections.singletonList(bArr5)).setLanguage(this.f829d).setRoleFlags(this.f830e).build();
                            this.f843r = 1024000000 / build.sampleRate;
                            this.f832g.mo3880c(build);
                            this.f842q = true;
                        }
                        parsableBitArray.skipBits(4);
                        int readBits5 = parsableBitArray.readBits(13);
                        int i22 = readBits5 - 7;
                        if (this.f837l) {
                            i22 = readBits5 - 9;
                        }
                        Yc2 yc22 = this.f832g;
                        long j = this.f843r;
                        this.f834i = 4;
                        this.f835j = 0;
                        this.f846u = yc22;
                        this.f847v = j;
                        this.f844s = i22;
                    }
                } else {
                    if (i5 != 4) {
                        throw new IllegalStateException();
                    }
                    int min3 = Math.min(parsableByteArray.bytesLeft(), this.f844s - this.f835j);
                    this.f846u.mo3879b(parsableByteArray, min3, 0);
                    int i23 = this.f835j + min3;
                    this.f835j = i23;
                    if (i23 == this.f844s) {
                        Assertions.checkState(this.f845t != C1848C.TIME_UNSET);
                        this.f846u.mo3878a(this.f845t, 1, this.f844s, 0, null);
                        this.f845t += this.f847v;
                        this.f834i = 0;
                        this.f835j = 0;
                        this.f836k = 256;
                    }
                }
            } else if (parsableByteArray.bytesLeft() != 0) {
                parsableBitArray.data[0] = parsableByteArray.getData()[parsableByteArray.getPosition()];
                parsableBitArray.setPosition(2);
                int readBits6 = parsableBitArray.readBits(4);
                int i24 = this.f840o;
                if (i24 == -1 || readBits6 == i24) {
                    if (!this.f838m) {
                        this.f838m = true;
                        this.f839n = this.f841p;
                        this.f840o = readBits6;
                    }
                    this.f834i = 3;
                    this.f835j = 0;
                } else {
                    this.f838m = false;
                    this.f834i = 0;
                    this.f835j = 0;
                    this.f836k = 256;
                }
            }
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f845t = C1848C.TIME_UNSET;
        this.f838m = false;
        this.f834i = 0;
        this.f835j = 0;
        this.f836k = 256;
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
        this.f831f = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
        this.f832g = mo4490n;
        this.f846u = mo4490n;
        if (!this.f826a) {
            this.f833h = new C6500eU();
            return;
        }
        c1350ul.m7301b();
        c1350ul.m7302c();
        Yc2 mo4490n2 = interfaceC12846r50.mo4490n(c1350ul.f15341c, 5);
        this.f833h = mo4490n2;
        Format.Builder builder = new Format.Builder();
        c1350ul.m7302c();
        mo4490n2.mo3880c(builder.setId((String) c1350ul.f15343e).setSampleMimeType(MimeTypes.APPLICATION_ID3).build());
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f845t = j;
    }
}
