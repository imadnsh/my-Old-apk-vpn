package p000;

import android.view.PixelCopy;
import com.qmdeve.blurview.base.BaseBlurView;
import com.qmdeve.blurview.base.BaseBlurViewGroup;

/* renamed from: fm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class PixelCopyOnPixelCopyFinishedListenerC6585fm implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a */
    public final /* synthetic */ int f45184a;

    /* renamed from: b */
    public final /* synthetic */ int f45185b;

    /* renamed from: c */
    public final /* synthetic */ Object f45186c;

    public /* synthetic */ PixelCopyOnPixelCopyFinishedListenerC6585fm(Object obj, int i, int i2) {
        this.f45184a = i2;
        this.f45186c = obj;
        this.f45185b = i;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        switch (this.f45184a) {
            case 0:
                ((BaseBlurView) this.f45186c).lambda$performPixelCopyBlur$3(this.f45185b, i);
                break;
            default:
                ((BaseBlurViewGroup) this.f45186c).lambda$performPixelCopyBlur$1(this.f45185b, i);
                break;
        }
    }
}
