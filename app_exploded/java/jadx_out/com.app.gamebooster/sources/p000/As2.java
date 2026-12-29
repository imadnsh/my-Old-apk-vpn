package p000;

import android.text.TextUtils;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class As2 implements InterfaceC12354o50 {

    /* renamed from: i */
    public static final Pattern f610i = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: j */
    public static final Pattern f611j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a */
    public final String f612a;

    /* renamed from: b */
    public final TimestampAdjuster f613b;

    /* renamed from: d */
    public final C1162RP f615d;

    /* renamed from: e */
    public final boolean f616e;

    /* renamed from: f */
    public InterfaceC12846r50 f617f;

    /* renamed from: h */
    public int f619h;

    /* renamed from: c */
    public final ParsableByteArray f614c = new ParsableByteArray();

    /* renamed from: g */
    public byte[] f618g = new byte[1024];

    public As2(String str, TimestampAdjuster timestampAdjuster, C1162RP c1162rp, boolean z) {
        this.f612a = str;
        this.f613b = timestampAdjuster;
        this.f615d = c1162rp;
        this.f616e = z;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        String readLine;
        Assertions.checkNotNull(this.f617f);
        int length = (int) interfaceC12520p50.getLength();
        int i = this.f619h;
        byte[] bArr = this.f618g;
        if (i == bArr.length) {
            this.f618g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f618g;
        int i2 = this.f619h;
        int read = interfaceC12520p50.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            int i3 = this.f619h + read;
            this.f619h = i3;
            if (length == -1 || i3 != length) {
                return 0;
            }
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f618g);
        Bs2.m891c(parsableByteArray);
        String readLine2 = parsableByteArray.readLine();
        long j = 0;
        long j2 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(readLine2)) {
                while (true) {
                    String readLine3 = parsableByteArray.readLine();
                    if (readLine3 == null) {
                        break;
                    }
                    if (Bs2.f1361a.matcher(readLine3).matches()) {
                        do {
                            readLine = parsableByteArray.readLine();
                            if (readLine != null) {
                            }
                        } while (!readLine.isEmpty());
                    } else {
                        Matcher matcher2 = AbstractC14274zs2.f62091a.matcher(readLine3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    m347d(0L);
                    return -1;
                }
                long m890b = Bs2.m890b((String) Assertions.checkNotNull(matcher.group(1)));
                long adjustTsTimestamp = this.f613b.adjustTsTimestamp(TimestampAdjuster.usToWrappedPts((j + m890b) - j2));
                Yc2 m347d = m347d(adjustTsTimestamp - m890b);
                byte[] bArr3 = this.f618g;
                int i4 = this.f619h;
                ParsableByteArray parsableByteArray2 = this.f614c;
                parsableByteArray2.reset(bArr3, i4);
                m347d.mo3879b(parsableByteArray2, this.f619h, 0);
                m347d.mo3878a(adjustTsTimestamp, 1, this.f619h, 0, null);
                return -1;
            }
            if (readLine2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f610i.matcher(readLine2);
                if (!matcher3.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(readLine2), null);
                }
                Matcher matcher4 = f611j.matcher(readLine2);
                if (!matcher4.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(readLine2), null);
                }
                j2 = Bs2.m890b((String) Assertions.checkNotNull(matcher3.group(1)));
                j = TimestampAdjuster.ptsToUs(Long.parseLong((String) Assertions.checkNotNull(matcher4.group(1))));
            }
            readLine2 = parsableByteArray.readLine();
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C6756iO c6756iO = (C6756iO) interfaceC12520p50;
        c6756iO.mo5271a(this.f618g, 0, 6, false);
        byte[] bArr = this.f618g;
        ParsableByteArray parsableByteArray = this.f614c;
        parsableByteArray.reset(bArr, 6);
        Pattern pattern = Bs2.f1361a;
        String readLine = parsableByteArray.readLine();
        if (readLine != null && readLine.startsWith("WEBVTT")) {
            return true;
        }
        c6756iO.mo5271a(this.f618g, 6, 3, false);
        parsableByteArray.reset(this.f618g, 9);
        String readLine2 = parsableByteArray.readLine();
        return readLine2 != null && readLine2.startsWith("WEBVTT");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        throw new IllegalStateException();
    }

    /* renamed from: d */
    public final Yc2 m347d(long j) {
        Yc2 mo4490n = this.f617f.mo4490n(0, 3);
        mo4490n.mo3880c(new Format.Builder().setSampleMimeType(MimeTypes.TEXT_VTT).setLanguage(this.f612a).setSubsampleOffsetUs(j).build());
        this.f617f.mo4489k();
        return mo4490n;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f617f = this.f616e ? new Z22(interfaceC12846r50, this.f615d) : interfaceC12846r50;
        interfaceC12846r50.mo4487h(new C6649gl(C1848C.TIME_UNSET));
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
