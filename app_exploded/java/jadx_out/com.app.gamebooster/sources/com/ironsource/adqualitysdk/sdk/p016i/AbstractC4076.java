package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ϯ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC4076 extends AbstractC4639 implements InterfaceC4189 {

    /* renamed from: ﻛ */
    public String f31744;

    /* renamed from: ｋ */
    public String f31745;

    /* renamed from: ﾇ */
    public final String f31746;

    /* renamed from: ﾒ */
    public Map f31747;

    /* renamed from: ﻐ */
    public static final String f31743 = StringFog.decrypt("LBFlkvJt1H47H0ex9XLRQjE=\n", "X3QR1IcBuC0=\n");

    /* renamed from: ﻏ */
    public static final String f31742 = StringFog.decrypt("ZphybRdY9mJkvVFqCF3KaFyOQA==\n", "D+s0GHs0pQY=\n");

    /* renamed from: ﺙ */
    public static final String f31741 = StringFog.decrypt("QSZYFGvhF3A=\n", "JkMsVweAZAM=\n");

    /* renamed from: ﱡ */
    public static final String f31740 = StringFog.decrypt("TfnH\n", "JJezbB2pcoo=\n");

    /* renamed from: ﱟ */
    public static final String f31739 = StringFog.decrypt("FA8lvA==\n", "eGBL2xHK0JM=\n");

    /* renamed from: ﮐ */
    public static final String f31738 = StringFog.decrypt("sIPMsNuT\n", "1Oy50rf21Wg=\n");

    /* renamed from: ﮌ */
    public static final String f31737 = StringFog.decrypt("rrTfUls=\n", "yNiwMy9jYhc=\n");

    /* renamed from: ﮉ */
    public static final String f31736 = StringFog.decrypt("88RNVg==\n", "kasiOtGZo24=\n");

    /* renamed from: ﭸ */
    public static final String f31735 = StringFog.decrypt("9Fga4Q==\n", "lzB7k8F11QI=\n");

    /* renamed from: ﭴ */
    public static final String f31734 = StringFog.decrypt("ONG/4w==\n", "WqjLhtKuLoo=\n");

    /* renamed from: ﭖ */
    public static final String f31733 = StringFog.decrypt("qRWddQ==\n", "33r0EYedbR0=\n");

    /* renamed from: ףּ */
    public static final String f31732 = StringFog.decrypt("VRxm6gE=\n", "JnQJmHXs0u8=\n");

    public AbstractC4076(String str) {
        this.f31746 = str;
    }

    /* renamed from: ﻏ */
    public boolean mo20592() {
        return this instanceof C3967;
    }

    /* renamed from: ﻐ */
    public boolean mo20589() {
        return this instanceof C4001;
    }

    /* renamed from: ﻛ */
    public abstract String mo20460();

    /* renamed from: ｋ */
    public final synchronized String m20647() {
        try {
            if (!TextUtils.isEmpty(this.f31744)) {
                if (this.f31744.equals(StringFog.decrypt("ypPuy0nHyw==\n", "j92viQWCj1E=\n"))) {
                }
            }
            this.f31744 = mo20460();
        } catch (Throwable th) {
            throw th;
        }
        return this.f31744;
    }

    /* renamed from: ﾇ */
    public abstract HashMap mo20462();

    /* renamed from: ﾒ */
    public abstract Class mo20461(String str);

    /* renamed from: ﾒ */
    public String mo20467() {
        String str = this.f31745;
        return str != null ? str : m20647();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4189
    /* renamed from: ﾒ */
    public final Object mo20468(C4740 c4740, String str, ArrayList arrayList, C4293 c4293, C4431 c4431) {
        InterfaceC4077 interfaceC4077 = (InterfaceC4077) this.f31747.get(str);
        try {
        } catch (Exception e) {
            String str2 = this.f31746;
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("01rn/OjZMTv/RPCz/4EjMONc/P392Q==\n", "liiVk5r5RlM=\n"));
            sb.append(this.f31746);
            AbstractC4455.m20810(str2, AbstractC4697.m20998("YQ==\n", "RpOI+DBT+3Q=\n", AbstractC4229.m20707("7wo=\n", "zy1f5wxuxvc=\n", sb, str)), e, null);
        }
        if (interfaceC4077 != null) {
            return interfaceC4077.mo20459(arrayList, c4293);
        }
        new C3833c0(c4740, c4431, this.f31746, str).m20744(this.f31746);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Class] */
    /* renamed from: ﾒ */
    public final Class m20648(String str, boolean z) {
        char c;
        try {
            if (str.contains(StringFog.decrypt("fw==\n", "UV2a1tey8VM=\n"))) {
                String str2 = AbstractC4492.f33021;
                try {
                    str = Class.forName(str);
                    return str;
                } catch (Throwable th) {
                    if (z) {
                        AbstractC4455.m20810(AbstractC4492.f33021, StringFog.decrypt("8o+nAQFo\n", "sePGcnJIyYs=\n") + str + StringFog.decrypt("hRwQP322c/LLFg==\n", "pXJ/S13QHIc=\n"), th, null);
                    }
                    return null;
                }
            }
            switch (str.hashCode()) {
                case -1325958191:
                    if (str.equals(f31738)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 104431:
                    if (str.equals(f31740)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3029738:
                    if (str.equals(f31736)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3039496:
                    if (str.equals(f31734)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3052374:
                    if (str.equals(f31735)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3327612:
                    if (str.equals(f31739)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3625364:
                    if (str.equals(f31733)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 97526364:
                    if (str.equals(f31737)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109413500:
                    if (str.equals(f31732)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return Integer.TYPE;
                case 1:
                    return Long.TYPE;
                case 2:
                    return Double.TYPE;
                case 3:
                    return Float.TYPE;
                case 4:
                    return Boolean.TYPE;
                case 5:
                    return Character.TYPE;
                case 6:
                    return Byte.TYPE;
                case 7:
                    return Void.TYPE;
                case '\b':
                    return Short.TYPE;
                default:
                    return mo20461(str);
            }
        } catch (Throwable th2) {
            if (z) {
                AbstractC4455.m20810(this.f31746, AbstractC4697.m20998("FWEmbCNwJIZbaw==\n", "NQ9JGAMWS/M=\n", AbstractC4229.m20707("bYtJKhYo\n", "LucoWWUI7bw=\n", new StringBuilder(), str)), th2, null);
            }
            return null;
        }
    }

    /* renamed from: ﾒ */
    public final void m20649(InterfaceC4213 interfaceC4213, C4293 c4293, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, interfaceC4213);
            C4740.m21004(c4293.f32442, str, true, false, arrayList);
            C4740 c4740 = c4293.f32442;
            C4331 c4331 = new C4331(c4293, str, false, arrayList);
            c4740.getClass();
            try {
                AbstractC3865n.m20536(c4331);
            } catch (Throwable unused) {
            }
            C4740 c47402 = c4293.f32442;
            C4331 c43312 = new C4331(c4293, str, true, arrayList);
            c47402.getClass();
            try {
                AbstractC3865n.m20534(new C4169(c43312));
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            AbstractC4455.m20810(this.f31746, StringFog.decrypt("rewpLQP6QH/I\n", "6J5bQnHaKRE=\n") + this, th, null);
        }
    }
}
