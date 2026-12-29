package p000;

/* renamed from: cu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC10529cu1 implements InterfaceC10213ay0 {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);


    /* renamed from: a */
    public final int f42882a;

    EnumC10529cu1(int i) {
        this.f42882a = i;
    }

    @Override // p000.InterfaceC10213ay0
    public final int getNumber() {
        return this.f42882a;
    }
}
