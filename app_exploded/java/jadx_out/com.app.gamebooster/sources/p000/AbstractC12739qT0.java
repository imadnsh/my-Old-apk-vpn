package p000;

import p000.C13182t81;

/* renamed from: qT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC12739qT0 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f55609a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f55610b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f55611c;

    static {
        int[] iArr = new int[P20.values().length];
        try {
            iArr[P20.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[P20.FAIL_CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[P20.FAIL_NORETRY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f55609a = iArr;
        int[] iArr2 = new int[C13182t81.EnumC8152a.values().length];
        try {
            iArr2[C13182t81.EnumC8152a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[C13182t81.EnumC8152a.UNAUTHORIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f55610b = iArr2;
        int[] iArr3 = new int[L22.values().length];
        try {
            iArr3[L22.SMS.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[L22.EMAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f55611c = iArr3;
    }
}
