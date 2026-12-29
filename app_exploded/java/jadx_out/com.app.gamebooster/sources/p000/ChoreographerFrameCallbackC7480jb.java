package p000;

import android.view.Choreographer;
import java.util.ArrayList;

/* renamed from: jb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ChoreographerFrameCallbackC7480jb implements Choreographer.FrameCallback, Runnable {

    /* renamed from: a */
    public final /* synthetic */ C7545kb f50129a;

    public ChoreographerFrameCallbackC7480jb(C7545kb c7545kb) {
        this.f50129a = c7545kb;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f50129a.f51004c.removeCallbacks(this);
        C7545kb.m32014k0(this.f50129a);
        C7545kb c7545kb = this.f50129a;
        synchronized (c7545kb.f51005d) {
            if (c7545kb.f51010i) {
                c7545kb.f51010i = false;
                ArrayList arrayList = c7545kb.f51007f;
                c7545kb.f51007f = c7545kb.f51008g;
                c7545kb.f51008g = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7545kb.m32014k0(this.f50129a);
        C7545kb c7545kb = this.f50129a;
        synchronized (c7545kb.f51005d) {
            if (c7545kb.f51007f.isEmpty()) {
                c7545kb.f51003b.removeFrameCallback(this);
                c7545kb.f51010i = false;
            }
        }
    }
}
