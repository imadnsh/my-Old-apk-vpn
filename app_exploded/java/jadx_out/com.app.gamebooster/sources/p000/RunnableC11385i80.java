package p000;

import com.google.firebase.installations.FirebaseInstallations;

/* renamed from: i80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC11385i80 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46924a;

    /* renamed from: b */
    public final /* synthetic */ FirebaseInstallations f46925b;

    /* renamed from: c */
    public final /* synthetic */ boolean f46926c;

    public /* synthetic */ RunnableC11385i80(FirebaseInstallations firebaseInstallations, boolean z, int i) {
        this.f46924a = i;
        this.f46925b = firebaseInstallations;
        this.f46926c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46924a) {
            case 0:
                this.f46925b.lambda$doRegistrationOrRefresh$3(this.f46926c);
                break;
            default:
                this.f46925b.lambda$getToken$2(this.f46926c);
                break;
        }
    }
}
