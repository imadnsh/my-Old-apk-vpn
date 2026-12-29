package p000;

import p000.C13182t81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract /* synthetic */ class E22 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f3108a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f3109b;

    static {
        int[] iArr = new int[C13182t81.EnumC8152a.values().length];
        try {
            iArr[C13182t81.EnumC8152a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[C13182t81.EnumC8152a.CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[C13182t81.EnumC8152a.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[C13182t81.EnumC8152a.UNAUTHORIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[C13182t81.EnumC8152a.MISSING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f3108a = iArr;
        int[] iArr2 = new int[L22.values().length];
        try {
            iArr2[L22.SMS.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[L22.EMAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f3109b = iArr2;
    }
}
