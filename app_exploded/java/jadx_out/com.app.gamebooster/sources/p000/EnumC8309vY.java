package p000;

/* renamed from: vY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum EnumC8309vY implements InterfaceC10050Zx0 {
    CONNECTION_TYPE_UNSPECIFIED(0),
    CONNECTION_TYPE_WIFI(1),
    CONNECTION_TYPE_CELLULAR(2),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f59106a;

    EnumC8309vY(int i) {
        this.f59106a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f59106a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
