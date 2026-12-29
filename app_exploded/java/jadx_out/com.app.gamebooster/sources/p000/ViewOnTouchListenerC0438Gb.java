package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;
import com.vungle.ads.internal.p022ui.view.C6330j;

/* renamed from: Gb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ViewOnTouchListenerC0438Gb implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ int f5105a;

    /* renamed from: b */
    public final /* synthetic */ Object f5106b;

    public /* synthetic */ ViewOnTouchListenerC0438Gb(Object obj, int i) {
        this.f5105a = i;
        this.f5106b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean _init_$lambda$1;
        switch (this.f5105a) {
            case 0:
                _init_$lambda$1 = AndroidWebViewContainer._init_$lambda$1((AndroidWebViewContainer) this.f5106b, view, motionEvent);
                return _init_$lambda$1;
            case 1:
                C1102QX c1102qx = (C1102QX) this.f5106b;
                if (motionEvent.getAction() == 1) {
                    long uptimeMillis = SystemClock.uptimeMillis() - c1102qx.f12519o;
                    if (uptimeMillis < 0 || uptimeMillis > 300) {
                        c1102qx.f12517m = false;
                    }
                    c1102qx.m6056u();
                    c1102qx.f12517m = true;
                    c1102qx.f12519o = SystemClock.uptimeMillis();
                }
                return false;
            case 2:
                return EmbeddedBrowserActivity.m27688a((EmbeddedBrowserActivity) this.f5106b, view, motionEvent);
            case 3:
                return C6330j.m28446a((C6330j) this.f5106b, view, motionEvent);
            default:
                return C6252r1.m28295a((C6252r1) this.f5106b, view, motionEvent);
        }
    }
}
