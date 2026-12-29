package p000;

import android.widget.EditText;
import java.nio.ByteBuffer;

/* renamed from: b00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10219b00 {

    /* renamed from: a */
    public int f21614a;

    /* renamed from: b */
    public int f21615b;

    /* renamed from: c */
    public int f21616c;

    /* renamed from: d */
    public final Object f21617d;

    /* renamed from: e */
    public Object f21618e;

    /* renamed from: f */
    public Object f21619f;

    public C10219b00(EditText editText, C13408ub0 c13408ub0) {
        AbstractC10379bz0.m10865q(editText, "editText");
        AbstractC10379bz0.m10865q(c13408ub0, "action");
        this.f21617d = editText;
        this.f21618e = c13408ub0;
        this.f21614a = -1;
        this.f21615b = -1;
        this.f21616c = -1;
        this.f21619f = new ViewTreeObserverOnPreDrawListenerC1084QF(this, 1);
    }

    /* renamed from: a */
    public void m10529a() {
        this.f21614a = 1;
        this.f21618e = (C12014m01) this.f21617d;
        this.f21616c = 0;
    }

    /* renamed from: b */
    public boolean m10530b() {
        C11362i01 m30098b = ((C12014m01) this.f21618e).f52012b.m30098b();
        int m2293a = m30098b.m2293a(6);
        return !(m2293a == 0 || ((ByteBuffer) m30098b.f4284d).get(m2293a + m30098b.f4281a) == 0) || this.f21615b == 65039;
    }

    public C10219b00(C12014m01 c12014m01) {
        this.f21614a = 1;
        this.f21617d = c12014m01;
        this.f21618e = c12014m01;
    }
}
