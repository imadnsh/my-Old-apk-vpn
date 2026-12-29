package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.Application;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮞ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4768 {

    /* renamed from: ｋ */
    public static AbstractC4768 f34178;

    /* renamed from: ﾒ */
    public boolean f34180 = false;

    /* renamed from: ﾇ */
    public final HashSet f34179 = new HashSet();

    static {
        StringFog.decrypt("Y4XrSC8ZeLZCjOdTLRlRk02a8E8gEEaMQZvyQy0Q\n", "JOmEKk51NN8=\n");
    }

    /* renamed from: ﾇ */
    public static synchronized AbstractC4768 m21015() {
        AbstractC4768 abstractC4768;
        synchronized (AbstractC4768.class) {
            try {
                if (f34178 == null) {
                    f34178 = new C4820();
                }
                abstractC4768 = f34178;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC4768;
    }

    /* renamed from: ﻛ */
    public abstract boolean mo21016();

    /* renamed from: ｋ */
    public final synchronized ArrayList m21017() {
        return new ArrayList(this.f34179);
    }

    /* renamed from: ﾒ */
    public abstract Activity mo21018();

    /* renamed from: ﾒ */
    public abstract void mo21019(Application application, Activity activity);

    /* renamed from: ﾒ */
    public final synchronized void m21020(C4507 c4507) {
        this.f34179.add(c4507);
    }
}
