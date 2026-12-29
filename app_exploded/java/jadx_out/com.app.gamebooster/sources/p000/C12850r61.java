package p000;

import com.facebook.react.bridge.Promise;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.invertase.firebase.config.NativeRNFBTurboConfig;

/* renamed from: r61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C12850r61 implements OnCompleteListener {

    /* renamed from: a */
    public final /* synthetic */ int f55947a;

    /* renamed from: b */
    public final /* synthetic */ NativeRNFBTurboConfig f55948b;

    /* renamed from: c */
    public final /* synthetic */ Promise f55949c;

    /* renamed from: d */
    public final /* synthetic */ String f55950d;

    public /* synthetic */ C12850r61(NativeRNFBTurboConfig nativeRNFBTurboConfig, Promise promise, String str, int i) {
        this.f55947a = i;
        this.f55948b = nativeRNFBTurboConfig;
        this.f55949c = promise;
        this.f55950d = str;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f55947a) {
            case 0:
                this.f55948b.lambda$setConfigSettings$4(this.f55949c, this.f55950d, task);
                break;
            case 1:
                this.f55948b.lambda$activate$0(this.f55949c, this.f55950d, task);
                break;
            case 2:
                this.f55948b.lambda$setCustomSignals$8(this.f55949c, this.f55950d, task);
                break;
            case 3:
                this.f55948b.lambda$fetch$1(this.f55949c, this.f55950d, task);
                break;
            case 4:
                this.f55948b.lambda$setDefaults$5(this.f55949c, this.f55950d, task);
                break;
            case 5:
                this.f55948b.lambda$setDefaultsFromResource$6(this.f55949c, this.f55950d, task);
                break;
            case 6:
                this.f55948b.lambda$fetchAndActivate$2(this.f55949c, this.f55950d, task);
                break;
            case 7:
                this.f55948b.lambda$ensureInitialized$7(this.f55949c, this.f55950d, task);
                break;
            default:
                this.f55948b.lambda$reset$3(this.f55949c, this.f55950d, task);
                break;
        }
    }
}
