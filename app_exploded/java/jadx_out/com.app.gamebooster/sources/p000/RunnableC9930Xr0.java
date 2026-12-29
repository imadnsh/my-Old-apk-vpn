package p000;

import android.net.Uri;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;

/* renamed from: Xr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC9930Xr0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18021a;

    /* renamed from: b */
    public final /* synthetic */ Uri f18022b;

    /* renamed from: c */
    public final /* synthetic */ ImageView f18023c;

    public /* synthetic */ RunnableC9930Xr0(Uri uri, ImageView imageView) {
        this.f18021a = 1;
        this.f18022b = uri;
        this.f18023c = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18021a) {
            case 0:
                ImageViewUtils.m15080b(this.f18023c, this.f18022b);
                break;
            case 1:
                ImageViewUtils.m15074a(this.f18022b, this.f18023c);
                break;
            default:
                ImageViewUtils.setAndDownscaleBitmap(this.f18023c, this.f18022b);
                break;
        }
    }

    public /* synthetic */ RunnableC9930Xr0(ImageView imageView, Uri uri, int i) {
        this.f18021a = i;
        this.f18023c = imageView;
        this.f18022b = uri;
    }
}
