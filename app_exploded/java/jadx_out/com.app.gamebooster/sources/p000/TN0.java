package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum TN0 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    LIFECYCLE_EVENT_TYPE_UNSPECIFIED(0),
    LIFECYCLE_EVENT_TYPE_BACKGROUND(1),
    LIFECYCLE_EVENT_TYPE_FOREGROUND(2),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f14675a;

    TN0(int i) {
        this.f14675a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f14675a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
