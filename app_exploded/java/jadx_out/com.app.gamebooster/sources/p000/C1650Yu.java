package p000;

import android.text.SpannableStringBuilder;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.imap.IMAP;

/* renamed from: Yu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1650Yu extends AbstractC1983bv {

    /* renamed from: h */
    public final ParsableByteArray f18887h = new ParsableByteArray();

    /* renamed from: i */
    public final ParsableBitArray f18888i = new ParsableBitArray();

    /* renamed from: j */
    public int f18889j = -1;

    /* renamed from: k */
    public final int f18890k;

    /* renamed from: l */
    public final C1518Wu[] f18891l;

    /* renamed from: m */
    public C1518Wu f18892m;

    /* renamed from: n */
    public List f18893n;

    /* renamed from: o */
    public List f18894o;

    /* renamed from: p */
    public C1583Xu f18895p;

    /* renamed from: q */
    public int f18896q;

    public C1650Yu(int i, List list) {
        this.f18890k = i == -1 ? 1 : i;
        if (list != null) {
            CodecSpecificDataUtil.parseCea708InitializationData(list);
        }
        this.f18891l = new C1518Wu[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f18891l[i2] = new C1518Wu();
        }
        this.f18892m = this.f18891l[0];
    }

    @Override // p000.AbstractC1983bv
    /* renamed from: f */
    public final C6397cv mo7447f() {
        List list = this.f18893n;
        this.f18894o = list;
        return new C6397cv((List) Assertions.checkNotNull(list));
    }

    @Override // p000.AbstractC1983bv, p000.InterfaceC0489HM
    public final void flush() {
        super.flush();
        this.f18893n = null;
        this.f18894o = null;
        this.f18896q = 0;
        this.f18892m = this.f18891l[0];
        m8720l();
        this.f18895p = null;
    }

    @Override // p000.AbstractC1983bv
    /* renamed from: g */
    public final void mo7448g(C1716Zu c1716Zu) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c1716Zu.f7065e);
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.f18887h;
        parsableByteArray.reset(array, limit);
        while (parsableByteArray.bytesLeft() >= 3) {
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int i = readUnsignedByte & 3;
            boolean z = (readUnsignedByte & 4) == 4;
            byte readUnsignedByte2 = (byte) parsableByteArray.readUnsignedByte();
            byte readUnsignedByte3 = (byte) parsableByteArray.readUnsignedByte();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        m8718j();
                        int i2 = (readUnsignedByte2 & 192) >> 6;
                        int i3 = this.f18889j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m8720l();
                            Log.m10132w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f18889j + " current=" + i2);
                        }
                        this.f18889j = i2;
                        int i4 = readUnsignedByte2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        C1583Xu c1583Xu = new C1583Xu(i2, i4);
                        this.f18895p = c1583Xu;
                        byte[] bArr = c1583Xu.f18097b;
                        c1583Xu.f18100e = 1;
                        bArr[0] = readUnsignedByte3;
                    } else {
                        Assertions.checkArgument(i == 2);
                        C1583Xu c1583Xu2 = this.f18895p;
                        if (c1583Xu2 == null) {
                            Log.m10128e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c1583Xu2.f18097b;
                            int i5 = c1583Xu2.f18100e;
                            int i6 = i5 + 1;
                            c1583Xu2.f18100e = i6;
                            bArr2[i5] = readUnsignedByte2;
                            c1583Xu2.f18100e = i5 + 2;
                            bArr2[i6] = readUnsignedByte3;
                        }
                    }
                    C1583Xu c1583Xu3 = this.f18895p;
                    if (c1583Xu3.f18100e == (c1583Xu3.f18099d * 2) - 1) {
                        m8718j();
                    }
                }
            }
        }
    }

    @Override // p000.AbstractC1983bv
    /* renamed from: i */
    public final boolean mo7450i() {
        return this.f18893n != this.f18894o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: j */
    public final void m8718j() {
        char c;
        int i;
        boolean z;
        C1583Xu c1583Xu = this.f18895p;
        if (c1583Xu == null) {
            return;
        }
        int i2 = 2;
        if (c1583Xu.f18100e != (c1583Xu.f18099d * 2) - 1) {
            Log.m10126d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f18895p.f18099d * 2) - 1) + ", but current index is " + this.f18895p.f18100e + " (sequence number " + this.f18895p.f18098c + ");");
        }
        C1583Xu c1583Xu2 = this.f18895p;
        byte[] bArr = c1583Xu2.f18097b;
        int i3 = c1583Xu2.f18100e;
        ParsableBitArray parsableBitArray = this.f18888i;
        parsableBitArray.reset(bArr, i3);
        boolean z2 = false;
        while (true) {
            if (parsableBitArray.bitsLeft() > 0) {
                int i4 = 3;
                int readBits = parsableBitArray.readBits(3);
                int readBits2 = parsableBitArray.readBits(5);
                if (readBits == 7) {
                    parsableBitArray.skipBits(i2);
                    readBits = parsableBitArray.readBits(6);
                    if (readBits < 7) {
                        GD0.m2535q(readBits, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (readBits2 == 0) {
                    if (readBits != 0) {
                        Log.m10132w("Cea708Decoder", "serviceNumber is non-zero (" + readBits + ") when blockSize is 0");
                    }
                } else if (readBits != this.f18890k) {
                    parsableBitArray.skipBytes(readBits2);
                } else {
                    int position = (readBits2 * 8) + parsableBitArray.getPosition();
                    while (parsableBitArray.getPosition() < position) {
                        int readBits3 = parsableBitArray.readBits(8);
                        if (readBits3 != 16) {
                            if (readBits3 <= 31) {
                                if (readBits3 != 0) {
                                    if (readBits3 == i4) {
                                        this.f18893n = m8719k();
                                    } else if (readBits3 != 8) {
                                        switch (readBits3) {
                                            case 12:
                                                m8720l();
                                                break;
                                            case 13:
                                                this.f18892m.m8037a('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (readBits3 < 17 || readBits3 > 23) {
                                                    if (readBits3 < 24 || readBits3 > 31) {
                                                        GD0.m2535q(readBits3, "Invalid C0 command: ", "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        Log.m10132w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + readBits3);
                                                        parsableBitArray.skipBits(16);
                                                        break;
                                                    }
                                                } else {
                                                    Log.m10132w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + readBits3);
                                                    parsableBitArray.skipBits(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.f18892m.f17251b;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i = i2;
                            } else if (readBits3 <= 127) {
                                if (readBits3 == 127) {
                                    this.f18892m.m8037a((char) 9835);
                                } else {
                                    this.f18892m.m8037a((char) (readBits3 & 255));
                                }
                                i = i2;
                                z2 = true;
                            } else {
                                if (readBits3 <= 159) {
                                    C1518Wu[] c1518WuArr = this.f18891l;
                                    switch (readBits3) {
                                        case 128:
                                        case EMPTY_TPAT_ERROR_VALUE:
                                        case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                                        case MRAID_JS_WRITE_FAILED_VALUE:
                                        case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                                        case OMSDK_JS_WRITE_FAILED_VALUE:
                                        case STORE_REGION_CODE_ERROR_VALUE:
                                        case INVALID_CONFIG_RESPONSE_VALUE:
                                            z = true;
                                            int i5 = readBits3 - 128;
                                            if (this.f18896q != i5) {
                                                this.f18896q = i5;
                                                this.f18892m = c1518WuArr[i5];
                                                break;
                                            }
                                            break;
                                        case PRIVACY_URL_ERROR_VALUE:
                                            z = true;
                                            for (int i6 = 1; i6 <= 8; i6++) {
                                                if (parsableBitArray.readBit()) {
                                                    C1518Wu c1518Wu = c1518WuArr[8 - i6];
                                                    c1518Wu.f17250a.clear();
                                                    c1518Wu.f17251b.clear();
                                                    c1518Wu.f17264o = -1;
                                                    c1518Wu.f17265p = -1;
                                                    c1518Wu.f17266q = -1;
                                                    c1518Wu.f17268s = -1;
                                                    c1518Wu.f17270u = 0;
                                                }
                                            }
                                            break;
                                        case TPAT_RETRY_FAILED_VALUE:
                                            for (int i7 = 1; i7 <= 8; i7++) {
                                                if (parsableBitArray.readBit()) {
                                                    c1518WuArr[8 - i7].f17253d = true;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case CONFIG_REFRESH_FAILED_VALUE:
                                            for (int i8 = 1; i8 <= 8; i8++) {
                                                if (parsableBitArray.readBit()) {
                                                    c1518WuArr[8 - i8].f17253d = false;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 139:
                                            for (int i9 = 1; i9 <= 8; i9++) {
                                                if (parsableBitArray.readBit()) {
                                                    c1518WuArr[8 - i9].f17253d = !r1.f17253d;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 140:
                                            for (int i10 = 1; i10 <= 8; i10++) {
                                                if (parsableBitArray.readBit()) {
                                                    c1518WuArr[8 - i10].m8039d();
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 141:
                                            parsableBitArray.skipBits(8);
                                            z = true;
                                            break;
                                        case 142:
                                            z = true;
                                            break;
                                        case IMAP.DEFAULT_PORT /* 143 */:
                                            m8720l();
                                            z = true;
                                            break;
                                        case 144:
                                            int i11 = i2;
                                            if (!this.f18892m.f17252c) {
                                                parsableBitArray.skipBits(16);
                                                z = true;
                                                i4 = 3;
                                                break;
                                            } else {
                                                parsableBitArray.readBits(4);
                                                parsableBitArray.readBits(i11);
                                                parsableBitArray.readBits(i11);
                                                boolean readBit = parsableBitArray.readBit();
                                                boolean readBit2 = parsableBitArray.readBit();
                                                i4 = 3;
                                                parsableBitArray.readBits(3);
                                                parsableBitArray.readBits(3);
                                                this.f18892m.m8040e(readBit, readBit2);
                                                z = true;
                                            }
                                        case 145:
                                            if (this.f18892m.f17252c) {
                                                int m8036c = C1518Wu.m8036c(parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2));
                                                int m8036c2 = C1518Wu.m8036c(parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2));
                                                parsableBitArray.skipBits(2);
                                                C1518Wu.m8036c(parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2), 0);
                                                this.f18892m.m8041f(m8036c, m8036c2);
                                            } else {
                                                parsableBitArray.skipBits(24);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 146:
                                            if (this.f18892m.f17252c) {
                                                parsableBitArray.skipBits(4);
                                                int readBits4 = parsableBitArray.readBits(4);
                                                parsableBitArray.skipBits(2);
                                                parsableBitArray.readBits(6);
                                                C1518Wu c1518Wu2 = this.f18892m;
                                                if (c1518Wu2.f17270u != readBits4) {
                                                    c1518Wu2.m8037a('\n');
                                                }
                                                c1518Wu2.f17270u = readBits4;
                                            } else {
                                                parsableBitArray.skipBits(16);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case FTPReply.FILE_STATUS_OK /* 150 */:
                                        default:
                                            GD0.m2535q(readBits3, "Invalid C1 command: ", "Cea708Decoder");
                                            z = true;
                                            break;
                                        case 151:
                                            if (this.f18892m.f17252c) {
                                                int m8036c3 = C1518Wu.m8036c(parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2));
                                                parsableBitArray.readBits(2);
                                                C1518Wu.m8036c(parsableBitArray.readBits(2), parsableBitArray.readBits(2), parsableBitArray.readBits(2), 0);
                                                parsableBitArray.readBit();
                                                parsableBitArray.readBit();
                                                parsableBitArray.readBits(2);
                                                parsableBitArray.readBits(2);
                                                int readBits5 = parsableBitArray.readBits(2);
                                                parsableBitArray.skipBits(8);
                                                C1518Wu c1518Wu3 = this.f18892m;
                                                c1518Wu3.f17263n = m8036c3;
                                                c1518Wu3.f17260k = readBits5;
                                            } else {
                                                parsableBitArray.skipBits(32);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i12 = readBits3 - 152;
                                            C1518Wu c1518Wu4 = c1518WuArr[i12];
                                            parsableBitArray.skipBits(i2);
                                            boolean readBit3 = parsableBitArray.readBit();
                                            parsableBitArray.skipBits(i2);
                                            int readBits6 = parsableBitArray.readBits(i4);
                                            boolean readBit4 = parsableBitArray.readBit();
                                            int readBits7 = parsableBitArray.readBits(7);
                                            int readBits8 = parsableBitArray.readBits(8);
                                            int readBits9 = parsableBitArray.readBits(4);
                                            int readBits10 = parsableBitArray.readBits(4);
                                            parsableBitArray.skipBits(i2);
                                            parsableBitArray.skipBits(6);
                                            parsableBitArray.skipBits(i2);
                                            int readBits11 = parsableBitArray.readBits(3);
                                            int readBits12 = parsableBitArray.readBits(3);
                                            ArrayList arrayList = c1518Wu4.f17250a;
                                            c1518Wu4.f17252c = true;
                                            c1518Wu4.f17253d = readBit3;
                                            c1518Wu4.f17254e = readBits6;
                                            c1518Wu4.f17255f = readBit4;
                                            c1518Wu4.f17256g = readBits7;
                                            c1518Wu4.f17257h = readBits8;
                                            c1518Wu4.f17258i = readBits9;
                                            int i13 = readBits10 + 1;
                                            if (c1518Wu4.f17259j != i13) {
                                                c1518Wu4.f17259j = i13;
                                                while (true) {
                                                    if (arrayList.size() >= c1518Wu4.f17259j || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (readBits11 != 0 && c1518Wu4.f17261l != readBits11) {
                                                c1518Wu4.f17261l = readBits11;
                                                int i14 = readBits11 - 1;
                                                int i15 = C1518Wu.f17241B[i14];
                                                boolean z3 = C1518Wu.f17240A[i14];
                                                int i16 = C1518Wu.f17248y[i14];
                                                int i17 = C1518Wu.f17249z[i14];
                                                int i18 = C1518Wu.f17247x[i14];
                                                c1518Wu4.f17263n = i15;
                                                c1518Wu4.f17260k = i18;
                                            }
                                            if (readBits12 != 0 && c1518Wu4.f17262m != readBits12) {
                                                c1518Wu4.f17262m = readBits12;
                                                int i19 = readBits12 - 1;
                                                int i20 = C1518Wu.f17243D[i19];
                                                int i21 = C1518Wu.f17242C[i19];
                                                c1518Wu4.m8040e(false, false);
                                                c1518Wu4.m8041f(C1518Wu.f17245v, C1518Wu.f17244E[i19]);
                                            }
                                            if (this.f18896q != i12) {
                                                this.f18896q = i12;
                                                this.f18892m = c1518WuArr[i12];
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                    }
                                } else {
                                    z = true;
                                    if (readBits3 <= 255) {
                                        this.f18892m.m8037a((char) (readBits3 & 255));
                                    } else {
                                        GD0.m2535q(readBits3, "Invalid base command: ", "Cea708Decoder");
                                        i = 2;
                                        c = 7;
                                    }
                                }
                                z2 = z;
                                i = 2;
                                c = 7;
                            }
                            c = 7;
                        } else {
                            int readBits13 = parsableBitArray.readBits(8);
                            if (readBits13 <= 31) {
                                c = 7;
                                if (readBits13 > 7) {
                                    if (readBits13 <= 15) {
                                        parsableBitArray.skipBits(8);
                                    } else if (readBits13 <= 23) {
                                        parsableBitArray.skipBits(16);
                                    } else if (readBits13 <= 31) {
                                        parsableBitArray.skipBits(24);
                                    }
                                }
                            } else {
                                c = 7;
                                if (readBits13 <= 127) {
                                    if (readBits13 == 32) {
                                        this.f18892m.m8037a(' ');
                                    } else if (readBits13 == 33) {
                                        this.f18892m.m8037a((char) 160);
                                    } else if (readBits13 == 37) {
                                        this.f18892m.m8037a((char) 8230);
                                    } else if (readBits13 == 42) {
                                        this.f18892m.m8037a((char) 352);
                                    } else if (readBits13 == 44) {
                                        this.f18892m.m8037a((char) 338);
                                    } else if (readBits13 == 63) {
                                        this.f18892m.m8037a((char) 376);
                                    } else if (readBits13 == 57) {
                                        this.f18892m.m8037a((char) 8482);
                                    } else if (readBits13 == 58) {
                                        this.f18892m.m8037a((char) 353);
                                    } else if (readBits13 == 60) {
                                        this.f18892m.m8037a((char) 339);
                                    } else if (readBits13 != 61) {
                                        switch (readBits13) {
                                            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                                                this.f18892m.m8037a((char) 9608);
                                                break;
                                            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                                                this.f18892m.m8037a((char) 8216);
                                                break;
                                            case 50:
                                                this.f18892m.m8037a((char) 8217);
                                                break;
                                            case AD_REWARD_USER_VALUE:
                                                this.f18892m.m8037a((char) 8220);
                                                break;
                                            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                                                this.f18892m.m8037a((char) 8221);
                                                break;
                                            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                                                this.f18892m.m8037a((char) 8226);
                                                break;
                                            default:
                                                switch (readBits13) {
                                                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                                        this.f18892m.m8037a((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.f18892m.m8037a((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.f18892m.m8037a((char) 8541);
                                                        break;
                                                    case TPAT_ERROR_VALUE:
                                                        this.f18892m.m8037a((char) 8542);
                                                        break;
                                                    case INVALID_ADS_ENDPOINT_VALUE:
                                                        this.f18892m.m8037a((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.f18892m.m8037a((char) 9488);
                                                        break;
                                                    case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                                                        this.f18892m.m8037a((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.f18892m.m8037a((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.f18892m.m8037a((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.f18892m.m8037a((char) 9484);
                                                        break;
                                                    default:
                                                        GD0.m2535q(readBits13, "Invalid G2 character: ", "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.f18892m.m8037a((char) 8480);
                                    }
                                    i = 2;
                                    z2 = true;
                                } else if (readBits13 > 159) {
                                    i = 2;
                                    if (readBits13 <= 255) {
                                        if (readBits13 == 160) {
                                            this.f18892m.m8037a((char) 13252);
                                        } else {
                                            GD0.m2535q(readBits13, "Invalid G3 character: ", "Cea708Decoder");
                                            this.f18892m.m8037a('_');
                                        }
                                        z2 = true;
                                    } else {
                                        GD0.m2535q(readBits13, "Invalid extended command: ", "Cea708Decoder");
                                    }
                                } else if (readBits13 <= 135) {
                                    parsableBitArray.skipBits(32);
                                } else if (readBits13 <= 143) {
                                    parsableBitArray.skipBits(40);
                                } else if (readBits13 <= 159) {
                                    i = 2;
                                    parsableBitArray.skipBits(2);
                                    parsableBitArray.skipBits(parsableBitArray.readBits(6) * 8);
                                }
                            }
                            i = 2;
                        }
                        i2 = i;
                    }
                }
            }
        }
        if (z2) {
            this.f18893n = m8719k();
        }
        this.f18895p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List m8719k() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1650Yu.m8719k():java.util.List");
    }

    /* renamed from: l */
    public final void m8720l() {
        for (int i = 0; i < 8; i++) {
            this.f18891l[i].m8039d();
        }
    }
}
