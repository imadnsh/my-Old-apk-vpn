package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class B21 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final ParsableByteArray f776a;

    /* renamed from: b */
    public final C21 f777b;

    /* renamed from: c */
    public final String f778c;

    /* renamed from: d */
    public final int f779d;

    /* renamed from: e */
    public Yc2 f780e;

    /* renamed from: f */
    public String f781f;

    /* renamed from: g */
    public int f782g = 0;

    /* renamed from: h */
    public int f783h;

    /* renamed from: i */
    public boolean f784i;

    /* renamed from: j */
    public boolean f785j;

    /* renamed from: k */
    public long f786k;

    /* renamed from: l */
    public int f787l;

    /* renamed from: m */
    public long f788m;

    public B21(String str, int i) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        this.f776a = parsableByteArray;
        parsableByteArray.getData()[0] = -1;
        this.f777b = new C21();
        this.f788m = C1848C.TIME_UNSET;
        this.f778c = str;
        this.f779d = i;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    public final void mo429a(ParsableByteArray parsableByteArray) {
        Assertions.checkStateNotNull(this.f780e);
        while (parsableByteArray.bytesLeft() > 0) {
            int i = this.f782g;
            ParsableByteArray parsableByteArray2 = this.f776a;
            if (i == 0) {
                byte[] data = parsableByteArray.getData();
                int position = parsableByteArray.getPosition();
                int limit = parsableByteArray.limit();
                while (true) {
                    if (position >= limit) {
                        parsableByteArray.setPosition(limit);
                        break;
                    }
                    byte b = data[position];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.f785j && (b & 224) == 224;
                    this.f785j = z;
                    if (z2) {
                        parsableByteArray.setPosition(position + 1);
                        this.f785j = false;
                        parsableByteArray2.getData()[1] = data[position];
                        this.f783h = 2;
                        this.f782g = 1;
                        break;
                    }
                    position++;
                }
            } else if (i == 1) {
                int min = Math.min(parsableByteArray.bytesLeft(), 4 - this.f783h);
                parsableByteArray.readBytes(parsableByteArray2.getData(), this.f783h, min);
                int i2 = this.f783h + min;
                this.f783h = i2;
                if (i2 >= 4) {
                    parsableByteArray2.setPosition(0);
                    int readInt = parsableByteArray2.readInt();
                    C21 c21 = this.f777b;
                    if (c21.m997a(readInt)) {
                        this.f787l = c21.f1547b;
                        if (!this.f784i) {
                            this.f786k = (c21.f1551f * C1848C.MICROS_PER_SECOND) / c21.f1548c;
                            this.f780e.mo3880c(new Format.Builder().setId(this.f781f).setSampleMimeType((String) c21.f1552g).setMaxInputSize(4096).setChannelCount(c21.f1549d).setSampleRate(c21.f1548c).setLanguage(this.f778c).setRoleFlags(this.f779d).build());
                            this.f784i = true;
                        }
                        parsableByteArray2.setPosition(0);
                        this.f780e.mo3879b(parsableByteArray2, 4, 0);
                        this.f782g = 2;
                    } else {
                        this.f783h = 0;
                        this.f782g = 1;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int min2 = Math.min(parsableByteArray.bytesLeft(), this.f787l - this.f783h);
                this.f780e.mo3879b(parsableByteArray, min2, 0);
                int i3 = this.f783h + min2;
                this.f783h = i3;
                if (i3 >= this.f787l) {
                    Assertions.checkState(this.f788m != C1848C.TIME_UNSET);
                    this.f780e.mo3878a(this.f788m, 1, this.f787l, 0, null);
                    this.f788m += this.f786k;
                    this.f783h = 0;
                    this.f782g = 0;
                }
            }
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f782g = 0;
        this.f783h = 0;
        this.f785j = false;
        this.f788m = C1848C.TIME_UNSET;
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
        this.f781f = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f780e = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f788m = j;
    }
}
