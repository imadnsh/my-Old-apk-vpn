package p000;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: ZN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1681ZN implements InterfaceC8242uX {

    /* renamed from: a */
    public final C8030rX f19228a;

    /* renamed from: b */
    public InterfaceC7815oX f19229b;

    /* renamed from: c */
    public boolean f19230c;

    /* renamed from: d */
    public final /* synthetic */ C1748aO f19231d;

    public C1681ZN(C1748aO c1748aO, C8030rX c8030rX) {
        this.f19231d = c1748aO;
        this.f19228a = c8030rX;
    }

    @Override // p000.InterfaceC8242uX
    public final void release() {
        Util.postOrRun((Handler) Assertions.checkNotNull(this.f19231d.f20026u), new RunnableC7512k5(this, 26));
    }
}
