package p000;

/* renamed from: md2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum EnumC12109md2 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    STORE_TYPE_UNSPECIFIED(0),
    /* JADX INFO: Fake field, exist only in values array */
    STORE_TYPE_CUSTOM(1),
    /* JADX INFO: Fake field, exist only in values array */
    STORE_TYPE_APPLE_APP_STORE(2),
    STORE_TYPE_GOOGLE_PLAY(3),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f52618a;

    EnumC12109md2(int i) {
        this.f52618a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f52618a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
