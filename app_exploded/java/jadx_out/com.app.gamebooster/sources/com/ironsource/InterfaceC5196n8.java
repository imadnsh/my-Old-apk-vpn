package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.n8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5196n8<T> {
    /* renamed from: a */
    T mo23118a(String str);

    /* renamed from: a */
    void mo23119a(T t);

    /* renamed from: a */
    void mo23120a(String str, T t);

    /* renamed from: com.ironsource.n8$a */
    public static final class a implements InterfaceC5196n8<ISDemandOnlyInterstitialListener> {

        /* renamed from: a */
        private C5130m8 f36697a = new C5130m8();

        /* renamed from: b */
        private final Map<String, C5130m8> f36698b = new HashMap();

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyInterstitialListener mo23118a(String str) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            C5130m8 c5130m8 = this.f36698b.get(str);
            return c5130m8 != null ? c5130m8 : this.f36697a;
        }

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo23119a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            AbstractC10379bz0.m10865q(iSDemandOnlyInterstitialListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f36697a.mo23223a(iSDemandOnlyInterstitialListener);
            Iterator<String> it = this.f36698b.keySet().iterator();
            while (it.hasNext()) {
                C5130m8 c5130m8 = this.f36698b.get(it.next());
                if (c5130m8 != null) {
                    c5130m8.mo23223a(iSDemandOnlyInterstitialListener);
                }
            }
        }

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo23120a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            AbstractC10379bz0.m10865q(iSDemandOnlyInterstitialListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (this.f36698b.containsKey(str)) {
                C5130m8 c5130m8 = this.f36698b.get(str);
                if (c5130m8 != null) {
                    c5130m8.mo23223a(iSDemandOnlyInterstitialListener);
                    return;
                }
                return;
            }
            this.f36698b.put(str, new C5130m8(iSDemandOnlyInterstitialListener));
        }
    }

    /* renamed from: com.ironsource.n8$b */
    public static final class b implements InterfaceC5196n8<ISDemandOnlyRewardedVideoListener> {

        /* renamed from: a */
        private C5234p8 f36699a = new C5234p8();

        /* renamed from: b */
        private final Map<String, C5234p8> f36700b = new HashMap();

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyRewardedVideoListener mo23118a(String str) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            C5234p8 c5234p8 = this.f36700b.get(str);
            return c5234p8 != null ? c5234p8 : this.f36699a;
        }

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo23119a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            AbstractC10379bz0.m10865q(iSDemandOnlyRewardedVideoListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f36699a.mo23223a(iSDemandOnlyRewardedVideoListener);
            Iterator<String> it = this.f36700b.keySet().iterator();
            while (it.hasNext()) {
                C5234p8 c5234p8 = this.f36700b.get(it.next());
                if (c5234p8 != null) {
                    c5234p8.mo23223a(iSDemandOnlyRewardedVideoListener);
                }
            }
        }

        @Override // com.ironsource.InterfaceC5196n8
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo23120a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            AbstractC10379bz0.m10865q(iSDemandOnlyRewardedVideoListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (this.f36700b.containsKey(str)) {
                C5234p8 c5234p8 = this.f36700b.get(str);
                if (c5234p8 != null) {
                    c5234p8.mo23223a(iSDemandOnlyRewardedVideoListener);
                    return;
                }
                return;
            }
            this.f36700b.put(str, new C5234p8(iSDemandOnlyRewardedVideoListener));
        }
    }
}
