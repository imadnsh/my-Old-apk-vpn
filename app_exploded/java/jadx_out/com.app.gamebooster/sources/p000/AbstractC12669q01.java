package p000;

/* renamed from: q01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC12669q01 implements InterfaceC10839ep0 {
    /* renamed from: a */
    public abstract boolean mo10631a();

    /* renamed from: b */
    public abstract void mo10632b();

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        if (mo10631a()) {
            PS0.m5640g("Recovering missing push subscription ID in the config model store.", null);
            mo10632b();
        }
    }
}
