package p000;

import android.view.View;
import android.widget.PopupWindow;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import p000.C13136st0;

/* renamed from: Kc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9199Kc1 extends PopupWindow {

    /* renamed from: a */
    public final InterfaceC9145Jc1 f8074a;

    /* renamed from: b */
    public Boolean f8075b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9199Kc1(View view, int i, int i2, boolean z, InterfaceC9145Jc1 interfaceC9145Jc1) {
        super(view, i, i2, z);
        AbstractC10379bz0.m10865q(interfaceC9145Jc1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f8074a = interfaceC9145Jc1;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        InterfaceC9145Jc1 interfaceC9145Jc1 = this.f8074a;
        Boolean bool = this.f8075b;
        C13136st0.C8132b c8132b = (C13136st0.C8132b) interfaceC9145Jc1;
        c8132b.getClass();
        if (AbstractC10379bz0.m10859k(bool, Boolean.TRUE)) {
            return;
        }
        PS0.m5634a("PopupWindowListener.onDismiss called by the system.", null);
        Zr2 zr2 = C13136st0.this.f57312s;
        if (zr2 != null) {
            Vr2 vr2 = zr2.f19654a;
            synchronized (vr2.f16530l) {
                vr2.f16531m = true;
                vr2.f16534p = true;
            }
            zr2.f19654a.m7759e();
        }
    }
}
