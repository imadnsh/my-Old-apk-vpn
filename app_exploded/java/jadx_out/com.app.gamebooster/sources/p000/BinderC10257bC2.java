package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: bC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BinderC10257bC2 extends AbstractBinderC14169zB2 {

    /* renamed from: b */
    public final C12538pB0 f21706b;

    /* renamed from: c */
    public final TaskCompletionSource f21707c;

    /* renamed from: d */
    public final /* synthetic */ C10910fC2 f21708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC10257bC2(C10910fC2 c10910fC2, TaskCompletionSource taskCompletionSource) {
        super(1);
        C12538pB0 c12538pB0 = new C12538pB0("OnRequestInstallCallback", 1);
        this.f21708d = c10910fC2;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f21706b = c12538pB0;
        this.f21707c = taskCompletionSource;
    }
}
