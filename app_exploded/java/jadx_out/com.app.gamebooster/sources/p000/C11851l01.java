package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: l01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11851l01 extends AbstractC0578Im implements Handler.Callback {

    /* renamed from: A */
    public long f51301A;

    /* renamed from: r */
    public final C10710e01 f51302r;

    /* renamed from: s */
    public final InterfaceC11688k01 f51303s;

    /* renamed from: t */
    public final Handler f51304t;

    /* renamed from: u */
    public final C11199h01 f51305u;

    /* renamed from: v */
    public EU1 f51306v;

    /* renamed from: w */
    public boolean f51307w;

    /* renamed from: x */
    public boolean f51308x;

    /* renamed from: y */
    public long f51309y;

    /* renamed from: z */
    public Metadata f51310z;

    public C11851l01(InterfaceC11688k01 interfaceC11688k01, Looper looper) {
        super(5);
        this.f51303s = (InterfaceC11688k01) Assertions.checkNotNull(interfaceC11688k01);
        this.f51304t = looper == null ? null : Util.createHandler(looper, this);
        this.f51302r = (C10710e01) Assertions.checkNotNull(C10710e01.f43747a);
        this.f51305u = new C11199h01(1);
        this.f51301A = C1848C.TIME_UNSET;
    }

    /* renamed from: A */
    public final void m32118A(Metadata metadata, ArrayList arrayList) {
        for (int i = 0; i < metadata.length(); i++) {
            Format wrappedMetadataFormat = metadata.get(i).getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null) {
                C10710e01 c10710e01 = this.f51302r;
                if (c10710e01.m28993b(wrappedMetadataFormat)) {
                    EU1 m28992a = c10710e01.m28992a(wrappedMetadataFormat);
                    byte[] bArr = (byte[]) Assertions.checkNotNull(metadata.get(i).getWrappedMetadataBytes());
                    C11199h01 c11199h01 = this.f51305u;
                    c11199h01.mo3790t();
                    c11199h01.m3792v(bArr.length);
                    ((ByteBuffer) Util.castNonNull(c11199h01.f7065e)).put(bArr);
                    c11199h01.m3793w();
                    Metadata m1893a = m28992a.m1893a(c11199h01);
                    if (m1893a != null) {
                        m32118A(m1893a, arrayList);
                    }
                }
            }
            arrayList.add(metadata.get(i));
        }
    }

    /* renamed from: B */
    public final long m32119B(long j) {
        Assertions.checkState(j != C1848C.TIME_UNSET);
        Assertions.checkState(this.f51301A != C1848C.TIME_UNSET);
        return j - this.f51301A;
    }

    @Override // p000.UG1
    /* renamed from: e */
    public final int mo2423e(Format format) {
        if (this.f51302r.m28993b(format)) {
            return UG1.m7298c(format.cryptoType == 0 ? 4 : 2, 0, 0, 0);
        }
        return UG1.m7298c(0, 0, 0, 0);
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        this.f51303s.onMetadata((Metadata) message.obj);
        return true;
    }

    @Override // p000.AbstractC0578Im, p000.TG1
    public final boolean isEnded() {
        return this.f51308x;
    }

    @Override // p000.TG1
    public final boolean isReady() {
        return true;
    }

    @Override // p000.TG1
    /* renamed from: j */
    public final void mo2424j(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.f51307w && this.f51310z == null) {
                C11199h01 c11199h01 = this.f51305u;
                c11199h01.mo3790t();
                C11197gz2 c11197gz2 = this.f6583c;
                c11197gz2.m29962k();
                int m3672x = m3672x(c11197gz2, c11199h01, 0);
                if (m3672x == -4) {
                    if (c11199h01.m7988i(4)) {
                        this.f51307w = true;
                    } else if (c11199h01.f7067g >= this.f6592l) {
                        c11199h01.f45986j = this.f51309y;
                        c11199h01.m3793w();
                        Metadata m1893a = ((EU1) Util.castNonNull(this.f51306v)).m1893a(c11199h01);
                        if (m1893a != null) {
                            ArrayList arrayList = new ArrayList(m1893a.length());
                            m32118A(m1893a, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f51310z = new Metadata(m32119B(c11199h01.f7067g), arrayList);
                            }
                        }
                    }
                } else if (m3672x == -5) {
                    this.f51309y = ((Format) Assertions.checkNotNull((Format) c11197gz2.f45980c)).subsampleOffsetUs;
                }
            }
            Metadata metadata = this.f51310z;
            if (metadata == null || metadata.presentationTimeUs > m32119B(j)) {
                z = false;
            } else {
                Metadata metadata2 = this.f51310z;
                Handler handler = this.f51304t;
                if (handler != null) {
                    handler.obtainMessage(1, metadata2).sendToTarget();
                } else {
                    this.f51303s.onMetadata(metadata2);
                }
                this.f51310z = null;
                z = true;
            }
            if (this.f51307w && this.f51310z == null) {
                this.f51308x = true;
            }
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        this.f51310z = null;
        this.f51306v = null;
        this.f51301A = C1848C.TIME_UNSET;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        this.f51310z = null;
        this.f51307w = false;
        this.f51308x = false;
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: w */
    public final void mo2430w(Format[] formatArr, long j, long j2) {
        this.f51306v = this.f51302r.m28992a(formatArr[0]);
        Metadata metadata = this.f51310z;
        if (metadata != null) {
            this.f51310z = metadata.copyWithPresentationTimeUs((metadata.presentationTimeUs + this.f51301A) - j2);
        }
        this.f51301A = j2;
    }
}
