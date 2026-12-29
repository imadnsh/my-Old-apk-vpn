package com.ironsource;

import java.util.Arrays;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.E12;
import p000.SB0;

/* renamed from: com.ironsource.Le */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3499Le {

    /* renamed from: a */
    public static final C3499Le f28895a = new C3499Le();

    /* renamed from: b */
    private static final String[] f28896b = {"com.ironsource.", "com.unity3d.mediation.", "com.unity3d.ironsourceads.", "com.unity3d.sdk."};

    /* renamed from: c */
    public static final int f28897c = -1;

    /* renamed from: d */
    private static final int f28898d = 256;

    /* renamed from: e */
    private static final int f28899e = 15;

    /* renamed from: f */
    private static final int f28900f = 1000;

    /* renamed from: g */
    private static final int f28901g = 8;

    /* renamed from: h */
    private static final String f28902h = "|";

    private C3499Le() {
    }

    /* renamed from: a */
    public static /* synthetic */ String m18962a(C3499Le c3499Le, StackTraceElement[] stackTraceElementArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c3499Le.m18969a(stackTraceElementArr, i);
    }

    /* renamed from: c */
    private final String m18964c(StackTraceElement stackTraceElement) {
        return m18967a(stackTraceElement) + ":" + stackTraceElement.getLineNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final CharSequence m18965d(StackTraceElement stackTraceElement) {
        AbstractC10379bz0.m10865q(stackTraceElement, "it");
        return f28895a.m18967a(stackTraceElement);
    }

    /* renamed from: b */
    public final int m18970b(StackTraceElement[] stackTraceElementArr) {
        AbstractC10379bz0.m10865q(stackTraceElementArr, "frames");
        int min = Math.min(stackTraceElementArr.length, 256);
        for (int i = 0; i < min; i++) {
            if (m18963b(stackTraceElementArr[i])) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public final String m18969a(StackTraceElement[] stackTraceElementArr, int i) {
        AbstractC10379bz0.m10865q(stackTraceElementArr, "frames");
        if (i < 0) {
            i = 0;
        }
        return String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(AbstractC8207tz.m34802X0(AbstractC8207tz.m34820p1(AbstractC7626li.m32297p0(i, stackTraceElementArr), 8), ";", null, null, new SB0(8), 30).hashCode())}, 1));
    }

    /* renamed from: b */
    private final boolean m18963b(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        if (className != null) {
            for (String str : f28896b) {
                if (E12.m1735v0(className, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final String m18967a(StackTraceElement stackTraceElement) {
        AbstractC10379bz0.m10865q(stackTraceElement, "frame");
        return AbstractC8323vk.m35212w(stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName());
    }

    /* renamed from: a */
    public final String m18968a(StackTraceElement[] stackTraceElementArr) {
        AbstractC10379bz0.m10865q(stackTraceElementArr, "frames");
        StringBuilder sb = new StringBuilder();
        int min = Math.min(stackTraceElementArr.length, 15);
        int i = 0;
        for (int i2 = 0; i2 < min; i2++) {
            String m18964c = m18964c(stackTraceElementArr[i2]);
            if (m18964c.length() + sb.length() + (i == 0 ? 0 : 1) > 1000) {
                break;
            }
            if (i > 0) {
                sb.append("|");
            }
            sb.append(m18964c);
            i++;
        }
        int length = stackTraceElementArr.length - i;
        if (length > 0) {
            sb.append("|");
            sb.append("+");
            sb.append(length);
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
