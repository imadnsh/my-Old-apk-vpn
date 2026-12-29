package p000;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;

/* renamed from: rz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12992rz1 extends C13641vy1 {

    /* renamed from: x */
    public final /* synthetic */ C13155sz1 f56611x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12992rz1(C13155sz1 c13155sz1, boolean z, int i) {
        super(c13155sz1, i, z);
        this.f56611x = c13155sz1;
    }

    @Override // p000.C13641vy1, p000.C0134C2
    /* renamed from: g */
    public final boolean mo993g(View view, int i, Bundle bundle) {
        AbstractC10379bz0.m10865q(view, "host");
        if (i != 16) {
            return super.mo993g(view, i, bundle);
        }
        C13155sz1 c13155sz1 = this.f56611x;
        Editable text = c13155sz1.getText();
        if (text == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int length = text.length();
        if (length > 0) {
            c13155sz1.setSelection(length);
        }
        return c13155sz1.m34526i();
    }
}
