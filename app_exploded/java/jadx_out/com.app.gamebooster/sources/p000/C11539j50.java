package p000;

import android.net.Uri;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: j50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11539j50 implements InterfaceC12094mY0 {

    /* renamed from: a */
    public final Vc2 f49757a;

    /* renamed from: b */
    public final byte[] f49758b;

    /* renamed from: c */
    public final AtomicBoolean f49759c = new AtomicBoolean();

    /* renamed from: d */
    public final AtomicReference f49760d = new AtomicReference();

    public C11539j50(Uri uri, String str) {
        this.f49757a = new Vc2(new TrackGroup(new Format.Builder().setSampleMimeType(str).build()));
        this.f49758b = uri.toString().getBytes(AbstractC6661gw.f45932c);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        for (int i = 0; i < interfaceC10558d40Arr.length; i++) {
            if (interfaceC12397oL1Arr[i] != null && (interfaceC10558d40Arr[i] == null || !zArr[i])) {
                interfaceC12397oL1Arr[i] = null;
            }
            if (interfaceC12397oL1Arr[i] == null && interfaceC10558d40Arr[i] != null) {
                interfaceC12397oL1Arr[i] = new C11376i50(this);
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return this.f49759c.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        return j;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        return j;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        return C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return !this.f49759c.get();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        interfaceC11931lY0.onPrepared(this);
        throw null;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return this.f49757a;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        return !this.f49759c.get();
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        return this.f49759c.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
    }
}
