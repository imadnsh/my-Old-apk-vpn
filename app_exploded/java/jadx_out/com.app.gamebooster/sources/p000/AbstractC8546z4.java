package p000;

import com.adjust.sdk.ActivityKind;

/* renamed from: z4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract /* synthetic */ class AbstractC8546z4 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f61613a;

    static {
        int[] iArr = new int[ActivityKind.values().length];
        f61613a = iArr;
        try {
            iArr[ActivityKind.SESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f61613a[ActivityKind.EVENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f61613a[ActivityKind.CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f61613a[ActivityKind.ATTRIBUTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f61613a[ActivityKind.INFO.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f61613a[ActivityKind.GDPR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f61613a[ActivityKind.AD_REVENUE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f61613a[ActivityKind.SUBSCRIPTION.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f61613a[ActivityKind.THIRD_PARTY_SHARING.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f61613a[ActivityKind.MEASUREMENT_CONSENT.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f61613a[ActivityKind.PURCHASE_VERIFICATION.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
