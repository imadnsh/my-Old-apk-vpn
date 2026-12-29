package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ξ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4051 extends AbstractRunnableC4637 {

    /* renamed from: ﺙ */
    public final /* synthetic */ C4869 f31591;

    /* renamed from: ﻏ */
    public final /* synthetic */ Activity f31592;

    /* renamed from: ﻐ */
    public final /* synthetic */ Application f31593;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f31594;

    /* renamed from: ｋ */
    public final /* synthetic */ String f31595;

    /* renamed from: ﾇ */
    public final /* synthetic */ ISAdQualityConfig f31596;

    public C4051(C4869 c4869, ISAdQualityConfig iSAdQualityConfig, String str, String str2, Application application, Activity activity) {
        this.f31591 = c4869;
        this.f31596 = iSAdQualityConfig;
        this.f31595 = str;
        this.f31594 = str2;
        this.f31593 = application;
        this.f31592 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        try {
            String userId = this.f31596.getUserId();
            C4869 c4869 = this.f31591;
            ISAdQualityLogLevel logLevel = this.f31596.getLogLevel();
            synchronized (c4869) {
                c4869.f34409 = logLevel;
            }
            this.f31591.m21084();
            boolean isEmpty = TextUtils.isEmpty(this.f31595);
            if (isEmpty) {
                String decrypt = StringFog.decrypt("JhDACo1BkDIeJ9U0\n", "Z3SRf+wt+UY=\n");
                AbstractC4050.m20628(decrypt, decrypt, StringFog.decrypt("rZln3OYE6oeenmDPrxLvmozXacniAKaHgNc=\n", "5PcOqI9lhu4=\n") + this.f31594, true);
            } else {
                String decrypt2 = StringFog.decrypt("pA0zvVlbAzOcOiaD\n", "5WliyDg3akc=\n");
                AbstractC4050.m20628(decrypt2, decrypt2, StringFog.decrypt("v7Z4An/RXgiMsX8RNsdbFZ74cAZmkFkEj/g=\n", "9tgRdhawMmE=\n") + this.f31595, true);
            }
            C4796.m21023(this.f31593.getApplicationContext()).m21026();
            C4869.m21083(this.f31591, this.f31596.isTestMode());
            if (this.f31596.isTestMode()) {
                AbstractC4050.m20620(StringFog.decrypt("y+loel3jzejz3n1E\n", "io05DzyPpJw=\n"), StringFog.decrypt("acD0816qYmIfoIb5eMRLLEqhwdI3iEw1W6HR1GOMBTdb8tLweIBAfkrz09g2xQRje/fD02OXBTRX\n9c6dY4FWN3PuwtgqkFc2W6HR1HuIBSFbocLUZIdEMVrkwpw2xQ==\n", "PoGmvRfkJUM=\n"));
            }
            try {
                Class.forName(StringFog.decrypt("pMECwGj6E02q3EjzdOoZAJHOFdk=\n", "xa9msgeTd2M=\n"));
            } catch (Throwable unused) {
            }
            Activity activity = this.f31592;
            if (activity != null) {
                AbstractC4875.m21102(activity);
            } else {
                Application application = this.f31593;
                String str = AbstractC4875.f34450;
                if (application != null) {
                    AbstractC4875.m21096(application.getApplicationContext());
                }
            }
            if (isEmpty) {
                C4869.m21077(this.f31591).f30766 = this.f31594;
            } else {
                C4869.m21077(this.f31591).f30767 = this.f31595;
            }
            C4869.m21077(this.f31591).f30763 = this.f31596.getInitializationSource();
            C4869.m21077(this.f31591).f30762 = this.f31596.getCoppa();
            C4869.m21077(this.f31591).f30761 = this.f31596.getDeviceIdType();
            if (this.f31596.getMetaData() != null) {
                C3836d0 m21077 = C4869.m21077(this.f31591);
                Map<String, String> metaData = this.f31596.getMetaData();
                m21077.f30760.clear();
                if (metaData != null) {
                    m21077.f30760.putAll(metaData);
                }
                if (this.f31596.getMetaData().containsKey(StringFog.decrypt("qyONiWJwNCKtK4aUYnc+Orss\n", "3kLp+j0DUVE=\n"))) {
                    C4869.m21077(this.f31591).f30758 = this.f31596.getMetaData().get(StringFog.decrypt("QDkGkdMEO39GMQ2M0wMxZ1A2\n", "NVhi4ox3Xgw=\n"));
                }
            }
            Context applicationContext = this.f31593.getApplicationContext();
            this.f31591.f34408 = applicationContext;
            C4384.f32684.m20759(applicationContext, !isEmpty ? this.f31595 : this.f31594);
            this.f31591.f34404 = new C4592(applicationContext);
            C4869 c48692 = this.f31591;
            c48692.f34402 = new C4510(applicationContext, c48692.f34407.f30749, "B0r1sW@sH3re");
            AbstractC4622 m20895 = AbstractC4622.m20895();
            C4869 c48693 = this.f31591;
            m20895.mo20917(applicationContext, c48693.f34404, c48693.f34407, new C4212(this), C4869.m21076(c48693));
            C4869 c48694 = this.f31591;
            C4869 c48695 = this.f31591;
            c48694.f34401 = new C4446(applicationContext, c48695.f34404, c48695.f34407.f30750);
            String m20720 = AbstractC4260.m20720(applicationContext);
            AbstractC4622 m208952 = AbstractC4622.m20895();
            C4211 c4211 = new C4211(this, m20720);
            C4623 c4623 = (C4623) m208952;
            Handler handler = c4623.f33580;
            if (handler != null) {
                handler.post(new C4642(c4623, c4211));
            }
            AbstractC4622 m208953 = AbstractC4622.m20895();
            C4198 c4198 = new C4198(this);
            C4623 c46232 = (C4623) m208953;
            Handler handler2 = c46232.f33580;
            if (handler2 != null) {
                handler2.post(new C4657(c46232, c4198));
            }
            C4869.m21082(this.f31591, applicationContext);
            this.f31591.f34403 = new C4490(applicationContext, C4869.m21077(this.f31591), this.f31591.f34407, this.f31592 != null, m20720, new C4171(this));
            if (!this.f31596.isUserIdSet()) {
                C4869.m21077(this.f31591).f30759 = true;
                C4510 c4510 = new C4510(this.f31591.f34403.f33008, C4490.f33000, C4490.f32999);
                String str2 = C4490.f32997;
                String m20871 = c4510.m20871(str2);
                if (TextUtils.isEmpty(m20871)) {
                    m20871 = UUID.randomUUID().toString();
                    c4510.m20872(str2, m20871);
                }
                userId = m20871;
            }
            if (this.f31591.m21088()) {
                this.f31591.f34403.m20857(new C4148(this));
            }
            this.f31591.f34403.m20856(new C4105(this));
            C4058 c4058 = new C4058(new C4102(this));
            C4869 c48696 = this.f31591;
            C4869 c48697 = this.f31591;
            c48696.f34406 = new C4145(c48697.f34401, c48697.f34403, m20720, c4058, new C4072(this));
            C4869 c48698 = this.f31591;
            c48698.f34406.f31923.f33710 = new C4064(this);
            c48698.f34399 = new C3937(this.f31591.f34406);
            C4869 c48699 = this.f31591;
            c48699.f34398 = new C4328(c48699.f34403);
            AbstractC4050.m20625(StringFog.decrypt("9pXP+UJXfFjOotrH\n", "t/GejCM7FSw=\n"), StringFog.decrypt("Ij/dn6sP/jMCGOWovjG/LB8N7o+TFPh/DQPu248I82VL\n", "a2yc+/p6n18=\n") + this.f31591.f34407.f30752);
            C4869 c486910 = this.f31591;
            Activity activity2 = this.f31592;
            c486910.m21093(activity2 != null ? activity2 : applicationContext, userId, true, false, true);
            C4869.m21080(this.f31591, applicationContext);
            C4869.m21081(this.f31591);
            C4869.m21079(this.f31591);
        } catch (Throwable th) {
            String decrypt3 = StringFog.decrypt("h+eO5UTKStqr4ZXrWoNZ3azy3MNlq0flt/SQ40KTA+eG3g==\n", "wpX8ijbqI7Q=\n");
            AbstractC4831.m21036(StringFog.decrypt("5gHPeYGb0RjeNtpH\n", "p2WeDOD3uGw=\n"), decrypt3, th, true, false, true);
            C4691 c4691 = this.f31591.f34400;
            c4691.m20975(c4691.f33788, ISAdQualityInitError.EXCEPTION_ON_INIT, decrypt3);
        }
    }
}
