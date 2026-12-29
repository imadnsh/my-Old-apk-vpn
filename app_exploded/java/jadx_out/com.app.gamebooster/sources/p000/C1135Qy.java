package p000;

import android.util.CloseGuard;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;

/* renamed from: Qy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1135Qy implements InterfaceC1199Ry {

    /* renamed from: a */
    public final CloseGuard f12816a = new CloseGuard();

    @Override // p000.InterfaceC1199Ry
    /* renamed from: a */
    public final void mo6123a() {
        this.f12816a.open(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
    }

    @Override // p000.InterfaceC1199Ry
    public final void close() {
        this.f12816a.close();
    }

    @Override // p000.InterfaceC1199Ry
    /* renamed from: g */
    public final void mo6124g() {
        this.f12816a.warnIfOpen();
    }
}
