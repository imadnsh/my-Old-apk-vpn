package p000;

/* renamed from: ES */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0292ES implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f3403a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0622JS f3404b;

    public /* synthetic */ RunnableC0292ES(AbstractC0622JS abstractC0622JS, int i) {
        this.f3403a = i;
        this.f3404b = abstractC0622JS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3403a) {
            case 0:
                AbstractC0622JS abstractC0622JS = this.f3404b;
                abstractC0622JS.f7147g.f53997b.edit().putBoolean("inspector_debug", !r1.f53997b.getBoolean("inspector_debug", false)).apply();
                abstractC0622JS.f7142b.m8098b();
                break;
            case 1:
                this.f3404b.m3797C();
                break;
            case 2:
                ((C7983qq) this.f3404b).mo622u();
                break;
            default:
                this.f3404b.mo625x();
                break;
        }
    }
}
