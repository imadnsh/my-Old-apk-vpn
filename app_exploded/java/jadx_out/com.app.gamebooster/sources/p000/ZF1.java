package p000;

import p000.C13182t81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class ZF1 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f19117a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f19118b;

    static {
        int[] iArr = new int[C22.values().length];
        try {
            iArr[C22.EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[C22.SMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f19117a = iArr;
        int[] iArr2 = new int[C13182t81.EnumC8152a.values().length];
        try {
            iArr2[C13182t81.EnumC8152a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[C13182t81.EnumC8152a.UNAUTHORIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[C13182t81.EnumC8152a.MISSING.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        f19118b = iArr2;
    }
}
