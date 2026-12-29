package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum KJ0 implements InterfaceC10376by0 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_DIMENSION_TYPE(0),
    EXACT(1),
    WRAP(2),
    FILL(3),
    EXPAND(4),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f7854a;

    KJ0(int i) {
        this.f7854a = i;
    }

    /* renamed from: a */
    public final int m4102a() {
        if (this != UNRECOGNIZED) {
            return this.f7854a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
