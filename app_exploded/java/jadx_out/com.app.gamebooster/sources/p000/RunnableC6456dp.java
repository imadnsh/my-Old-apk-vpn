package p000;

import android.graphics.Bitmap;
import com.facebook.react.modules.toast.ToastModule;
import com.qmdeve.blurview.BlurNative;
import java.util.concurrent.CountDownLatch;

/* renamed from: dp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6456dp implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43641a = 0;

    /* renamed from: b */
    public final /* synthetic */ int f43642b;

    /* renamed from: c */
    public final /* synthetic */ int f43643c;

    /* renamed from: d */
    public final /* synthetic */ int f43644d;

    /* renamed from: e */
    public final /* synthetic */ int f43645e;

    /* renamed from: f */
    public final /* synthetic */ Object f43646f;

    /* renamed from: g */
    public final /* synthetic */ Object f43647g;

    public /* synthetic */ RunnableC6456dp(Bitmap bitmap, int i, int i2, int i3, int i4, CountDownLatch countDownLatch) {
        this.f43646f = bitmap;
        this.f43642b = i;
        this.f43643c = i2;
        this.f43644d = i3;
        this.f43645e = i4;
        this.f43647g = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43641a) {
            case 0:
                BlurNative.lambda$doBlurRound$2((Bitmap) this.f43646f, this.f43642b, this.f43643c, this.f43644d, this.f43645e, (CountDownLatch) this.f43647g);
                break;
            default:
                ToastModule.showWithGravityAndOffset$lambda$2((ToastModule) this.f43646f, (String) this.f43647g, this.f43642b, this.f43643c, this.f43644d, this.f43645e);
                break;
        }
    }

    public /* synthetic */ RunnableC6456dp(ToastModule toastModule, String str, int i, int i2, int i3, int i4) {
        this.f43646f = toastModule;
        this.f43647g = str;
        this.f43642b = i;
        this.f43643c = i2;
        this.f43644d = i3;
        this.f43645e = i4;
    }
}
