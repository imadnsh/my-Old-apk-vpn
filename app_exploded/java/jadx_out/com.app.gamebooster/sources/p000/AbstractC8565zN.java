package p000;

/* renamed from: zN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8565zN extends AbstractC6779im {
    public final void finalize() {
        if (isClosed()) {
            return;
        }
        AbstractC13498v50.m35075u("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
