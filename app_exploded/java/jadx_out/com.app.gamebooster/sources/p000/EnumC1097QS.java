package p000;

/* renamed from: QS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC1097QS implements InterfaceC10050Zx0 {
    DEVELOPER_CONSENT_TYPE_UNSPECIFIED(0),
    DEVELOPER_CONSENT_TYPE_CUSTOM(1),
    DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL(2),
    DEVELOPER_CONSENT_TYPE_PIPL_CONSENT(3),
    DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT(4),
    DEVELOPER_CONSENT_TYPE_GDPR_CONSENT(5),
    DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT(6),
    DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT(7),
    DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT(8),
    DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL(9),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f12485a;

    EnumC1097QS(int i) {
        this.f12485a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f12485a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
