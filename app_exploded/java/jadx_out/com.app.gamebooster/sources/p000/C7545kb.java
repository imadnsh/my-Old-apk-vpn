package p000;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* renamed from: kb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7545kb extends AbstractC0685KG {

    /* renamed from: l */
    public static final C13497v42 f51001l = AbstractC13019s81.m34078U(C1073Q4.f12213t);

    /* renamed from: m */
    public static final C6769ib f51002m = new C6769ib(0);

    /* renamed from: b */
    public final Choreographer f51003b;

    /* renamed from: c */
    public final Handler f51004c;

    /* renamed from: h */
    public boolean f51009h;

    /* renamed from: i */
    public boolean f51010i;

    /* renamed from: k */
    public final C7685mb f51012k;

    /* renamed from: d */
    public final Object f51005d = new Object();

    /* renamed from: e */
    public final C1181Rh f51006e = new C1181Rh();

    /* renamed from: f */
    public ArrayList f51007f = new ArrayList();

    /* renamed from: g */
    public ArrayList f51008g = new ArrayList();

    /* renamed from: j */
    public final ChoreographerFrameCallbackC7480jb f51011j = new ChoreographerFrameCallbackC7480jb(this);

    public C7545kb(Choreographer choreographer, Handler handler) {
        this.f51003b = choreographer;
        this.f51004c = handler;
        this.f51012k = new C7685mb(choreographer, this);
    }

    /* renamed from: k0 */
    public static final void m32014k0(C7545kb c7545kb) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (c7545kb.f51005d) {
                C1181Rh c1181Rh = c7545kb.f51006e;
                runnable = (Runnable) (c1181Rh.isEmpty() ? null : c1181Rh.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c7545kb.f51005d) {
                    C1181Rh c1181Rh2 = c7545kb.f51006e;
                    runnable = (Runnable) (c1181Rh2.isEmpty() ? null : c1181Rh2.removeFirst());
                }
            }
            synchronized (c7545kb.f51005d) {
                if (c7545kb.f51006e.isEmpty()) {
                    z = false;
                    c7545kb.f51009h = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        synchronized (this.f51005d) {
            this.f51006e.addLast(runnable);
            if (!this.f51009h) {
                this.f51009h = true;
                this.f51004c.post(this.f51011j);
                if (!this.f51010i) {
                    this.f51010i = true;
                    this.f51003b.postFrameCallback(this.f51011j);
                }
            }
        }
    }
}
