package p000;

/* renamed from: z62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14154z62 extends AbstractRunnableC13014s62 {

    /* renamed from: c */
    public final Runnable f61633c;

    public C14154z62(long j, Runnable runnable, boolean z) {
        super(j, z);
        this.f61633c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f61633c.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f61633c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC6490eM.m29044M(runnable));
        sb.append(", ");
        sb.append(this.f56701a);
        sb.append(", ");
        return GD0.m2531m(sb, this.f56702b ? "Blocking" : "Non-blocking", ']');
    }
}
