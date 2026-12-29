package p000;

import java.lang.ref.WeakReference;

/* renamed from: eo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC6520eo implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f44407a;

    /* renamed from: b */
    public final WeakReference f44408b;

    public RunnableC6520eo(C6587fo c6587fo) {
        this.f44407a = 0;
        this.f44408b = new WeakReference(c6587fo);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44407a) {
            case 0:
                WeakReference weakReference = this.f44408b;
                if (weakReference.get() != null) {
                    ((C6587fo) weakReference.get()).m29641q();
                    break;
                }
                break;
            case 1:
                WeakReference weakReference2 = this.f44408b;
                if (weakReference2.get() != null) {
                    ((C7914po) weakReference2.get()).f55094m = false;
                    break;
                }
                break;
            default:
                WeakReference weakReference3 = this.f44408b;
                if (weakReference3.get() != null) {
                    ((C7914po) weakReference3.get()).f55095n = false;
                    break;
                }
                break;
        }
    }

    public RunnableC6520eo(C7914po c7914po, int i) {
        this.f44407a = i;
        switch (i) {
            case 2:
                this.f44408b = new WeakReference(c7914po);
                break;
            default:
                this.f44408b = new WeakReference(c7914po);
                break;
        }
    }
}
