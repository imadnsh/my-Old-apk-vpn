package p000;

import android.os.Handler;
import android.os.Message;

/* renamed from: zg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14236zg0 implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ int f61928a;

    /* renamed from: b */
    public final /* synthetic */ Object f61929b;

    public /* synthetic */ C14236zg0(Object obj, int i) {
        this.f61928a = i;
        this.f61929b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f61928a) {
            case 0:
                C8666Ag0 c8666Ag0 = (C8666Ag0) this.f61929b;
                int i = message.what;
                if (i == 1) {
                    c8666Ag0.m265b((C13912xg0) message.obj);
                    return true;
                }
                if (i == 2) {
                    c8666Ag0.f420d.m34870i((C13912xg0) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                C1528X2 c1528x2 = (C1528X2) this.f61929b;
                if (message.obj != null) {
                    throw new ClassCastException();
                }
                synchronized (c1528x2.f17369a) {
                    throw null;
                }
        }
    }
}
