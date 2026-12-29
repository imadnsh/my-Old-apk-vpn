package p000;

/* renamed from: p51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC12521p51 implements InterfaceC10050Zx0 {
    SHOW_COMPLETION_STATE_UNSPECIFIED(0),
    SHOW_COMPLETION_STATE_SKIPPED(1),
    SHOW_COMPLETION_STATE_COMPLETED(2),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f54572a;

    EnumC12521p51(int i) {
        this.f54572a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f54572a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
