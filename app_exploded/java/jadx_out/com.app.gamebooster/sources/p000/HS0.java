package p000;

import com.facebook.react.modules.appstate.AppStateModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HS0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11974ln0 f5796i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HS0(InterfaceC11974ln0 interfaceC11974ln0) {
        super(0);
        this.f5796i = interfaceC11974ln0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return Boolean.valueOf(!((KS0) this.f5796i).m4125a().equals(AppStateModule.APP_STATE_BACKGROUND));
    }
}
