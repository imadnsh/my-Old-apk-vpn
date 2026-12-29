package p000;

import android.os.Handler;
import android.os.Message;

/* renamed from: Nm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0920Nm implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ int f10422a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f10422a) {
            case 0:
                int i = message.what;
                if (i == 0) {
                    message.obj.getClass();
                    throw new ClassCastException();
                }
                if (i != 1) {
                    return false;
                }
                message.obj.getClass();
                throw new ClassCastException();
            default:
                if (message.what != 1) {
                    return false;
                }
                ((JH1) message.obj).recycle();
                return true;
        }
    }
}
