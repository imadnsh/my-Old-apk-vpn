package p000;

/* renamed from: cu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6396cu implements InterfaceC9840Wa0 {

    /* renamed from: a */
    public static final C6396cu f42875a = new C6396cu();

    /* renamed from: b */
    public static Boolean f42876b;

    @Override // p000.InterfaceC9840Wa0
    /* renamed from: b */
    public final void mo7967b(boolean z) {
        f42876b = Boolean.valueOf(z);
    }

    @Override // p000.InterfaceC9840Wa0
    /* renamed from: e */
    public final boolean mo7970e() {
        Boolean bool = f42876b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw AbstractC0804Lz.m4600q("canFocus is read before it is written");
    }
}
