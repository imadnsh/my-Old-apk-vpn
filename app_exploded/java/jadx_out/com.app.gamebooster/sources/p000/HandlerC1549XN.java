package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: XN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HandlerC1549XN extends Handler {

    /* renamed from: a */
    public final /* synthetic */ C1748aO f17631a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1549XN(C1748aO c1748aO, Looper looper) {
        super(looper);
        this.f17631a = c1748aO;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null) {
            return;
        }
        Iterator it = this.f17631a.f20018m.iterator();
        while (it.hasNext()) {
            C1484WN c1484wn = (C1484WN) it.next();
            c1484wn.m7920m();
            if (Arrays.equals(c1484wn.f16910u, bArr)) {
                if (message.what == 2 && c1484wn.f16904o == 4) {
                    Util.castNonNull(c1484wn.f16910u);
                    c1484wn.m7914g(false);
                    return;
                }
                return;
            }
        }
    }
}
