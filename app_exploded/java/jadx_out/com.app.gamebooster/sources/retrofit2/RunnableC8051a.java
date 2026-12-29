package retrofit2;

import retrofit2.DefaultCallAdapterFactory;

/* renamed from: retrofit2.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8051a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f56309a;

    /* renamed from: b */
    public final /* synthetic */ DefaultCallAdapterFactory.ExecutorCallbackCall.C80411 f56310b;

    /* renamed from: c */
    public final /* synthetic */ Callback f56311c;

    /* renamed from: d */
    public final /* synthetic */ Object f56312d;

    public /* synthetic */ RunnableC8051a(DefaultCallAdapterFactory.ExecutorCallbackCall.C80411 c80411, Callback callback, Object obj, int i) {
        this.f56309a = i;
        this.f56310b = c80411;
        this.f56311c = callback;
        this.f56312d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56309a) {
            case 0:
                this.f56310b.lambda$onResponse$0(this.f56311c, (Response) this.f56312d);
                break;
            default:
                this.f56310b.lambda$onFailure$1(this.f56311c, (Throwable) this.f56312d);
                break;
        }
    }
}
