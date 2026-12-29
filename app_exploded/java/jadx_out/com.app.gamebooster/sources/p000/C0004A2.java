package p000;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: A2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0004A2 extends ClickableSpan {

    /* renamed from: a */
    public final int f11a;

    /* renamed from: b */
    public final C1592Y2 f12b;

    /* renamed from: c */
    public final int f13c;

    public C0004A2(int i, C1592Y2 c1592y2, int i2) {
        this.f11a = i;
        this.f12b = c1592y2;
        this.f13c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f11a);
        this.f12b.f18207a.performAction(this.f13c, bundle);
    }
}
