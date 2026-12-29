package p000;

import android.os.SystemClock;
import java.util.List;

/* renamed from: nk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12291nk0 extends AbstractC0855Mm {

    /* renamed from: g */
    public int f53421g;

    @Override // p000.InterfaceC10558d40
    /* renamed from: b */
    public final int mo101b() {
        return this.f53421g;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: h */
    public final Object mo102h() {
        return null;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: k */
    public final void mo103k(long j, long j2, long j3, List list, FX0[] fx0Arr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (mo4783a(this.f53421g, elapsedRealtime)) {
            for (int i = this.f9622b - 1; i >= 0; i--) {
                if (!mo4783a(i, elapsedRealtime)) {
                    this.f53421g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: q */
    public final int mo104q() {
        return 0;
    }
}
