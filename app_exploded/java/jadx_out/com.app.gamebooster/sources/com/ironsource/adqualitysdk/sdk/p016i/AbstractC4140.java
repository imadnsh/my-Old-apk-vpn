package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ՙ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4140 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass();
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    /* renamed from: ﾇ */
    public final C4574 m20663(C4431 c4431, C4740 c4740) {
        try {
            c4431.f32831.add(this);
            C4574 mo20496 = mo20496(c4431, c4740);
            c4431.m20775(this);
            return mo20496;
        } catch (AbstractC4345 e) {
            throw e;
        } catch (Throwable th) {
            throw new C4833(c4740, c4431, StringFog.decrypt("2iQaFDvfhlD6NR0PIJGECOwiCQ8skoZG63Y=\n", "n1Zoe0n/4yg=\n") + this + IOUtils.LINE_SEPARATOR_UNIX + th, th);
        }
    }

    /* renamed from: ﾒ */
    public int mo20521() {
        return 1;
    }

    /* renamed from: ﾒ */
    public abstract C4574 mo20496(C4431 c4431, C4740 c4740);

    /* renamed from: ﾒ */
    public int mo20522(C4431 c4431) {
        return 1;
    }
}
