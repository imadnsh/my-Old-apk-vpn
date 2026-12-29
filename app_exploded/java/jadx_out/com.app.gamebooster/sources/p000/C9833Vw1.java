package p000;

import com.facebook.react.bridge.Promise;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.reactnativegooglesignin.RNGoogleSigninModule;

/* renamed from: Vw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9833Vw1 implements OnCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ int f16585a;

    /* renamed from: b */
    public final /* synthetic */ RNGoogleSigninModule f16586b;

    /* renamed from: c */
    public final /* synthetic */ Promise f16587c;

    public /* synthetic */ C9833Vw1(RNGoogleSigninModule rNGoogleSigninModule, Promise promise, int i) {
        this.f16585a = i;
        this.f16586b = rNGoogleSigninModule;
        this.f16587c = promise;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f16585a) {
            case 0:
                this.f16586b.lambda$signOut$3(this.f16587c, task);
                break;
            default:
                this.f16586b.lambda$revokeAccess$4(this.f16587c, task);
                break;
        }
    }
}
