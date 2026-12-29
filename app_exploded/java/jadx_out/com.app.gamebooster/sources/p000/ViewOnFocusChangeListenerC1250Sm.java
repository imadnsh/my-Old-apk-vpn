package p000;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Sm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnFocusChangeListenerC1250Sm implements View.OnFocusChangeListener {

    /* renamed from: a */
    public View.OnFocusChangeListener f14116a;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        EventDispatcher m4412z;
        View.OnFocusChangeListener onFocusChangeListener = this.f14116a;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
        int m4349E = LV1.m4349E(view.getContext());
        if (m4349E == -1 || !(view.getContext() instanceof S92) || (m4412z = LV1.m4412z((S92) view.getContext(), view.getId())) == null) {
            return;
        }
        if (z) {
            m4412z.mo85g(new C12848r52(m4349E, view.getId(), 7));
        } else {
            m4412z.mo85g(new C12848r52(m4349E, view.getId(), 4));
        }
    }
}
