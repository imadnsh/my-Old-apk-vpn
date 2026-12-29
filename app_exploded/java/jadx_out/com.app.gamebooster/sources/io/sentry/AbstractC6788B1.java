package io.sentry;

import io.sentry.rrweb.EnumC7342c;
import io.sentry.rrweb.EnumC7343d;

/* renamed from: io.sentry.B1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC6788B1 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f47348a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f47349b;

    static {
        int[] iArr = new int[EnumC7342c.values().length];
        f47349b = iArr;
        try {
            iArr[EnumC7342c.IncrementalSnapshot.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f47349b[EnumC7342c.Meta.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f47349b[EnumC7342c.Custom.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC7343d.values().length];
        f47348a = iArr2;
        try {
            iArr2[EnumC7343d.MouseInteraction.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f47348a[EnumC7343d.TouchMove.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
