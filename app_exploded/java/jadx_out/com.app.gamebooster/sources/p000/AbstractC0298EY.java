package p000;

import p000.Le2;

/* renamed from: EY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC0298EY {

    /* renamed from: a */
    public static final /* synthetic */ int[] f3455a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f3456b;

    static {
        int[] iArr = new int[Le2.EnumC0781a.values().length];
        try {
            iArr[Le2.EnumC0781a.SESSION_TIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Le2.EnumC0781a.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f3455a = iArr;
        int[] iArr2 = new int[Le2.EnumC0782b.values().length];
        try {
            iArr2[Le2.EnumC0782b.LESS_THAN.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[Le2.EnumC0782b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[Le2.EnumC0782b.GREATER_THAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[Le2.EnumC0782b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[Le2.EnumC0782b.EQUAL_TO.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[Le2.EnumC0782b.NOT_EQUAL_TO.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        f3456b = iArr2;
    }
}
