package p000;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* renamed from: HE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0479HE {

    /* renamed from: a */
    public final Object f5584a;

    /* renamed from: b */
    public final View f5585b;

    public C0479HE(ContentCaptureSession contentCaptureSession, View view) {
        this.f5584a = contentCaptureSession;
        this.f5585b = view;
    }

    /* renamed from: a */
    public final AutofillId m3019a(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0572Ig.m3634l(AbstractC8423xD.m35682f(this.f5584a), this.f5585b.getAutofillId(), j);
        }
        return null;
    }
}
