package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.util.Arrays;

/* renamed from: B7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0075B7 implements InterfaceC12354o50 {

    /* renamed from: o */
    public static final int[] f850o;

    /* renamed from: r */
    public static final int f853r;

    /* renamed from: b */
    public boolean f855b;

    /* renamed from: c */
    public long f856c;

    /* renamed from: d */
    public int f857d;

    /* renamed from: e */
    public int f858e;

    /* renamed from: f */
    public boolean f859f;

    /* renamed from: h */
    public int f861h;

    /* renamed from: i */
    public long f862i;

    /* renamed from: j */
    public InterfaceC12846r50 f863j;

    /* renamed from: k */
    public Yc2 f864k;

    /* renamed from: l */
    public VO1 f865l;

    /* renamed from: m */
    public boolean f866m;

    /* renamed from: n */
    public static final int[] f849n = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: p */
    public static final byte[] f851p = Util.getUtf8Bytes("#!AMR\n");

    /* renamed from: q */
    public static final byte[] f852q = Util.getUtf8Bytes("#!AMR-WB\n");

    /* renamed from: a */
    public final byte[] f854a = new byte[1];

    /* renamed from: g */
    public int f860g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f850o = iArr;
        f853r = iArr[8];
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        Assertions.checkStateNotNull(this.f864k);
        Util.castNonNull(this.f863j);
        if (interfaceC12520p50.getPosition() == 0 && !m446f(interfaceC12520p50)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        if (!this.f866m) {
            this.f866m = true;
            boolean z = this.f855b;
            this.f864k.mo3880c(new Format.Builder().setSampleMimeType(z ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).setMaxInputSize(f853r).setChannelCount(1).setSampleRate(z ? 16000 : 8000).build());
        }
        int i = -1;
        if (this.f858e == 0) {
            try {
                int m445d = m445d(interfaceC12520p50);
                this.f857d = m445d;
                this.f858e = m445d;
                if (this.f860g == -1) {
                    interfaceC12520p50.getPosition();
                    this.f860g = this.f857d;
                }
                if (this.f860g == this.f857d) {
                    this.f861h++;
                }
            } catch (EOFException unused) {
            }
        }
        int mo3881d = this.f864k.mo3881d(interfaceC12520p50, this.f858e, true);
        if (mo3881d != -1) {
            int i2 = this.f858e - mo3881d;
            this.f858e = i2;
            if (i2 <= 0) {
                this.f864k.mo3878a(this.f862i + this.f856c, 1, this.f857d, 0, null);
                this.f856c += 20000;
            }
            i = 0;
        }
        interfaceC12520p50.getLength();
        if (!this.f859f) {
            C6649gl c6649gl = new C6649gl(C1848C.TIME_UNSET);
            this.f865l = c6649gl;
            this.f863j.mo4487h(c6649gl);
            this.f859f = true;
        }
        return i;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        return m446f(interfaceC12520p50);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f856c = 0L;
        this.f857d = 0;
        this.f858e = 0;
        if (j != 0) {
            VO1 vo1 = this.f865l;
            if (vo1 instanceof C0478HD) {
                this.f862i = (Math.max(0L, j - ((C0478HD) vo1).f5570b) * 8000000) / r0.f5573e;
                return;
            }
        }
        this.f862i = 0L;
    }

    /* renamed from: d */
    public final int m445d(InterfaceC12520p50 interfaceC12520p50) {
        boolean z;
        interfaceC12520p50.mo5272b();
        byte[] bArr = this.f854a;
        interfaceC12520p50.mo5274d(0, bArr, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.f855b) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? f850o[i] : f849n[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f855b ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.createForMalformedContainer(sb.toString(), null);
    }

    /* renamed from: f */
    public final boolean m446f(InterfaceC12520p50 interfaceC12520p50) {
        interfaceC12520p50.mo5272b();
        byte[] bArr = f851p;
        byte[] bArr2 = new byte[bArr.length];
        interfaceC12520p50.mo5274d(0, bArr2, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f855b = false;
            interfaceC12520p50.mo5279i(bArr.length);
            return true;
        }
        interfaceC12520p50.mo5272b();
        byte[] bArr3 = f852q;
        byte[] bArr4 = new byte[bArr3.length];
        interfaceC12520p50.mo5274d(0, bArr4, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f855b = true;
        interfaceC12520p50.mo5279i(bArr3.length);
        return true;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f863j = interfaceC12846r50;
        this.f864k = interfaceC12846r50.mo4490n(0, 1);
        interfaceC12846r50.mo4489k();
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
