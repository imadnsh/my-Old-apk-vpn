package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Κ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C4049 {

    /* renamed from: ﻛ */
    public static final String f31587 = StringFog.decrypt("Bd5QEb4pMOA96GQVqiAq4APfbwGtJC37Ng==\n", "RLoBZN9FWZQ=\n");

    /* renamed from: ｋ */
    public final long f31588;

    /* renamed from: ﾇ */
    public final C3836d0 f31589;

    /* renamed from: ﾒ */
    public final Context f31590;

    public C4049(Context context, C3836d0 c3836d0, long j) {
        this.f31590 = context;
        this.f31589 = c3836d0;
        this.f31588 = j;
        new C4741(context);
    }

    /* renamed from: ﾒ */
    public final JSONObject m20617(boolean z) {
        JSONObject mo20616 = mo20616(IronSourceNetworkBridge.jsonObjectInit(), z, true, false);
        try {
            String string = this.f31590.getSharedPreferences(AbstractC3830b0.f30754, 0).getString(AbstractC3830b0.f30753, null);
            if (TextUtils.isEmpty(string)) {
                return mo20616;
            }
            mo20616.put(StringFog.decrypt("+gg3QA==\n", "k2xRKURNxig=\n"), string);
            return mo20616;
        } catch (Throwable th) {
            String str = AbstractC3830b0.f30755;
            AbstractC4050.m20627(str, str, StringFog.decrypt("bGrlPIASr9IPZPQ0xCnmz1t8sBGAD6jPS2P5cJATqMxcav4=\n", "LwWQUOR8iKY=\n"), th, null, false);
            return mo20616;
        }
    }

    /* renamed from: ﾒ */
    public JSONObject mo20616(JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        if (jSONObject == null) {
            jSONObject = IronSourceNetworkBridge.jsonObjectInit();
        }
        JSONObject m20963 = AbstractC4666.m20963(jSONObject, false);
        if (!TextUtils.isEmpty(this.f31589.f30767)) {
            m20963.put(StringFog.decrypt("3oZPi6uI\n", "v/Y/wM7x+S0=\n"), this.f31589.f30767);
        } else if (!TextUtils.isEmpty(this.f31589.f30766)) {
            m20963.put(StringFog.decrypt("uMdw\n", "344UaCGDIns=\n"), this.f31589.f30766);
        }
        String str3 = this.f31589.f30763;
        if (!TextUtils.isEmpty(str3)) {
            m20963.put(StringFog.decrypt("oaBi9g==\n", "yNMQlSZuVWE=\n"), str3);
        }
        if (z2) {
            if (this.f31588 > 0) {
                m20963.put(StringFog.decrypt("RG4tgQ==\n", "KA1Z8mPv4bQ=\n"), this.f31588);
            }
            m20963.put(StringFog.decrypt("2MiFmHU=\n", "u6f16BSKZhE=\n"), this.f31589.f30762);
            m20963.put(StringFog.decrypt("RCeM\n", "IE74HAye5nY=\n"), this.f31589.f30761);
            String decrypt = StringFog.decrypt("/BSy\n", "iX3W3+r/MpY=\n");
            C3836d0 c3836d0 = this.f31589;
            synchronized (c3836d0) {
                str = c3836d0.f30765;
            }
            m20963.put(decrypt, str);
            m20963.put(StringFog.decrypt("9so=\n", "g6mxqPsE6S4=\n"), this.f31589.f30764);
            m20963.put(StringFog.decrypt("Mok=\n", "RvPiPd3oul8=\n"), Calendar.getInstance().getTimeZone().getRawOffset() / 3600000.0d);
            m20963.put(StringFog.decrypt("E6/X3Ak=\n", "Z9+BuXuBC4E=\n"), IronSourceAdQuality.getSDKVersion());
            String decrypt2 = StringFog.decrypt("Yg==\n", "Fj69AENXoQs=\n");
            String str4 = AbstractC4260.f32258;
            try {
                try {
                    Class.forName(StringFog.decrypt("we3r5U1zDmDbseLlSHEGbcfwqJ5WdBNt8u7nsl1v\n", "ooKGyzgdZxQ=\n"));
                    str2 = AbstractC4260.f32252;
                } catch (ClassNotFoundException unused) {
                    Class.forName(StringFog.decrypt("sH1uak/rtgugfXY2Rfz3BLdjdiVK8K0coHZoalX9skuye3Fqdfa2CL9zVzZH+rwHsnFoAV7tvAug\ne2wq\n", "0xIDRCaZ2WU=\n"));
                    str2 = AbstractC4260.f32251;
                }
            } catch (ClassNotFoundException unused2) {
                str2 = AbstractC4260.f32250;
            }
            m20963.put(decrypt2, str2);
            m20963.put(StringFog.decrypt("RaRaLKA=\n", "KMs+Scx1VRs=\n"), Build.MODEL);
            m20963.put(StringFog.decrypt("aAzADWpkb1RwH8sK\n", "BW2ueAwFDCA=\n"), Build.MANUFACTURER);
            m20963.put(StringFog.decrypt("NBhgc9Wxzrc=\n", "RHQBB7PevNo=\n"), StringFog.decrypt("3kRZDUln4Q==\n", "vyo9fyYOhZY=\n"));
            String decrypt3 = StringFog.decrypt("KBBo\n", "R2Mej5YpJYQ=\n");
            String str5 = AbstractC4875.f34450;
            m20963.put(decrypt3, Build.VERSION.RELEASE);
            AbstractC4260.m20721(this.f31590, m20963);
            Context context = this.f31590;
            try {
                if (context.checkCallingOrSelfPermission(StringFog.decrypt("eScrb3gsavdoLD1wfjZ9sHcnYVxUBkuKSxYYVFEMUYpMCBtY\n", "GElPHRdFDtk=\n")) == 0) {
                    AbstractC4666.m20965(m20963, AbstractC4875.m21097(context), false);
                }
            } catch (Throwable th) {
                String str6 = AbstractC4875.f34450;
                AbstractC4050.m20627(str6, str6, StringFog.decrypt("omt1J6aLHHiDcGkv9NwUeo45biayxF1oiDliPrHFCQ==\n", "5xkHSNSrfRw=\n"), th, null, false);
            }
            Context context2 = this.f31590;
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService(StringFog.decrypt("9rCm78PkUITjtrz4\n", "ld/IgaaHJO0=\n"));
                TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService(StringFog.decrypt("wyP2n2s=\n", "s0uZ8Q4M3EI=\n"));
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                if (networkInfo != null) {
                    m20963.put(AbstractC4875.f34436, networkInfo.getState());
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        m20963.put(AbstractC4875.f34435, networkInfo.getType());
                        m20963.put(AbstractC4875.f34434, networkInfo.getTypeName());
                        m20963.put(AbstractC4875.f34433, networkInfo.getSubtype());
                        m20963.put(AbstractC4875.f34432, networkInfo.getSubtypeName());
                        m20963.put(AbstractC4875.f34431, telephonyManager.getNetworkOperator());
                        m20963.put(AbstractC4875.f34430, telephonyManager.getNetworkOperatorName());
                        m20963.put(AbstractC4875.f34429, telephonyManager.getNetworkCountryIso());
                        if (z3) {
                            m20963.put(AbstractC4875.f34428, telephonyManager.getSimOperator());
                            m20963.put(AbstractC4875.f34427, telephonyManager.getSimOperatorName());
                        }
                    }
                }
            } catch (Throwable th2) {
                String str7 = AbstractC4875.f34450;
                AbstractC4050.m20627(str7, str7, StringFog.decrypt("R16kGuGb3fhmRbgSs9bT/mtAs1X61drzIli5VfbN2fJ2\n", "AizWdZO7vJw=\n"), th2, null, false);
            }
            AbstractC4875.m21104(m20963);
            AbstractC4875.m21098(m20963);
            m20963.put(StringFog.decrypt("OgDYGw==\n", "VHe5bXJ45vQ=\n"), z);
            AbstractC4875.m21103(this.f31590, m20963);
            try {
                m20963.put(AbstractC4875.f34441, AbstractC4666.m20963(AbstractC4875.m21100(), false));
            } catch (JSONException unused3) {
            }
            try {
                JSONObject jSONObject2 = new JSONObject(this.f31589.f30760);
                jSONObject2.remove(StringFog.decrypt("SNO8JUgQgjl21aEVQw==\n", "KbfNeiF+600=\n"));
                jSONObject2.remove(StringFog.decrypt("9gU0wdxROe/wDT/c3FYz9+YK\n", "g2RQsoMiXJw=\n"));
                if (jSONObject2.length() > 0) {
                    m20963.putOpt(StringFog.decrypt("X+P6Pw==\n", "MpeeS4GwJdA=\n"), jSONObject2);
                }
            } catch (Exception e) {
                String str8 = f31587;
                AbstractC4050.m20627(str8, str8, StringFog.decrypt("vVOEgdrhuHScSJiJiKy8ZJkBko/coPl6i06Yztyu+XWORJia\n", "+CH27qjB2RA=\n"), e, null, false);
            }
        }
        return m20963;
    }
}
