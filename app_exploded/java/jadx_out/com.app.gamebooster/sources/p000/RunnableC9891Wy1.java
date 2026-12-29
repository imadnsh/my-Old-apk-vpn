package p000;

import com.facebook.react.bridge.UiThreadUtil;

/* renamed from: Wy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC9891Wy1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17334a = 1;

    /* renamed from: b */
    public final /* synthetic */ C9999Yy1 f17335b;

    public /* synthetic */ RunnableC9891Wy1(C9999Yy1 c9999Yy1) {
        this.f17335b = c9999Yy1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17334a) {
            case 0:
                C9999Yy1 c9999Yy1 = this.f17335b;
                UiThreadUtil.assertOnUiThread();
                c9999Yy1.f18937a = new C13316ty2(3);
                return;
            default:
                C9999Yy1 c9999Yy12 = this.f17335b;
                synchronized (c9999Yy12.f18938b) {
                    c9999Yy12.m8777c();
                }
                return;
        }
    }

    public /* synthetic */ RunnableC9891Wy1(C9999Yy1 c9999Yy1, InterfaceC8536yw interfaceC8536yw) {
        this.f17335b = c9999Yy1;
    }
}
