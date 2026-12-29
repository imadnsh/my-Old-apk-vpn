package p000;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: kC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11725kC2 extends AbstractRunnableC12051mC2 {

    /* renamed from: b */
    public final /* synthetic */ int f50684b = 0;

    /* renamed from: c */
    public final /* synthetic */ TaskCompletionSource f50685c;

    /* renamed from: d */
    public final /* synthetic */ Object f50686d;

    /* renamed from: e */
    public final /* synthetic */ Object f50687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11725kC2(C12869rC2 c12869rC2, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f50687e = c12869rC2;
        this.f50686d = str;
        this.f50685c = taskCompletionSource2;
    }

    @Override // p000.AbstractRunnableC12051mC2
    /* renamed from: a */
    public final void mo31889a() {
        switch (this.f50684b) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.f50685c;
                C12869rC2 c12869rC2 = (C12869rC2) this.f50687e;
                String str = (String) this.f50686d;
                try {
                    c12869rC2.f56005a.f60228m.mo4675c(c12869rC2.f56006b, C12869rC2.m33780a(c12869rC2, str), new BinderC12377oC2(c12869rC2, taskCompletionSource, str));
                    return;
                } catch (RemoteException e) {
                    C13154sz0 c13154sz0 = C12869rC2.f56003e;
                    Object[] objArr = {str};
                    c13154sz0.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        AbstractC6925S.m30752i("PlayCore", C13154sz0.m34517c(c13154sz0.f57455a, "requestUpdateInfo(%s)", objArr), e);
                    }
                    taskCompletionSource.trySetException(new RuntimeException(e));
                    return;
                }
            default:
                synchronized (((C13847xC2) this.f50687e).f60221f) {
                    try {
                        C13847xC2 c13847xC2 = (C13847xC2) this.f50687e;
                        TaskCompletionSource taskCompletionSource2 = this.f50685c;
                        c13847xC2.f60220e.add(taskCompletionSource2);
                        taskCompletionSource2.getTask().addOnCompleteListener(new PH1(c13847xC2, taskCompletionSource2));
                        if (((C13847xC2) this.f50687e).f60226k.getAndIncrement() > 0) {
                            ((C13847xC2) this.f50687e).f60217b.m34518a("Already connected to the service.", new Object[0]);
                        }
                        C13847xC2.m35669b((C13847xC2) this.f50687e, (C11725kC2) this.f50686d);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11725kC2(C13847xC2 c13847xC2, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, C11725kC2 c11725kC2) {
        super(taskCompletionSource);
        this.f50687e = c13847xC2;
        this.f50685c = taskCompletionSource2;
        this.f50686d = c11725kC2;
    }
}
