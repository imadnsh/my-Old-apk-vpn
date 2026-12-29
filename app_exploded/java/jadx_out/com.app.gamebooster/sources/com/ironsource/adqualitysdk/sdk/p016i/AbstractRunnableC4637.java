package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ι */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractRunnableC4637 implements Runnable {

    /* renamed from: ﾒ */
    public static final String f33630 = StringFog.decrypt("tjm0aR0ateKMFYZqFxo=\n", "4nvnCHt/55c=\n");

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo20469();
        } catch (Throwable th) {
            try {
                mo20717(th);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ﾒ */
    public abstract void mo20469();

    /* renamed from: ﾒ */
    public void mo20717(Throwable th) {
        String str = f33630;
        String str2 = StringFog.decrypt("IMzsx3/3Fq1F3fLJfqRf\n", "Zb6eqA3Xf8M=\n") + getClass().getName();
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("fmTC6Ug+\n", "PQijmjsWv5Q=\n"));
        sb.append(getClass().getName());
        try {
            AbstractC4831.m21034(str, str2, AbstractC4697.m20998("0A==\n", "+TQ4gpgmgYQ=\n", sb), th, null, null, false, false, false);
        } catch (Throwable unused) {
        }
        AbstractC4050.m20618(str, StringFog.decrypt("oOMAv34KA8/F8h6xf1lK\n", "5ZFy0AwqaqE=\n") + getClass().getName());
        AbstractC4050.m20627(str, str, StringFog.decrypt("Co+I+Gi+6/w=\n", "Tur8mQHSmMY=\n"), th, null, false);
    }
}
