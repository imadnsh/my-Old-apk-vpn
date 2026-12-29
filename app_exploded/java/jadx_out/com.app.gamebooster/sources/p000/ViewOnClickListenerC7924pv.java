package p000;

import android.app.AlertDialog;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.applovin.impl.AbstractActivityC2711p1;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2574f1;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.facebook.react.views.view.ReactViewManager;
import com.vungle.ads.NativeAd;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;
import com.vungle.ads.internal.p022ui.view.C6331k;
import com.vungle.ads.internal.p022ui.view.C6333m;
import io.sentry.android.core.AlertDialogC6913L0;

/* renamed from: pv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7924pv implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f55181a;

    /* renamed from: b */
    public final /* synthetic */ Object f55182b;

    public /* synthetic */ ViewOnClickListenerC7924pv(Object obj, int i) {
        this.f55181a = i;
        this.f55182b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f55181a) {
            case 0:
                ((AlertDialog) this.f55182b).dismiss();
                return;
            case 1:
                C0589Ix c0589Ix = (C0589Ix) this.f55182b;
                EditText editText = c0589Ix.f6737i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                c0589Ix.m6156q();
                return;
            case 2:
                C8359wI c8359wI = (C8359wI) this.f55182b;
                View.OnClickListener onClickListener = c8359wI.f59624l0;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                c8359wI.f59625m0.m33441c();
                return;
            case 3:
                DM1 dm1 = (DM1) this.f55182b;
                if (dm1.getSheetClosesOnTouchOutside()) {
                    AbstractComponentCallbacksC1822o fragment = dm1.getFragment();
                    AbstractC10379bz0.m10863o(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
                    ((C10116aN1) fragment).m9244p();
                    return;
                }
                return;
            case 4:
                ((C1102QX) this.f55182b).m6056u();
                return;
            case 5:
                EmbeddedBrowserActivity.m27683a((EmbeddedBrowserActivity) this.f55182b, view);
                return;
            case 6:
                EmbeddedBrowserActivity.m27686a((InterfaceC13254te0) this.f55182b, view);
                return;
            case 7:
                ((NW0) this.f55182b).m4993i();
                throw null;
            case 8:
                ((MaxNativeAd) this.f55182b).performClick();
                return;
            case 9:
                NativeAd.m27556a((NativeAd) this.f55182b, view);
                return;
            case 10:
                C11320hm1 c11320hm1 = (C11320hm1) this.f55182b;
                EditText editText2 = c11320hm1.f46587f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = c11320hm1.f46587f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    c11320hm1.f46587f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    c11320hm1.f46587f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    c11320hm1.f46587f.setSelection(selectionEnd);
                }
                c11320hm1.m6156q();
                return;
            case 11:
                ((InterfaceC0030AS) this.f55182b).onResume();
                return;
            case 12:
                C12307np1.m32816a((C12307np1) this.f55182b);
                return;
            case 13:
                C12307np1 c12307np1 = ((C10033Zo1) this.f55182b).f19599k;
                Player player = c12307np1.f53507j0;
                if (player == null || !player.isCommandAvailable(29)) {
                    return;
                }
                ((Player) Util.castNonNull(c12307np1.f53507j0)).setTrackSelectionParameters(c12307np1.f53507j0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(1).setTrackTypeDisabled(1, false).build());
                C11166gp1 c11166gp1 = c12307np1.f53498f;
                c11166gp1.f45855j[1] = c12307np1.getResources().getString(2131951858);
                c12307np1.f53508k.dismiss();
                return;
            case 14:
                C11003fp1 c11003fp1 = (C11003fp1) this.f55182b;
                C12307np1 c12307np12 = c11003fp1.f45219e;
                int bindingAdapterPosition = c11003fp1.getBindingAdapterPosition();
                View view2 = c12307np12.f53538z;
                if (bindingAdapterPosition == 0) {
                    c12307np12.m32820e(c12307np12.f53500g, (View) Assertions.checkNotNull(view2));
                    return;
                } else if (bindingAdapterPosition == 1) {
                    c12307np12.m32820e(c12307np12.f53504i, (View) Assertions.checkNotNull(view2));
                    return;
                } else {
                    c12307np12.f53508k.dismiss();
                    return;
                }
            case 15:
                C12307np1 c12307np13 = ((C11492ip1) this.f55182b).f49567k;
                Player player2 = c12307np13.f53507j0;
                if (player2 == null || !player2.isCommandAvailable(29)) {
                    return;
                }
                c12307np13.f53507j0.setTrackSelectionParameters(c12307np13.f53507j0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(3).setIgnoredTextSelectionFlags(-3).build());
                c12307np13.f53508k.dismiss();
                return;
            case 16:
                C13125sp1 c13125sp1 = (C13125sp1) this.f55182b;
                c13125sp1.m34434g();
                if (view.getId() == 2131362179) {
                    c13125sp1.f57254q.start();
                    return;
                } else {
                    if (view.getId() == 2131362178) {
                        c13125sp1.f57255r.start();
                        return;
                    }
                    return;
                }
            case 17:
                ReactViewManager.setFocusable$lambda$2((TC1) this.f55182b, view);
                return;
            case 18:
                C10442cN1.m11026a((C10442cN1) this.f55182b);
                return;
            case 19:
                C13545vO1.m35127l((C13545vO1) this.f55182b);
                return;
            case 20:
                WebViewActivity webViewActivity = (WebViewActivity) this.f55182b;
                WebView webView = webViewActivity.f26650f;
                if (webView == null) {
                    AbstractC10379bz0.m10851d0("webView");
                    throw null;
                }
                String url = webView.getUrl();
                if (url == null) {
                    url = "";
                }
                webViewActivity.m16087g("userClosed", url, "");
                return;
            case 21:
                ((C2574f1) this.f55182b).m12193a(view);
                return;
            case 22:
                ((AlertDialogC6913L0) this.f55182b).cancel();
                return;
            case 23:
                C6331k.m28455a((C6252r1) this.f55182b, view);
                return;
            case 24:
                C6333m.m28462a((C6333m) this.f55182b, view);
                return;
            case 25:
                ((AbstractActivityC2711p1) this.f55182b).m13684a(view);
                return;
            default:
                ((AbstractC2858y1) this.f55182b).m15706a(view);
                return;
        }
    }
}
