package p000;

/* renamed from: z5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum EnumC8547z5 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    AD_REVENUE_ORIGIN_UNSPECIFIED(0),
    AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION(1),
    /* JADX INFO: Fake field, exist only in values array */
    AD_REVENUE_ORIGIN_MANUAL_COLLECTION(2),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f61622a;

    EnumC8547z5(int i) {
        this.f61622a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f61622a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
