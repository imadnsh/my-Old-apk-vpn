package p000;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: uw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13472uw1 extends AbstractC12002lw1 {

    /* renamed from: o */
    public final /* synthetic */ Activity f58726o;

    /* renamed from: p */
    public final /* synthetic */ int f58727p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13472uw1(C12657pw1 c12657pw1, Activity activity, int i) {
        super(c12657pw1);
        this.f58726o = activity;
        this.f58727p = i;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        if (this.f51956b == null) {
            return;
        }
        C12657pw1 c12657pw1 = this.f51955a;
        ViewGroup viewGroup = (ViewGroup) c12657pw1.getThemedReactContext().f13719a.getCurrentActivity().findViewById(R.id.content);
        if (viewGroup.getRootView() != c12657pw1.getRootView()) {
            c12657pw1.getRootView().setVisibility(0);
        } else {
            c12657pw1.setVisibility(0);
        }
        Activity activity = this.f58726o;
        activity.getWindow().clearFlags(512);
        viewGroup.removeView(this.f51956b);
        this.f51957c.onCustomViewHidden();
        this.f51956b = null;
        this.f51957c = null;
        activity.setRequestedOrientation(this.f58727p);
        c12657pw1.getThemedReactContext().removeLifecycleEventListener(this);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(customViewCallback, "callback");
        if (this.f51956b != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        this.f51956b = view;
        this.f51957c = customViewCallback;
        Activity activity = this.f58726o;
        activity.setRequestedOrientation(-1);
        this.f51956b.setSystemUiVisibility(7942);
        activity.getWindow().setFlags(512, 512);
        this.f51956b.setBackgroundColor(-16777216);
        ViewGroup viewGroup = (ViewGroup) this.f51955a.getThemedReactContext().f13719a.getCurrentActivity().findViewById(R.id.content);
        viewGroup.addView(this.f51956b, AbstractC12002lw1.f51954n);
        View rootView = viewGroup.getRootView();
        C12657pw1 c12657pw1 = this.f51955a;
        if (rootView != c12657pw1.getRootView()) {
            c12657pw1.getRootView().setVisibility(8);
        } else {
            c12657pw1.setVisibility(8);
        }
        c12657pw1.getThemedReactContext().addLifecycleEventListener(this);
    }
}
