package p000;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: a8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1732a8 extends AbstractC1972bl implements InterfaceC9570Ra0 {

    /* renamed from: a */
    public final T41 f19827a;

    /* renamed from: b */
    public final TP1 f19828b;

    /* renamed from: c */
    public final AndroidComposeView f19829c;

    /* renamed from: d */
    public final C11729kE1 f19830d;

    /* renamed from: e */
    public final String f19831e;

    /* renamed from: f */
    public final Rect f19832f = new Rect();

    /* renamed from: g */
    public final AutofillId f19833g;

    /* renamed from: h */
    public final C12678q31 f19834h;

    /* renamed from: i */
    public boolean f19835i;

    public C1732a8(T41 t41, TP1 tp1, AndroidComposeView androidComposeView, C11729kE1 c11729kE1, String str) {
        this.f19827a = t41;
        this.f19828b = tp1;
        this.f19829c = androidComposeView;
        this.f19830d = c11729kE1;
        this.f19831e = str;
        androidComposeView.setImportantForAutofill(1);
        AutofillId autofillId = androidComposeView.getAutofillId();
        if (autofillId == null) {
            throw AbstractC0804Lz.m4600q("Required value was null.");
        }
        this.f19833g = autofillId;
        this.f19834h = new C12678q31();
    }

    @Override // p000.InterfaceC9570Ra0
    /* renamed from: a */
    public final void mo6436a(C11612jb0 c11612jb0, C11612jb0 c11612jb02) {
        LayoutNode m3494s0;
        KP1 m9511y;
        LayoutNode m3494s02;
        KP1 m9511y2;
        if (c11612jb0 != null && (m3494s02 = IK1.m3494s0(c11612jb0)) != null && (m9511y2 = m3494s02.m9511y()) != null) {
            O31 o31 = m9511y2.f7900a;
            if (o31.m5130b(JP1.f7111g) || o31.m5130b(JP1.f7112h)) {
                ((AutofillManager) this.f19827a.f14375b).notifyViewExited(this.f19829c, m3494s02.f20664b);
            }
        }
        if (c11612jb02 == null || (m3494s0 = IK1.m3494s0(c11612jb02)) == null || (m9511y = m3494s0.m9511y()) == null) {
            return;
        }
        O31 o312 = m9511y.f7900a;
        if (o312.m5130b(JP1.f7111g) || o312.m5130b(JP1.f7112h)) {
            int i = m3494s0.f20664b;
            this.f19830d.f50700a.m3006y(i, new C1597Y7(this, i));
        }
    }
}
