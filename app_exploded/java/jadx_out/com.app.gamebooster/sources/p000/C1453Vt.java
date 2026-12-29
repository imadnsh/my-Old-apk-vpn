package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: Vt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1453Vt extends AbstractC0578Im {

    /* renamed from: r */
    public final C0616JM f16547r;

    /* renamed from: s */
    public final ParsableByteArray f16548s;

    /* renamed from: t */
    public long f16549t;

    /* renamed from: u */
    public InterfaceC1384Ut f16550u;

    /* renamed from: v */
    public long f16551v;

    public C1453Vt() {
        super(6);
        this.f16547r = new C0616JM(1);
        this.f16548s = new ParsableByteArray();
    }

    @Override // p000.UG1
    /* renamed from: e */
    public final int mo2423e(Format format) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(format.sampleMimeType) ? UG1.m7298c(4, 0, 0, 0) : UG1.m7298c(0, 0, 0, 0);
    }

    @Override // p000.TG1, p000.UG1
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p000.AbstractC0578Im, p000.InterfaceC13777wp1
    public final void handleMessage(int i, Object obj) {
        if (i == 8) {
            this.f16550u = (InterfaceC1384Ut) obj;
        }
    }

    @Override // p000.TG1
    public final boolean isReady() {
        return true;
    }

    @Override // p000.TG1
    /* renamed from: j */
    public final void mo2424j(long j, long j2) {
        float[] fArr;
        while (!m3669o() && this.f16551v < 100000 + j) {
            C0616JM c0616jm = this.f16547r;
            c0616jm.mo3790t();
            C11197gz2 c11197gz2 = this.f6583c;
            c11197gz2.m29962k();
            if (m3672x(c11197gz2, c0616jm, 0) != -4 || c0616jm.m7988i(4)) {
                return;
            }
            long j3 = c0616jm.f7067g;
            this.f16551v = j3;
            boolean z = j3 < this.f6592l;
            if (this.f16550u != null && !z) {
                c0616jm.m3793w();
                ByteBuffer byteBuffer = (ByteBuffer) Util.castNonNull(c0616jm.f7065e);
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    ParsableByteArray parsableByteArray = this.f16548s;
                    parsableByteArray.reset(array, limit);
                    parsableByteArray.setPosition(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(parsableByteArray.readLittleEndianInt());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    ((InterfaceC1384Ut) Util.castNonNull(this.f16550u)).onCameraMotion(this.f16551v - this.f16549t, fArr);
                }
            }
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: p */
    public final void mo2425p() {
        InterfaceC1384Ut interfaceC1384Ut = this.f16550u;
        if (interfaceC1384Ut != null) {
            interfaceC1384Ut.onCameraMotionReset();
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: r */
    public final void mo2427r(long j, boolean z) {
        this.f16551v = Long.MIN_VALUE;
        InterfaceC1384Ut interfaceC1384Ut = this.f16550u;
        if (interfaceC1384Ut != null) {
            interfaceC1384Ut.onCameraMotionReset();
        }
    }

    @Override // p000.AbstractC0578Im
    /* renamed from: w */
    public final void mo2430w(Format[] formatArr, long j, long j2) {
        this.f16549t = j2;
    }
}
