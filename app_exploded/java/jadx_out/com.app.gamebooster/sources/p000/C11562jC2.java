package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: jC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11562jC2 extends AbstractRunnableC11236hC2 {

    /* renamed from: b */
    public final /* synthetic */ TaskCompletionSource f49876b;

    /* renamed from: c */
    public final /* synthetic */ VB2 f49877c;

    /* renamed from: d */
    public final /* synthetic */ C13358uC2 f49878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11562jC2(C13358uC2 c13358uC2, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, VB2 vb2) {
        super(taskCompletionSource);
        this.f49876b = taskCompletionSource2;
        this.f49877c = vb2;
        this.f49878d = c13358uC2;
    }

    @Override // p000.AbstractRunnableC11236hC2
    /* renamed from: a */
    public final void mo7594a() {
        synchronized (this.f49878d.f58289f) {
            try {
                C13358uC2 c13358uC2 = this.f49878d;
                TaskCompletionSource taskCompletionSource = this.f49876b;
                c13358uC2.f58288e.add(taskCompletionSource);
                Task task = taskCompletionSource.getTask();
                C11254hL1 c11254hL1 = new C11254hL1();
                c11254hL1.f46234a = c13358uC2;
                c11254hL1.f46235b = taskCompletionSource;
                task.addOnCompleteListener(c11254hL1);
                if (this.f49878d.f58294k.getAndIncrement() > 0) {
                    this.f49878d.f58285b.m33171c("Already connected to the service.", new Object[0]);
                }
                C13358uC2.m34855b(this.f49878d, this.f49877c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
