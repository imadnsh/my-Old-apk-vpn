package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: mY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7682mY implements InterfaceC7746nZ {

    /* renamed from: a */
    public final List f52551a;

    /* renamed from: b */
    public final Yc2[] f52552b;

    /* renamed from: c */
    public boolean f52553c;

    /* renamed from: d */
    public int f52554d;

    /* renamed from: e */
    public int f52555e;

    /* renamed from: f */
    public long f52556f = C1848C.TIME_UNSET;

    public C7682mY(List list) {
        this.f52551a = list;
        this.f52552b = new Yc2[list.size()];
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    public final void mo429a(ParsableByteArray parsableByteArray) {
        boolean z;
        boolean z2;
        if (this.f52553c) {
            if (this.f52554d == 2) {
                if (parsableByteArray.bytesLeft() == 0) {
                    z2 = false;
                } else {
                    if (parsableByteArray.readUnsignedByte() != 32) {
                        this.f52553c = false;
                    }
                    this.f52554d--;
                    z2 = this.f52553c;
                }
                if (!z2) {
                    return;
                }
            }
            if (this.f52554d == 1) {
                if (parsableByteArray.bytesLeft() == 0) {
                    z = false;
                } else {
                    if (parsableByteArray.readUnsignedByte() != 0) {
                        this.f52553c = false;
                    }
                    this.f52554d--;
                    z = this.f52553c;
                }
                if (!z) {
                    return;
                }
            }
            int position = parsableByteArray.getPosition();
            int bytesLeft = parsableByteArray.bytesLeft();
            for (Yc2 yc2 : this.f52552b) {
                parsableByteArray.setPosition(position);
                yc2.mo3879b(parsableByteArray, bytesLeft, 0);
            }
            this.f52555e += bytesLeft;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f52553c = false;
        this.f52556f = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        if (this.f52553c) {
            Assertions.checkState(this.f52556f != C1848C.TIME_UNSET);
            for (Yc2 yc2 : this.f52552b) {
                yc2.mo3878a(this.f52556f, 1, this.f52555e, 0, null);
            }
            this.f52553c = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        int i = 0;
        while (true) {
            Yc2[] yc2Arr = this.f52552b;
            if (i >= yc2Arr.length) {
                return;
            }
            C10321bf2 c10321bf2 = (C10321bf2) this.f52551a.get(i);
            c1350ul.m7301b();
            c1350ul.m7302c();
            Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 3);
            Format.Builder builder = new Format.Builder();
            c1350ul.m7302c();
            mo4490n.mo3880c(builder.setId((String) c1350ul.f15343e).setSampleMimeType(MimeTypes.APPLICATION_DVBSUBS).setInitializationData(Collections.singletonList(c10321bf2.f21920b)).setLanguage(c10321bf2.f21919a).build());
            yc2Arr[i] = mo4490n;
            i++;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        if ((i & 4) == 0) {
            return;
        }
        this.f52553c = true;
        this.f52556f = j;
        this.f52555e = 0;
        this.f52554d = 2;
    }
}
