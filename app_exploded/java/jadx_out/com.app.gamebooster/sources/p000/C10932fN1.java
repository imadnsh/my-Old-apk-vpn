package p000;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: fN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10932fN1 {

    /* renamed from: a */
    public Integer f44944a;

    /* renamed from: a */
    public final void m29425a(C10442cN1 c10442cN1, DM1 dm1) {
        int height = c10442cN1.f22456i ? 0 : c10442cN1.getToolbar().getHeight();
        Integer num = this.f44944a;
        if (num != null && height == num.intValue()) {
            return;
        }
        this.f44944a = Integer.valueOf(height);
        if (dm1 != null) {
            Context context = dm1.getContext();
            AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            ReactContext reactContext = (ReactContext) context;
            int m4349E = LV1.m4349E(reactContext);
            EventDispatcher m4412z = LV1.m4412z(reactContext, dm1.getId());
            if (m4412z != null) {
                m4412z.mo85g(new C9212Kj0(m4349E, dm1.getId(), AbstractC13263th0.m34702W(height)));
            }
        }
    }
}
