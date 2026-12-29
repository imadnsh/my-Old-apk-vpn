package p000;

import expo.modules.kotlin.jni.JNIDeallocator;
import java.lang.ref.Reference;

/* renamed from: Fz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8974Fz0 extends Thread {

    /* renamed from: a */
    public final /* synthetic */ int f4708a = 0;

    /* renamed from: b */
    public final /* synthetic */ Object f4709b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8974Fz0(JNIDeallocator jNIDeallocator) {
        super("Expo JNI deallocator");
        this.f4709b = jNIDeallocator;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f4708a) {
            case 0:
                JNIDeallocator jNIDeallocator = (JNIDeallocator) this.f4709b;
                while (!isInterrupted()) {
                    try {
                        Reference remove = jNIDeallocator.f44515a.remove();
                        synchronized (jNIDeallocator) {
                        }
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                return;
            case 1:
                do {
                    try {
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                } while (((AbstractC14045yU1) this.f4709b).m36099j());
                return;
            default:
                ((InterfaceC13254te0) this.f4709b).invoke();
                return;
        }
    }

    public C8974Fz0(InterfaceC13254te0 interfaceC13254te0) {
        this.f4709b = interfaceC13254te0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8974Fz0(AbstractC14045yU1 abstractC14045yU1) {
        super("ExoPlayer:SimpleDecoder");
        this.f4709b = abstractC14045yU1;
    }
}
