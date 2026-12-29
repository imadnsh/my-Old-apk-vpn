package p000;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.util.Util;

/* renamed from: Oi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C0981Oi implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a */
    public final /* synthetic */ int f11061a;

    /* renamed from: b */
    public final /* synthetic */ C10627dY0 f11062b;

    public /* synthetic */ C0981Oi(JX0 jx0, C10627dY0 c10627dY0, int i) {
        this.f11061a = i;
        this.f11062b = c10627dY0;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        switch (this.f11061a) {
            case 0:
                C10627dY0 c10627dY0 = this.f11062b;
                Handler handler = c10627dY0.f43428a;
                if (Util.SDK_INT >= 30) {
                    c10627dY0.m28826a(j);
                    break;
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                }
            default:
                C10627dY0 c10627dY02 = this.f11062b;
                Handler handler2 = c10627dY02.f43428a;
                if (Util.SDK_INT >= 30) {
                    c10627dY02.m28826a(j);
                    break;
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                }
        }
    }
}
