package com.facebook.yoga;

import p000.AbstractC9327Mm1;
import p000.InterfaceC7613lV;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@InterfaceC7613lV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class YogaLogLevel {

    /* renamed from: a */
    public static final YogaLogLevel f26886a;

    /* renamed from: b */
    public static final YogaLogLevel f26887b;

    /* renamed from: c */
    public static final YogaLogLevel f26888c;

    /* renamed from: d */
    public static final YogaLogLevel f26889d;

    /* renamed from: e */
    public static final YogaLogLevel f26890e;

    /* renamed from: f */
    public static final YogaLogLevel f26891f;

    /* renamed from: g */
    public static final /* synthetic */ YogaLogLevel[] f26892g;

    static {
        YogaLogLevel yogaLogLevel = new YogaLogLevel("ERROR", 0);
        f26886a = yogaLogLevel;
        YogaLogLevel yogaLogLevel2 = new YogaLogLevel("WARN", 1);
        f26887b = yogaLogLevel2;
        YogaLogLevel yogaLogLevel3 = new YogaLogLevel("INFO", 2);
        f26888c = yogaLogLevel3;
        YogaLogLevel yogaLogLevel4 = new YogaLogLevel("DEBUG", 3);
        f26889d = yogaLogLevel4;
        YogaLogLevel yogaLogLevel5 = new YogaLogLevel("VERBOSE", 4);
        f26890e = yogaLogLevel5;
        YogaLogLevel yogaLogLevel6 = new YogaLogLevel("FATAL", 5);
        f26891f = yogaLogLevel6;
        f26892g = new YogaLogLevel[]{yogaLogLevel, yogaLogLevel2, yogaLogLevel3, yogaLogLevel4, yogaLogLevel5, yogaLogLevel6};
    }

    @InterfaceC7613lV
    public static YogaLogLevel fromInt(int i) {
        if (i == 0) {
            return f26886a;
        }
        if (i == 1) {
            return f26887b;
        }
        if (i == 2) {
            return f26888c;
        }
        if (i == 3) {
            return f26889d;
        }
        if (i == 4) {
            return f26890e;
        }
        if (i == 5) {
            return f26891f;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown enum value: "));
    }

    public static YogaLogLevel valueOf(String str) {
        return (YogaLogLevel) Enum.valueOf(YogaLogLevel.class, str);
    }

    public static YogaLogLevel[] values() {
        return (YogaLogLevel[]) f26892g.clone();
    }
}
