package p000;

import com.facebook.react.devsupport.LogBoxModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class JR0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f7136a;

    /* renamed from: b */
    public final /* synthetic */ LogBoxModule f7137b;

    public /* synthetic */ JR0(LogBoxModule logBoxModule, int i) {
        this.f7136a = i;
        this.f7137b = logBoxModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7136a) {
            case 0:
                LogBoxModule.hide$lambda$1(this.f7137b);
                break;
            case 1:
                LogBoxModule.invalidate$lambda$2(this.f7137b);
                break;
            default:
                LogBoxModule.show$lambda$0(this.f7137b);
                break;
        }
    }
}
