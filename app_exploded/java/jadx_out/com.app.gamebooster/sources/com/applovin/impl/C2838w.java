package com.applovin.impl;

import android.content.Context;
import com.amazon.aps.ads.Aps;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.applovin.impl.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2838w implements DTBAdCallback {

    /* renamed from: a */
    private final MaxAdFormat f26229a;

    /* renamed from: b */
    private final a f26230b;

    /* renamed from: c */
    private DTBAdRequest f26231c;

    /* renamed from: com.applovin.impl.w$a */
    public interface a {
        void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat);

        void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat);
    }

    public C2838w(C2847x c2847x, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this(Arrays.asList(c2847x.m15515a()), maxAdFormat, context, aVar);
    }

    /* renamed from: a */
    public void m15474a() {
        DTBAdRequest dTBAdRequest = this.f26231c;
        if (dTBAdRequest == null) {
            this.f26230b.onAdLoadFailed(null, this.f26229a);
        } else {
            dTBAdRequest.loadAd(this);
        }
    }

    public void onFailure(AdError adError) {
        this.f26230b.onAdLoadFailed(adError, this.f26229a);
    }

    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.f26230b.onAdResponseLoaded(dTBAdResponse, this.f26229a);
    }

    public C2838w(List list, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this.f26229a = maxAdFormat;
        this.f26230b = aVar;
        try {
            DTBAdSize[] dTBAdSizeArr = new DTBAdSize[list.size()];
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                if (obj instanceof DTBAdSize) {
                    dTBAdSizeArr[i] = (DTBAdSize) obj;
                }
            }
            if (AbstractC2817t7.m15139a(Aps.getSdkVersion(), "10.0.0") >= 0) {
                Class<?> cls = Class.forName("com.amazon.aps.ads.model.ApsAdNetwork");
                Class<?> cls2 = Class.forName("com.amazon.device.ads.DTBAdNetworkInfo");
                this.f26231c = (DTBAdRequest) DTBAdRequest.class.getConstructor(Context.class, cls2).newInstance(context.getApplicationContext(), cls2.getConstructor(cls).newInstance(cls.getField("MAX").get(null)));
            } else {
                this.f26231c = (DTBAdRequest) DTBAdRequest.class.getConstructor(null).newInstance(null);
            }
            this.f26231c.setSizes(dTBAdSizeArr);
        } catch (Throwable unused) {
        }
    }
}
