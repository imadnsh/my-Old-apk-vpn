package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.ironsource.InterfaceC5284s1;
import com.vungle.ads.internal.protos.Sdk;
import org.apache.commons.net.imap.IMAP;
import org.apache.commons.net.telnet.TelnetCommand;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zq2 implements InterfaceC10194ar2 {

    /* renamed from: m */
    public static final int[] f19627m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n */
    public static final int[] f19628n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, IMAP.DEFAULT_PORT, 157, 173, 190, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, TelnetCommand.f54354DO, 279, 307, 337, 371, InterfaceC5284s1.a.b.f37203h, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a */
    public final InterfaceC12846r50 f19629a;

    /* renamed from: b */
    public final Yc2 f19630b;

    /* renamed from: c */
    public final C1970bj f19631c;

    /* renamed from: d */
    public final int f19632d;

    /* renamed from: e */
    public final byte[] f19633e;

    /* renamed from: f */
    public final ParsableByteArray f19634f;

    /* renamed from: g */
    public final int f19635g;

    /* renamed from: h */
    public final Format f19636h;

    /* renamed from: i */
    public int f19637i;

    /* renamed from: j */
    public long f19638j;

    /* renamed from: k */
    public int f19639k;

    /* renamed from: l */
    public long f19640l;

    public Zq2(InterfaceC12846r50 interfaceC12846r50, Yc2 yc2, C1970bj c1970bj) {
        this.f19629a = interfaceC12846r50;
        this.f19630b = yc2;
        this.f19631c = c1970bj;
        int i = c1970bj.f21964c;
        int max = Math.max(1, i / 10);
        this.f19635g = max;
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) c1970bj.f21967f);
        parsableByteArray.readLittleEndianUnsignedShort();
        int readLittleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
        this.f19632d = readLittleEndianUnsignedShort;
        int i2 = c1970bj.f21963b;
        int i3 = c1970bj.f21965d;
        int i4 = (((i3 - (i2 * 4)) * 8) / (c1970bj.f21966e * i2)) + 1;
        if (readLittleEndianUnsignedShort != i4) {
            throw ParserException.createForMalformedContainer("Expected frames per block: " + i4 + "; got: " + readLittleEndianUnsignedShort, null);
        }
        int ceilDivide = Util.ceilDivide(max, readLittleEndianUnsignedShort);
        this.f19633e = new byte[ceilDivide * i3];
        this.f19634f = new ParsableByteArray(readLittleEndianUnsignedShort * 2 * i2 * ceilDivide);
        int i5 = ((i3 * i) * 8) / readLittleEndianUnsignedShort;
        this.f19636h = new Format.Builder().setSampleMimeType(MimeTypes.AUDIO_RAW).setAverageBitrate(i5).setPeakBitrate(i5).setMaxInputSize(max * 2 * i2).setChannelCount(i2).setSampleRate(i).setPcmEncoding(2).build();
    }

    @Override // p000.InterfaceC10194ar2
    /* renamed from: a */
    public final void mo9076a(int i, long j) {
        this.f19629a.mo4487h(new C10847er2(this.f19631c, this.f19632d, i, j));
        this.f19630b.mo3880c(this.f19636h);
    }

    @Override // p000.InterfaceC10194ar2
    /* renamed from: b */
    public final void mo9077b(long j) {
        this.f19637i = 0;
        this.f19638j = j;
        this.f19639k = 0;
        this.f19640l = 0L;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0047 A[ADDED_TO_REGION, EDGE_INSN: B:48:0x0047->B:14:0x0047 BREAK  A[LOOP:0: B:5:0x0025->B:11:0x0041], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003e -> B:3:0x0022). Please report as a decompilation issue!!! */
    @Override // p000.InterfaceC10194ar2
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo9078c(p000.InterfaceC12520p50 r25, long r26) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Zq2.mo9078c(p50, long):boolean");
    }

    /* renamed from: d */
    public final void m9079d(int i) {
        long j = this.f19638j;
        long j2 = this.f19640l;
        C1970bj c1970bj = this.f19631c;
        long scaleLargeTimestamp = j + Util.scaleLargeTimestamp(j2, C1848C.MICROS_PER_SECOND, c1970bj.f21964c);
        int i2 = i * 2 * c1970bj.f21963b;
        this.f19630b.mo3878a(scaleLargeTimestamp, 1, i2, this.f19639k - i2, null);
        this.f19640l += i;
        this.f19639k -= i2;
    }
}
