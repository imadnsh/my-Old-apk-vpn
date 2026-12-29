package p000;

import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: FB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0339FB extends ClickableSpan {

    /* renamed from: a */
    public final LO0 f4071a;

    public C0339FB(LO0 lo0) {
        this.f4071a = lo0;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        LO0 lo0 = this.f4071a;
        MO0 mo3794a = lo0.mo3794a();
        if (mo3794a != null) {
            mo3794a.onClick(lo0);
        }
    }
}
