package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: oC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BinderC12377oC2 extends AbstractBinderC14169zB2 {

    /* renamed from: b */
    public final C13154sz0 f53837b;

    /* renamed from: c */
    public final TaskCompletionSource f53838c;

    /* renamed from: d */
    public final /* synthetic */ C12869rC2 f53839d;

    /* renamed from: e */
    public final /* synthetic */ C12869rC2 f53840e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC12377oC2(C12869rC2 c12869rC2, TaskCompletionSource taskCompletionSource, String str) {
        super(0);
        this.f53840e = c12869rC2;
        C13154sz0 c13154sz0 = new C13154sz0("OnRequestInstallCallback", 1);
        this.f53839d = c12869rC2;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.f53837b = c13154sz0;
        this.f53838c = taskCompletionSource;
    }
}
