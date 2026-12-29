package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YO0 implements InterfaceC6584fl {

    /* renamed from: a */
    public final AbstractC12315ns0 f18519a;

    /* renamed from: b */
    public final int f18520b;

    public YO0(int i, C11081gG1 c11081gG1) {
        this.f18520b = i;
        this.f18519a = c11081gG1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static YO0 m8598b(int i, ParsableByteArray parsableByteArray) {
        InterfaceC6584fl c10224b12;
        String str;
        int i2;
        int i3 = 4;
        Cg2.m1353y(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int limit = parsableByteArray.limit();
        int i4 = 0;
        int i5 = -2;
        int i6 = 0;
        while (parsableByteArray.bytesLeft() > 8) {
            int readLittleEndianInt = parsableByteArray.readLittleEndianInt();
            int position = parsableByteArray.getPosition() + parsableByteArray.readLittleEndianInt();
            parsableByteArray.setLimit(position);
            if (readLittleEndianInt != 1414744396) {
                C7490jl c7490jl = null;
                switch (readLittleEndianInt) {
                    case 1718776947:
                        if (i5 == 2) {
                            parsableByteArray.skipBytes(i3);
                            int readLittleEndianInt2 = parsableByteArray.readLittleEndianInt();
                            int readLittleEndianInt3 = parsableByteArray.readLittleEndianInt();
                            parsableByteArray.skipBytes(i3);
                            int readLittleEndianInt4 = parsableByteArray.readLittleEndianInt();
                            switch (readLittleEndianInt4) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = MimeTypes.VIDEO_MP42;
                                    break;
                                case 859066445:
                                    str = MimeTypes.VIDEO_MP43;
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = MimeTypes.VIDEO_MJPEG;
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                Format.Builder builder = new Format.Builder();
                                builder.setWidth(readLittleEndianInt2).setHeight(readLittleEndianInt3).setSampleMimeType(str);
                                c10224b12 = new C10224b12(builder.build());
                                break;
                            } else {
                                GD0.m2535q(readLittleEndianInt4, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                c10224b12 = c7490jl;
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int readLittleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                                String str2 = readLittleEndianUnsignedShort != 1 ? readLittleEndianUnsignedShort != 85 ? readLittleEndianUnsignedShort != 255 ? readLittleEndianUnsignedShort != 8192 ? readLittleEndianUnsignedShort != 8193 ? null : MimeTypes.AUDIO_DTS : MimeTypes.AUDIO_AC3 : MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_MPEG : MimeTypes.AUDIO_RAW;
                                if (str2 != null) {
                                    int readLittleEndianUnsignedShort2 = parsableByteArray.readLittleEndianUnsignedShort();
                                    int readLittleEndianInt5 = parsableByteArray.readLittleEndianInt();
                                    parsableByteArray.skipBytes(6);
                                    int pcmEncoding = Util.getPcmEncoding(parsableByteArray.readLittleEndianUnsignedShort());
                                    int readLittleEndianUnsignedShort3 = parsableByteArray.bytesLeft() > 0 ? parsableByteArray.readLittleEndianUnsignedShort() : i4;
                                    byte[] bArr = new byte[readLittleEndianUnsignedShort3];
                                    parsableByteArray.readBytes(bArr, i4, readLittleEndianUnsignedShort3);
                                    Format.Builder builder2 = new Format.Builder();
                                    builder2.setSampleMimeType(str2).setChannelCount(readLittleEndianUnsignedShort2).setSampleRate(readLittleEndianInt5);
                                    if (MimeTypes.AUDIO_RAW.equals(str2) && pcmEncoding != 0) {
                                        builder2.setPcmEncoding(pcmEncoding);
                                    }
                                    if (MimeTypes.AUDIO_AAC.equals(str2) && readLittleEndianUnsignedShort3 > 0) {
                                        builder2.setInitializationData(AbstractC12315ns0.m32846u(bArr));
                                    }
                                    c10224b12 = new C10224b12(builder2.build());
                                    break;
                                } else {
                                    GD0.m2535q(readLittleEndianUnsignedShort, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                Log.m10132w("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Util.getTrackTypeString(i5));
                            }
                            c10224b12 = c7490jl;
                        }
                    case 1751742049:
                        int readLittleEndianInt6 = parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(8);
                        int readLittleEndianInt7 = parsableByteArray.readLittleEndianInt();
                        int readLittleEndianInt8 = parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(i3);
                        parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(12);
                        c10224b12 = new C6778il(readLittleEndianInt6, readLittleEndianInt7, readLittleEndianInt8);
                        break;
                    case 1752331379:
                        int readLittleEndianInt9 = parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(12);
                        parsableByteArray.readLittleEndianInt();
                        int readLittleEndianInt10 = parsableByteArray.readLittleEndianInt();
                        int readLittleEndianInt11 = parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(i3);
                        int readLittleEndianInt12 = parsableByteArray.readLittleEndianInt();
                        int readLittleEndianInt13 = parsableByteArray.readLittleEndianInt();
                        parsableByteArray.skipBytes(8);
                        c7490jl = new C7490jl(readLittleEndianInt9, readLittleEndianInt10, readLittleEndianInt11, readLittleEndianInt12, readLittleEndianInt13);
                        c10224b12 = c7490jl;
                        break;
                    case 1852994675:
                        c10224b12 = new C10714e12(parsableByteArray.readString(parsableByteArray.bytesLeft()));
                        break;
                    default:
                        c10224b12 = c7490jl;
                        break;
                }
            } else {
                c10224b12 = m8598b(parsableByteArray.readLittleEndianInt(), parsableByteArray);
            }
            if (c10224b12 != null) {
                if (c10224b12.getType() == 1752331379) {
                    int i7 = ((C7490jl) c10224b12).f50313a;
                    if (i7 == 1935960438) {
                        i5 = 2;
                    } else if (i7 != 1935963489) {
                        if (i7 != 1937012852) {
                            Log.m10132w("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i7));
                            i2 = -1;
                        } else {
                            i2 = 3;
                        }
                        i5 = i2;
                    } else {
                        i5 = 1;
                    }
                }
                int i8 = i6 + 1;
                if (objArr.length < i8) {
                    objArr = Arrays.copyOf(objArr, AbstractC10848es0.m29207e(objArr.length, i8));
                }
                objArr[i6] = c10224b12;
                i6 = i8;
            }
            parsableByteArray.setPosition(position);
            parsableByteArray.setLimit(limit);
            i3 = 4;
            i4 = 0;
        }
        return new YO0(i, AbstractC12315ns0.m32840m(i6, objArr));
    }

    /* renamed from: a */
    public final InterfaceC6584fl m8599a(Class cls) {
        C11663js0 listIterator = this.f18519a.listIterator(0);
        while (listIterator.hasNext()) {
            InterfaceC6584fl interfaceC6584fl = (InterfaceC6584fl) listIterator.next();
            if (interfaceC6584fl.getClass() == cls) {
                return interfaceC6584fl;
            }
        }
        return null;
    }

    @Override // p000.InterfaceC6584fl
    public final int getType() {
        return this.f18520b;
    }
}
