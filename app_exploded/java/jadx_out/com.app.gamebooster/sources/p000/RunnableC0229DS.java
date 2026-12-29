package p000;

/* renamed from: DS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0229DS implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2674a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0622JS f2675b;

    /* renamed from: c */
    public final /* synthetic */ boolean f2676c;

    public /* synthetic */ RunnableC0229DS(AbstractC0622JS abstractC0622JS, boolean z, int i) {
        this.f2674a = i;
        this.f2675b = abstractC0622JS;
        this.f2676c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2674a) {
            case 0:
                AbstractC0622JS abstractC0622JS = this.f2675b;
                abstractC0622JS.f7147g.f53997b.edit().putBoolean("hot_module_replacement", this.f2676c).apply();
                ((C7983qq) abstractC0622JS).mo622u();
                break;
            default:
                this.f2675b.f7147g.f53997b.edit().putBoolean("fps_debug", this.f2676c).apply();
                break;
        }
    }
}
