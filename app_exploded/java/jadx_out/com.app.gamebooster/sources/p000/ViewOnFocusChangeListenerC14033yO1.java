package p000;

import android.view.View;

/* renamed from: yO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ViewOnFocusChangeListenerC14033yO1 implements View.OnFocusChangeListener {

    /* renamed from: a */
    public final /* synthetic */ C8359wI f61094a;

    public ViewOnFocusChangeListenerC14033yO1(C8359wI c8359wI) {
        this.f61094a = c8359wI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C8359wI c8359wI = this.f61094a;
        View.OnFocusChangeListener onFocusChangeListener = c8359wI.f5710M;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(c8359wI, z);
        }
    }
}
