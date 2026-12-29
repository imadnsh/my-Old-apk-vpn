package p000;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QC1 implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public TC1 f12327a;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TC1 tc1;
        AbstractC10379bz0.m10865q(view, "v");
        TC1 tc12 = this.f12327a;
        if (tc12 == null || !tc12.getRemoveClippedSubviews() || (tc1 = this.f12327a) == null) {
            return;
        }
        TC1.access$updateSubviewClipStatus(tc1, view);
    }
}
