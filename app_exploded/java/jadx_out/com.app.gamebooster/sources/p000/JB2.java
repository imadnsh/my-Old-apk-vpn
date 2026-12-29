package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JB2 extends ResultReceiver {

    /* renamed from: a */
    public final /* synthetic */ TaskCompletionSource f6951a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JB2(Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f6951a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.f6951a.trySetResult(null);
    }
}
