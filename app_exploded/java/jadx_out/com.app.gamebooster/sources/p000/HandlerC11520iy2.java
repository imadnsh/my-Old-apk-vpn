package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestListener;

/* renamed from: iy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HandlerC11520iy2 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ SpeedTestListener.GetBestServer f49664a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC11520iy2(Looper looper, SpeedTestListener.GetBestServer getBestServer) {
        super(looper);
        this.f49664a = getBestServer;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f49664a.getBestServerCallback((Server) message.obj);
    }
}
