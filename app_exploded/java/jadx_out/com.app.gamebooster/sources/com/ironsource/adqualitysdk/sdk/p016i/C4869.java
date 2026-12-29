package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｲ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4869 extends IronSourceAdQuality {

    /* renamed from: 丫 */
    public static C4869 f34395;

    /* renamed from: ﬤ */
    public C4328 f34398;

    /* renamed from: טּ */
    public C3937 f34399;

    /* renamed from: ףּ */
    public C4446 f34401;

    /* renamed from: ﭖ */
    public C4510 f34402;

    /* renamed from: ﭴ */
    public C4490 f34403;

    /* renamed from: ﭸ */
    public C4592 f34404;

    /* renamed from: ﮉ */
    public ISAdQualityAdListener f34405;

    /* renamed from: ﮌ */
    public C4145 f34406;

    /* renamed from: ﱟ */
    public Context f34408;

    /* renamed from: ﾇ */
    public ISAdQualityConfig f34415;

    /* renamed from: 爫 */
    public static final String f34397 = StringFog.decrypt("GlCNcva/gIoiZ5hM\n", "WzTcB5fT6f4=\n");

    /* renamed from: 乁 */
    public static final String f34396 = StringFog.decrypt("nHrpzAD8\n", "7xWGoWydIlk=\n");

    /* renamed from: ﾒ */
    public final C3836d0 f34416 = new C3836d0();

    /* renamed from: ｋ */
    public boolean f34414 = false;

    /* renamed from: ﻛ */
    public boolean f34413 = false;

    /* renamed from: ﻐ */
    public boolean f34412 = false;

    /* renamed from: ﻏ */
    public boolean f34411 = false;

    /* renamed from: ﺙ */
    public boolean f34410 = false;

    /* renamed from: ﱡ */
    public ISAdQualityLogLevel f34409 = ISAdQualityLogLevel.INFO;

    /* renamed from: סּ */
    public final C4691 f34400 = new C4691(new C4225(this));

    /* renamed from: ﮐ */
    public final C3829b f34407 = new C3829b();

    static {
        StringFog.decrypt("ua1Pez/VMSm4vlg7JMgVN6yeXHAl0m4=\n", "3NsqFUumVEc=\n");
        f34395 = null;
    }

    /* renamed from: ﻛ */
    public static boolean m21076(C4869 c4869) {
        boolean z;
        synchronized (c4869) {
            z = c4869.f34411;
        }
        return z;
    }

    /* renamed from: ｋ */
    public static C3836d0 m21077(C4869 c4869) {
        C3836d0 c3836d0;
        synchronized (c4869) {
            c3836d0 = c4869.f34416;
        }
        return c3836d0;
    }

    /* renamed from: ﾇ */
    public static void m21080(C4869 c4869, Context context) {
        c4869.getClass();
        try {
            context.registerReceiver(new C4889(), new IntentFilter(StringFog.decrypt("PnSbNM1dBbQ2dIsjzEBP+zxulinMGiPbC066FPtrItIeVLgD5g==\n", "Xxr/RqI0YZo=\n")), null, AbstractC3865n.f30857);
        } catch (Throwable th) {
            String str = f34397;
            AbstractC4050.m20627(str, str, StringFog.decrypt("XgfAY6G6rup3Rttqo7f96n0UiW2lqvr7ah+JfaG96/duA9s=\n", "GGapD8Tejp4=\n"), th, null, true);
        }
    }

    /* renamed from: ﾒ */
    public static void m21083(C4869 c4869, boolean z) {
        synchronized (c4869) {
            c4869.f34411 = z;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void changeUserId(String str) {
        C3836d0 c3836d0;
        try {
            if (m21095(str)) {
                synchronized (this) {
                    try {
                        c3836d0 = this.f34416;
                    } catch (Exception e) {
                        e = e;
                        AbstractC4831.m21036(f34397, MA2.m4662k("5J0QCQw1udvVmwsIGTW/zcSdKwJe\n", "oe9iZn4Vyr4=\n", str), e, true, false, true);
                        return;
                    }
                }
                boolean equals = str.equals(c3836d0.m20493());
                boolean z = !equals;
                boolean mo21016 = AbstractC4768.m21015().mo21016();
                if (!equals && mo21016) {
                    C4490 c4490 = this.f34403;
                    c4490.getClass();
                    AbstractC3865n.m20533(new C4607(c4490));
                }
                m21093(this.f34408, str, z, true, mo21016);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initialize(Context context, String str) {
        initialize(context, str, null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initializeWithGameId(Context context, String str) {
        initializeWithGameId(context, str, null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void sendCustomMediationRevenue(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        boolean z;
        synchronized (this) {
            z = this.f34412;
        }
        if (z) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("MKspvPhwkdEdrmf4+SOW2x7qKv7oOYPAGqUpu/41lNEdvyK7oXCr5zKuFu7tPIvACuoU38dwldUA\n6jTz+SSG2wSkaQ==\n", "c8pHm4xQ4rQ=\n"));
            return;
        }
        if (!m21087()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("t6/b9P6jG66aqpWw//AcpJnu2Lbu6gm/naHb8/jmHq6au9Dzp6MhmLWq5Kbr7wG/je7ml8GjAbjU\noNqnquoGooCn1L/j+Q2v2g==\n", "9M6104qDaMs=\n"));
            return;
        }
        this.f34399.getClass();
        if (iSAdQualityCustomMediationRevenue != null && iSAdQualityCustomMediationRevenue.getMediationNetwork() == ISAdQualityMediationNetwork.LEVEL_PLAY && iSAdQualityCustomMediationRevenue.getCustomData() != null && iSAdQualityCustomMediationRevenue.getCustomData().length() > 0) {
            C3937 c3937 = this.f34399;
            c3937.getClass();
            AbstractC3865n.m20536(new C3940(c3937, iSAdQualityCustomMediationRevenue));
            return;
        }
        C3937 c39372 = this.f34399;
        c39372.getClass();
        if (iSAdQualityCustomMediationRevenue != null) {
            if (iSAdQualityCustomMediationRevenue.getRevenue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC4050.m20620(C3937.f31276, StringFog.decrypt("oE/fJsaUt9yNSpFix8ew1o4O3GTW3aXNikHfIcDRstyNW9Q7ksahz4ZAxGSSx6zWlkLVIdDR5NeM\nQJxv19OlzYpY1A==\n", "4y6xAbK0xLk=\n"));
                return;
            }
            ISAdQualityMediationNetwork mediationNetwork = iSAdQualityCustomMediationRevenue.getMediationNetwork();
            if (mediationNetwork == null || TextUtils.isEmpty(C3937.m20590(mediationNetwork))) {
                AbstractC4050.m20620(C3937.f31276, StringFog.decrypt("aHVbFvyylAVFcBVS/eGTD0Y0WFTs+4YUQntbEfr3kQVFYVALqP+OE1h9W1ao/4IEQnVBWOf8xw5O\nYEJe+vk=\n", "KxQ1MYiS52A=\n"));
                return;
            }
            ISAdQualityAdType adType = iSAdQualityCustomMediationRevenue.getAdType();
            if (adType != ISAdQualityAdType.INTERSTITIAL && adType != ISAdQualityAdType.VIDEO && adType != ISAdQualityAdType.REWARDED_VIDEO && adType != ISAdQualityAdType.REWARDED && (iSAdQualityCustomMediationRevenue.getMediationNetwork() != ISAdQualityMediationNetwork.LEVEL_PLAY || iSAdQualityCustomMediationRevenue.getCustomData() == null || iSAdQualityCustomMediationRevenue.getCustomData().length() <= 0)) {
                AbstractC4050.m20620(C3937.f31276, StringFog.decrypt("KjLzWeWQ8RIHN70d5MP2GARz8Bv12eMDADzzXuPV9BIHJvhEscP3Bxk87wr01KIWDXPpB+HV8VcI\nIfhe+N72Ehsg6Rfl2eMbRXPrF/XV7VtJIfgJ8MLmEg1z6xf11e1XCD35XuPV9RYbN/ga\n", "aVOdfpGwgnc=\n"));
                return;
            }
            AbstractC3865n.m20537(new C3945(c39372, iSAdQualityCustomMediationRevenue), ((C4623) AbstractC4622.m20895()).f32992 != null ? r6.f33720.optInt(StringFog.decrypt("wAqs9w==\n", "o2fek9horoo=\n"), 3000) : 3000);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        boolean z;
        synchronized (this) {
            z = this.f34412;
        }
        if (z) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("BfaXZ2Z3PBUyt5gkMjsmAzLylyVgd2JQD8S4JEMiLhwv44BgQRMEUDH2imBhPzoEIviOLjw=\n", "Rpf5QBJXT3A=\n"));
        } else {
            this.f34405 = iSAdQualityAdListener;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setConfig(ISAdQualityConfig iSAdQualityConfig) {
        boolean z;
        synchronized (this) {
            z = this.f34412;
        }
        if (z) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("MrBOGBYR7W0F8UNQDFf3b1H8AHYxcPpZBLBMVhZIvls1mgBIA0K+exmkVFsNRvAm\n", "cdEgP2Ixngg=\n"));
        } else if (m21089()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("3OA7+zM92+XroTazKXvB57+sdZUUXMzR6uA5tTNkiNPbynW1ND3J7O3kNLg+PcHu9vU8vSt00uX7\nrw==\n", "n4FV3EcdqIA=\n"));
        } else {
            this.f34415 = iSAdQualityConfig;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setMetaData(String str, String str2) {
        boolean z;
        try {
            synchronized (this) {
                z = this.f34412;
            }
            if (z) {
                AbstractC4050.m20620(f34397, StringFog.decrypt("OhrvLnmO1y8NW+xsec+ELhgP4Ckgju0ZOB/QfGzCzT4AW9JNRo7TKwpb8mF42sAlDhWv\n", "eXuBCQ2upEo=\n"));
                return;
            }
            if (!m21087()) {
                String str3 = f34397;
                String decrypt = StringFog.decrypt("bFzI+VZ3qo4VWtOwT2u4llxJ2PlyUZieZEbctVJ2oNpmd/b5WWe/lUdWnbpabrWTW1Sd/khnrbdQ\nR9ydWna43Q==\n", "NTO92TsC2fo=\n");
                if (AbstractC4050.m20622()) {
                    Log.w(AbstractC4050.m20624(str3), decrypt);
                    return;
                } else {
                    if (AbstractC4050.m20623().shouldPrintLog(ISAdQualityLogLevel.WARNING)) {
                        Log.w(AbstractC4050.m20624(str3), decrypt);
                        return;
                    }
                    return;
                }
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (!AbstractC4074.f31731.contains(str)) {
                    if (AbstractC4074.m20646(m21090().f30760, str)) {
                        AbstractC4050.m20620(f34397, StringFog.decrypt("kka92NjopeSAV6i9nQ==\n", "4SPJlb2cxKA=\n") + str + StringFog.decrypt("dXbjVjin5ug2LqYOdOKrqTkzrgM+p+apITXj\n", "VVrDakrCgok=\n") + 5 + StringFog.decrypt("oJ9sXubeRUr0kylc5pJUTvPcKWPgkE5Z6ZxuCuqbVUqglmhe5t5XSuyHbAQ=\n", "gPIJKof+ISs=\n"));
                        return;
                    }
                    if (!AbstractC4334.m20742(str, 64) || !AbstractC4334.m20742(str2, 64)) {
                        AbstractC4050.m20620(f34397, StringFog.decrypt("IIopYF9QWZ8ymzwFGg==\n", "U+9dLTokONs=\n") + str + StringFog.decrypt("Ll8pg8lNl4ltB2zbhQjayHobbJ/XTZ2Pehsp0N0IkYd6GynL003Tg2sKKd7VTNOcZhYpydpEho0u\nAGHQzkSXyGwWKd3eXISNax0p\n", "DnMJv7so8+g=\n") + 1 + StringFog.decrypt("qTMLaDY=\n", "iVJlDBZ9r5E=\n") + 64 + StringFog.decrypt("5iyFWAFrOZ2jPZ4X\n", "xk/tOXMKWuk=\n"));
                        return;
                    }
                }
                C3836d0 m21090 = m21090();
                if (str == null) {
                    m21090.getClass();
                } else if (str2 == null) {
                    m21090.f30760.remove(str);
                } else {
                    m21090.f30760.put(str, str2);
                }
                if (StringFog.decrypt("RL4Y/Gcf/f5CthPhZxj35lSx\n", "Md98jzhsmI0=\n").equals(str)) {
                    m21090().f30758 = str2;
                }
            }
        } catch (Exception e) {
            AbstractC4831.m21036(f34397, MA2.m4662k("VbllWWAMRB1kv35YdQxaHWSqN1JzWFZY\n", "EMsXNhIsN3g=\n", str), e, true, false, true);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setSegment(ISAdQualitySegment iSAdQualitySegment) {
        boolean z;
        synchronized (this) {
            z = this.f34412;
        }
        if (z) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("VQafG4cy0N5iR4JZlH/G1WJH3By6QeLfRxKQUJpm2ptFI7ochHPQm2UPhEiXfdTVOA==\n", "FmfxPPMSo7s=\n"));
        } else {
            AbstractC3865n.m20536(new C4888(this, iSAdQualitySegment));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setUserConsent(boolean z) {
        C3836d0 c3836d0;
        synchronized (this) {
            c3836d0 = this.f34416;
        }
        c3836d0.f30764 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final synchronized void shutdown() {
        m21094(false);
    }

    /* renamed from: ﱟ */
    public final synchronized void m21084() {
    }

    /* renamed from: ﱡ */
    public final synchronized void m21085() {
        if (m21086()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("e8D14l3SwkNMgfKrXZfDSFnNu7FMgcUGVc7/oAnfkW9r4P+UXJPdT0zYu5ZtuZFRWdK7tkGHxUJX\n1vXr\n", "OKGbxSnysSY=\n"));
        } else if (m21087()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("4hnHxedFZnyPBdrFokRtacNMwNS0QiNlwAjRkaVTZWfdCZTYqV93Yc4A3cuuWGQp\n", "r2y0scc2Awg=\n"));
        } else {
            this.f34410 = true;
        }
    }

    /* renamed from: ﺙ */
    public final synchronized boolean m21086() {
        return this.f34412;
    }

    /* renamed from: ﻏ */
    public final synchronized boolean m21087() {
        return this.f34414;
    }

    /* renamed from: ﻐ */
    public final synchronized boolean m21088() {
        return this.f34410;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig) {
        if (context instanceof Application) {
            m21092((Application) context, (Activity) null, str, (String) null, iSAdQualityConfig);
            return;
        }
        if (context != null && (context.getApplicationContext() instanceof Application)) {
            m21092((Application) context.getApplicationContext(), (Activity) null, str, (String) null, iSAdQualityConfig);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            m21092(activity.getApplication(), activity, str, (String) null, iSAdQualityConfig);
        } else {
            String decrypt = StringFog.decrypt("urrhjm1PlMaandm5eHHbw52A1INdVpzQlsnDhVJOkNKHycGYWxqY34CdgIhZGprM053ZmlkatMmH\ngNaDSEPa64OZzINfW4HDnIc=\n", "8+mg6jw69ao=\n");
            AbstractC4050.m20620(f34397, decrypt);
            this.f34400.m20975(iSAdQualityConfig != null ? iSAdQualityConfig.getAdQualityInitListeners() : null, ISAdQualityInitError.EXCEPTION_ON_INIT, decrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initializeWithGameId(Context context, String str, ISAdQualityConfig iSAdQualityConfig) {
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (context instanceof Application) {
            m21092((Application) context, (Activity) null, (String) null, str2, iSAdQualityConfig);
            return;
        }
        if (context != null && (context.getApplicationContext() instanceof Application)) {
            m21092((Application) context.getApplicationContext(), (Activity) null, (String) null, str2, iSAdQualityConfig);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            m21092(activity.getApplication(), activity, (String) null, str2, iSAdQualityConfig);
        } else {
            String decrypt = StringFog.decrypt("ifeYNg85raCp0KABGgfipa7NrTs/IKW2pYS6PTA4qbS0hLggOWyhubPQ+TA7bKOq4NCgIjtsja+0\nza87KjXjjbDUtTs9Lbilr8o=\n", "wKTZUl5MzMw=\n");
            AbstractC4050.m20620(f34397, decrypt);
            this.f34400.m20975(iSAdQualityConfig != null ? iSAdQualityConfig.getAdQualityInitListeners() : null, ISAdQualityInitError.EXCEPTION_ON_INIT, decrypt);
        }
    }

    /* renamed from: ﾒ */
    public static void m21081(C4869 c4869) {
        synchronized (c4869) {
            c4869.f34414 = true;
        }
    }

    /* renamed from: ﻛ */
    public final synchronized boolean m21089() {
        return this.f34413;
    }

    /* renamed from: ｋ */
    public final synchronized C3836d0 m21090() {
        return this.f34416;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:93:0x012d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21092(android.app.Application r11, android.app.Activity r12, java.lang.String r13, java.lang.String r14, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4869.m21092(android.app.Application, android.app.Activity, java.lang.String, java.lang.String, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    /* renamed from: ﾇ */
    public static void m21079(C4869 c4869) {
        synchronized (c4869) {
            c4869.f34413 = false;
        }
    }

    /* renamed from: ﾇ */
    public static C4869 m21078() {
        synchronized (C4869.class) {
            try {
                if (f34395 == null) {
                    f34395 = new C4869();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f34395;
    }

    /* renamed from: ﾒ */
    public final synchronized void m21094(boolean z) {
        String str;
        String str2;
        C4380 c4380;
        try {
        } catch (Exception e) {
            AbstractC4831.m21036(f34397, StringFog.decrypt("NVVAfMpj0ToFU0Z61iSCNh9QXA==\n", "cCcyE7hDolI=\n"), e, true, false, true);
        }
        if (m21086()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("ZsKvlHse5qpG5ZejbiCnsU7izpFGGeKnS+jOg0Ie86JA5oDe\n", "L5Hu8Cprh8Y=\n"));
            return;
        }
        if (!m21087()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("Oi+OtcBZLlAaCLaC1WdvSxIP77/0WipOUxWhuOVFLlAaBqq1sQFvUhxcobT0SG9IHFy8ueRYK1ME\nEuE=\n", "c3zP0ZEsTzw=\n"));
            return;
        }
        String decrypt = StringFog.decrypt("SIergtZDNbtooJPG1HIf93a1mcb0XiGjZbudiA==\n", "AdTq5oc2VNc=\n");
        if (z) {
            decrypt = decrypt + StringFog.decrypt("8GCqSmYEMo2Bc7lJYlAKyaBquVFtSwGE\n", "0AbYJQskc+k=\n");
        }
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (z) {
            str = "fnNkBqvB\n";
            str2 = "DRYWcM6z0Gg=\n";
        } else {
            str = "E4Zh\n";
            str2 = "YOIKbsrA5mk=\n";
        }
        try {
            jsonObjectInit.put(StringFog.decrypt("uw==\n", "yJAo17v59O4=\n"), StringFog.decrypt(str, str2));
        } catch (JSONException unused) {
        }
        this.f34403.m20858(StringFog.decrypt("KvowsHY=\n", "XopvxAUXX5o=\n"), jsonObjectInit);
        AbstractC4622 m20895 = AbstractC4622.m20895();
        String str3 = f34396;
        C4623 c4623 = (C4623) m20895;
        if (str3 != null) {
            c4380 = (C4380) c4623.mo20911().get(str3);
        } else {
            c4623.getClass();
            c4380 = null;
        }
        String str4 = c4380 != null ? c4380.f32671 : null;
        if (!TextUtils.isEmpty(str4)) {
            decrypt = decrypt + StringFog.decrypt("xnb2ORzMdrqHcvAjTsw=\n", "5gGfTXTsBN8=\n") + str4;
        }
        AbstractC4050.m20625(f34397, decrypt);
        C4691 c4691 = this.f34400;
        c4691.m20975(c4691.f33788, ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, decrypt);
        this.f34412 = true;
        this.f34400.f33783 = true;
        AbstractC4622.m20895().mo20897();
        C4796.m21023(this.f34408).m21025();
        this.f34406.m20670();
        C4592 c4592 = this.f34404;
        C4535 c4535 = c4592.f33489;
        c4535.f33284.unregisterReceiver(c4535);
        c4592.f33488 = true;
        this.f34403.m20847();
        C4384.f32684.m20758();
        C4432.m20777();
    }

    /* renamed from: ﾒ */
    public final boolean m21095(String str) {
        boolean z;
        synchronized (this) {
            z = this.f34412;
        }
        if (z) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("2my7/WcVAN/4Y7K/M0AQ0ustvL4zGEP+ykyxi2ZUD97tdPWJV35DwPh+9al7QBfT9nq79A==\n", "mQ3V2hM1Y7c=\n"));
            return false;
        }
        if (!m21087()) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("UCk+hUYsVdcpLyXMXzBHz2A8LoViCmfHWDMqyUItX4NaAgCFSTxAzHsja8ZKNUrKZyFrgkgxR81u\nIx7WTitvxy4=\n", "CUZLpStZJqM=\n"));
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        AbstractC4050.m20620(f34397, StringFog.decrypt("mTIdgVn+CuL3Pg6BT+wBt6N3CMQM4xr8u3cF0wzoAuCjLg==\n", "11dqoSyNb5A=\n"));
        return false;
    }

    /* renamed from: ﾒ */
    public final void m21093(Context context, String str, boolean z, boolean z2, boolean z3) {
        C3836d0 c3836d0;
        synchronized (this) {
            c3836d0 = this.f34416;
        }
        String m20493 = c3836d0.m20493();
        m21090().m20494(str);
        if (str == null) {
            AbstractC4050.m20620(f34397, StringFog.decrypt("eFERQMrMHYJOZjEv0akdnk4jLXr0gRPXbW8mbuuIHZpcaCYv65hPkh13LC/ojE6EHWJjefmBVJMd\nbSxhtYNIm1EjNnz9nx2+eSM3YLikbrZZUjZu9IRJjh1QB0S2\n", "PQNDD5jtPfc=\n"));
        } else if (str.equals(StringFog.decrypt("xKHUgYBiQ1SItsKAxXxMXdE=\n", "pc+t9egLLTM=\n"))) {
            String str2 = f34397;
            StringBuilder m20707 = AbstractC4229.m20707("VxvbuqWUcDR9PK6HkpUlHnsn7tWD3TVNdizvlILZJE1nOuyH1/wUTQ==\n", "EkmJ9fe1UG0=\n", new StringBuilder(), str);
            m20707.append(StringFog.decrypt("92HF9vGtEvf5LPTx8ewS56skte777BHzqjK1+7S5D/uoNPC64b8E4PkI0bryoxOyvCD28rS5Ever\nYeH1tIUy070Q4Pv4pRXr+RLR0bo=\n", "2UGVmpTMYZI=\n"));
            AbstractC4050.m20620(str2, m20707.toString());
        } else {
            String str3 = f34397;
            AbstractC4050.m20628(str3, str3, MA2.m4662k("TwOOYeW2IeJyPY5yqZYG2jY/v1jligHGZEyyV+WWAZk2\n", "Fmz7E8X/cqM=\n", str), true);
        }
        AbstractC4622 m20895 = AbstractC4622.m20895();
        C3906 c3906 = new C3906(this, z, context, z2, m20493, z3);
        C4623 c4623 = (C4623) m20895;
        Handler handler = c4623.f33580;
        if (handler != null) {
            handler.post(new C4676(c4623, c3906));
        }
        JSONObject m21091 = m21091();
        if (m21091 != null) {
            AbstractC4622 m208952 = AbstractC4622.m20895();
            C3836d0 m21090 = m21090();
            C4623 c46232 = (C4623) m208952;
            c46232.f33565 = 0L;
            c46232.f33564 = m21090;
            c46232.mo20836(m21091);
            c46232.m20923();
            c46232.m20919();
            return;
        }
        AbstractC4622.m20895().mo20916(context, m21090(), true);
    }

    /* renamed from: ﾒ */
    public final JSONObject m21091() {
        C3836d0 c3836d0;
        synchronized (this) {
            c3836d0 = this.f34416;
        }
        ConcurrentHashMap concurrentHashMap = c3836d0.f30760;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(StringFog.decrypt("oi6qsL0VYo2cKLeAtg==\n", "w0rb79R7C/k=\n"))) {
            return null;
        }
        try {
            return IronSourceNetworkBridge.jsonObjectInit((String) concurrentHashMap.get(StringFog.decrypt("uamOoXDfA4+Hr5ORew==\n", "2M3//hmxavs=\n")));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: ﾒ */
    public static void m21082(C4869 c4869, Context context) {
        String m20871 = c4869.f34402.m20871(StringFog.decrypt("0BOnbeOJ1B3wGQ==\n", "uX3TQ5Dsp24=\n"));
        if (TextUtils.isEmpty(m20871)) {
            return;
        }
        String decrypt = StringFog.decrypt("56nFBO597wz49c8RpXvsQfK1xQvya+cM4A==\n", "k9ukZ4sfjm8=\n");
        String decrypt2 = StringFog.decrypt("L/wIo5otnjU58BWrgmGHJzLyC7eCJdA1\n", "XJNnzvZMs0Y=\n");
        Context applicationContext = context.getApplicationContext();
        C4053 c4053 = new C4053(applicationContext, decrypt);
        C4119 c4119 = new C4119(AbstractC4082.f31752, applicationContext.getPackageName(), AbstractC3994.m20607(applicationContext), decrypt2);
        try {
            c4053.m20638(StringFog.decrypt("KhAJ4Mq3lKwKGg==\n", "Q359zrnS598=\n"), c4119.m20655(m20871));
        } catch (Throwable unused) {
        }
        c4869.f34402.m20870(StringFog.decrypt("qEe01yvO+FWITQ==\n", "wSnA+ViriyY=\n"));
    }
}
