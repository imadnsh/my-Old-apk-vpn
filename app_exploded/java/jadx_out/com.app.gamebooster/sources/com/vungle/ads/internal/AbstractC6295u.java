package com.vungle.ads.internal;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AdMarkupJsonError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.EmptyBidPayloadError;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.InvalidBannerSizeError;
import com.vungle.ads.InvalidCSBDataError;
import com.vungle.ads.PlacementAdTypeMismatchError;
import com.vungle.ads.PlacementNotFoundError;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.TpatError;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.InterfaceC5883n;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.load.AbstractC5991i;
import com.vungle.ads.internal.load.C5984b;
import com.vungle.ads.internal.load.C5992j;
import com.vungle.ads.internal.load.C5994l;
import com.vungle.ads.internal.load.C5998p;
import com.vungle.ads.internal.load.InterfaceC5983a;
import com.vungle.ads.internal.model.C6050i;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6111u0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6277a;
import com.vungle.ads.internal.task.C6294r;
import com.vungle.ads.internal.task.InterfaceC6283g;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.PathProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import p000.A91;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.AbstractC13814x12;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C10428cG1;
import p000.E12;
import p000.IF1;
import p000.OM0;
import p000.RunnableC8319vg;

/* renamed from: com.vungle.ads.internal.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC6295u implements InterfaceC5983a {

    /* renamed from: o */
    public static final AbstractC13190tB0 f42610o = AbstractC12586pY0.m33275c(C5953i.f41828a);

    /* renamed from: p */
    public static final C10428cG1 f42611p = new C10428cG1("\\$\\{[A-Za-z0-9_:.-]+\\}");

    /* renamed from: a */
    public final Context f42612a;

    /* renamed from: b */
    public volatile EnumC5949h f42613b;

    /* renamed from: c */
    public C6071m0 f42614c;

    /* renamed from: d */
    public C6124w3 f42615d;

    /* renamed from: e */
    public C6111u0 f42616e;

    /* renamed from: f */
    public InterfaceC5983a f42617f;

    /* renamed from: g */
    public final Lazy f42618g;

    /* renamed from: h */
    public AbstractC5991i f42619h;

    /* renamed from: i */
    public C6143n2 f42620i;

    /* renamed from: j */
    public C6143n2 f42621j;

    /* renamed from: k */
    public final C6256s1 f42622k;

    /* renamed from: l */
    public final C6256s1 f42623l;

    /* renamed from: m */
    public C6362u f42624m;

    /* renamed from: n */
    public final AtomicBoolean f42625n;

    public AbstractC6295u(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f42612a = context;
        this.f42613b = EnumC5949h.f41817a;
        this.f42618g = AbstractC13019s81.m34079V(OM0.f10861a, new C6273t(context));
        this.f42622k = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS);
        this.f42623l = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS);
        this.f42625n = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public void mo27869a(C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
    }

    /* renamed from: a */
    public abstract boolean mo27623a(VungleAdSize vungleAdSize);

    /* renamed from: a */
    public abstract boolean mo27796a(C6124w3 c6124w3);

    /* renamed from: b */
    public abstract VungleAdSize mo27624b();

    /* renamed from: b */
    public void mo28304b(C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
    }

    /* renamed from: c */
    public final C6071m0 m28397c() {
        return this.f42614c;
    }

    /* renamed from: d */
    public final Context m28399d() {
        return this.f42612a;
    }

    /* renamed from: e */
    public final C6362u m28400e() {
        return this.f42624m;
    }

    /* renamed from: f */
    public final C6124w3 m28401f() {
        return this.f42615d;
    }

    /* renamed from: g */
    public final C6256s1 m28402g() {
        return this.f42622k;
    }

    /* renamed from: h */
    public final C6256s1 m28403h() {
        return this.f42623l;
    }

    /* renamed from: i */
    public final boolean m28404i() {
        return this.f42613b == EnumC5949h.f41820d || this.f42613b == EnumC5949h.f41821e;
    }

    /* renamed from: j */
    public InvalidAdStateError mo28307j() {
        if (this.f42613b == EnumC5949h.f41820d) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing");
        }
        if (this.f42613b == EnumC5949h.f41821e) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing, impression logged");
        }
        if (this.f42613b == EnumC5949h.f41819c) {
            return null;
        }
        return new InvalidAdStateError(Sdk.SDKError.Reason.AD_NOT_LOADED, this.f42613b + " is not READY");
    }

    @Override // com.vungle.ads.internal.load.InterfaceC5983a
    public final void onFailure(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        m28392a(EnumC5949h.f41823g);
        C6143n2 c6143n2 = this.f42621j;
        if (c6143n2 != null) {
            c6143n2.m27800a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS);
            c6143n2.mo28076d();
            AnalyticsClient.INSTANCE.m27571a(c6143n2, this.f42624m, vungleError.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String() + '-' + vungleError.getErrorMessage());
        }
        InterfaceC5983a interfaceC5983a = this.f42617f;
        if (interfaceC5983a != null) {
            interfaceC5983a.onFailure(vungleError);
        }
    }

    @Override // com.vungle.ads.internal.load.InterfaceC5983a
    public final void onSuccess(C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        this.f42614c = c6071m0;
        ConfigManager configManager = ConfigManager.INSTANCE;
        C6124w3 c6124w3 = this.f42615d;
        String m28047b = c6124w3 != null ? c6124w3.m28047b() : null;
        configManager.getClass();
        C6124w3 m27587b = ConfigManager.m27587b(m28047b);
        if (m27587b != null) {
            this.f42615d = m27587b;
        }
        mo28304b(c6071m0);
        m28392a(EnumC5949h.f41819c);
        mo27869a(c6071m0);
        InterfaceC5983a interfaceC5983a = this.f42617f;
        if (interfaceC5983a != null) {
            interfaceC5983a.onSuccess(c6071m0);
        }
        C6143n2 c6143n2 = this.f42621j;
        if (c6143n2 != null) {
            if (!c6071m0.m27949b()) {
                c6143n2.m27800a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_DURATION_MS);
            }
            c6143n2.mo28076d();
            AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, c6143n2, this.f42624m, 4);
        }
        C6143n2 c6143n22 = this.f42620i;
        if (c6143n22 != null) {
            if (!c6071m0.m27949b()) {
                c6143n22.m27800a(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
            }
            c6143n22.mo28076d();
            AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, c6143n22, this.f42624m, 4);
            Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6250r(this.f42612a));
            List m27933a = C6071m0.m27933a(c6071m0, "ad.loadDuration", String.valueOf(c6143n22.m28075c()), 4);
            if (m27933a != null) {
                Iterator it = m27933a.iterator();
                while (it.hasNext()) {
                    ((C6173r) m34079V.getValue()).m28159a(new C6171p((String) it.next()).m28143b("ad.loadDuration").m28138a(this.f42624m).m28142a(), false);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28392a(EnumC5949h enumC5949h) {
        String m27955h;
        AbstractC10379bz0.m10865q(enumC5949h, "value");
        if (enumC5949h.m27797a()) {
            AbstractC5991i abstractC5991i = this.f42619h;
            if (abstractC5991i != null) {
                abstractC5991i.m27845a();
            }
            C6071m0 c6071m0 = this.f42614c;
            if (c6071m0 != null && (m27955h = c6071m0.m27955h()) != null) {
                ((C6294r) ((InterfaceC6283g) AbstractC13019s81.m34079V(OM0.f10861a, new C5971j(this.f42612a)).getValue())).m28388a(C6277a.m28370a(m27955h, null, 2));
            }
        }
        this.f42613b = this.f42613b.m27798b(enumC5949h);
        C6362u c6362u = this.f42624m;
        if (c6362u == null) {
            return;
        }
        c6362u.m28560a(this.f42613b);
    }

    /* renamed from: b */
    public final void m28396b(String str, String str2, VungleCSBData vungleCSBData, InterfaceC5983a interfaceC5983a) {
        String m28580k;
        String m28580k2;
        Sdk.SDKError.Reason reason;
        ConfigManager.INSTANCE.getClass();
        C6124w3 m27587b = ConfigManager.m27587b(str);
        if (m27587b != null) {
            this.f42615d = m27587b;
            if (!mo27796a(m27587b)) {
                interfaceC5983a.onFailure(new PlacementAdTypeMismatchError(m27587b.m28047b()).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            } else if (vungleCSBData == null && m27587b.m28046a() && (str2 == null || str2.length() == 0)) {
                interfaceC5983a.onFailure(new EmptyBidPayloadError(str).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            }
        } else {
            if (ConfigManager.m27576a() != -1 && ((str2 == null || str2.length() == 0) && vungleCSBData == null)) {
                interfaceC5983a.onFailure(new PlacementNotFoundError(str).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            }
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("AdInternal", "Create temp placement for " + str);
            if ((str2 != null && str2.length() != 0) || vungleCSBData != null) {
                AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.TEMP_PLACEMENT_BID_LOAD, 0L, this.f42624m, null, 10);
            }
            m27587b = new C6124w3(str);
            this.f42615d = m27587b;
        }
        C6124w3 c6124w3 = m27587b;
        VungleAdSize mo27624b = mo27624b();
        if (!mo27623a(mo27624b)) {
            interfaceC5983a.onFailure(new InvalidBannerSizeError(mo27624b != null ? mo27624b.toString() : null).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
            return;
        }
        if (this.f42613b != EnumC5949h.f41817a) {
            switch (this.f42613b.ordinal()) {
                case 0:
                    throw new A91();
                case 1:
                    reason = Sdk.SDKError.Reason.AD_IS_LOADING;
                    break;
                case 2:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_LOADED;
                    break;
                case 3:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 4:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 5:
                    reason = Sdk.SDKError.Reason.AD_CONSUMED;
                    break;
                case 6:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_FAILED;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            interfaceC5983a.onFailure(new InvalidAdStateError(reason, this.f42613b + " state is incorrect for load").setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
            return;
        }
        C6143n2 c6143n2 = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS);
        this.f42620i = c6143n2;
        c6143n2.mo28077e();
        if (str2 != null && str2.length() != 0) {
            try {
                AbstractC13190tB0 abstractC13190tB0 = f42610o;
                this.f42616e = (C6111u0) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6111u0.class)), str2);
            } catch (IllegalArgumentException e) {
                StringBuilder m17298a = AbstractC3251l.m17298a("Unable to decode payload into BidPayload object. Error: ");
                m17298a.append(e.getLocalizedMessage());
                interfaceC5983a.onFailure(new AdMarkupInvalidError(m17298a.toString()).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            } catch (Throwable th) {
                interfaceC5983a.onFailure(new AdMarkupJsonError(th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            }
        }
        if (vungleCSBData != null) {
            double bidFloor = vungleCSBData.getBidFloor();
            InvalidCSBDataError invalidCSBDataError = bidFloor < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? new InvalidCSBDataError("bidFloor must be >= 0, got: " + bidFloor) : null;
            if (invalidCSBDataError == null) {
                int phase = vungleCSBData.getPhase();
                invalidCSBDataError = (1 > phase || phase >= 3) ? new InvalidCSBDataError(AbstractC9327Mm1.m4805l(phase, "phase must be 1 or 2, got: ")) : null;
                if (invalidCSBDataError == null) {
                    invalidCSBDataError = vungleCSBData.getAuctionId().length() > 500 ? new InvalidCSBDataError("auctionId exceeds maximum length of 500") : null;
                    if (invalidCSBDataError == null) {
                        invalidCSBDataError = vungleCSBData.getCreativeId().length() > 500 ? new InvalidCSBDataError("creativeId exceeds maximum length of 500") : null;
                        if (invalidCSBDataError == null) {
                            invalidCSBDataError = vungleCSBData.getAdUnitId().length() > 500 ? new InvalidCSBDataError("adUnitId exceeds maximum length of 500") : null;
                        }
                    }
                    if (invalidCSBDataError == null) {
                        Map<String, String> extras = vungleCSBData.getExtras();
                        if (extras != null) {
                            if (extras.size() <= 50) {
                                for (Map.Entry<String, String> entry : extras.entrySet()) {
                                    String key = entry.getKey();
                                    String value = entry.getValue();
                                    if (key.length() != 0) {
                                        if (key.length() <= 100) {
                                            if (value.length() > 500) {
                                                invalidCSBDataError = new InvalidCSBDataError(AbstractC8323vk.m35203n("extras value for key '", key, "' exceeds maximum length of 500"));
                                                break;
                                            }
                                        } else {
                                            invalidCSBDataError = new InvalidCSBDataError(AbstractC3234d.m17210a("extras key exceeds maximum length of 100: ", key));
                                            break;
                                        }
                                    } else {
                                        invalidCSBDataError = new InvalidCSBDataError("extras contains empty key");
                                        break;
                                    }
                                }
                            } else {
                                StringBuilder m17298a2 = AbstractC3251l.m17298a("extras map exceeds maximum of 50 entries, got: ");
                                m17298a2.append(extras.size());
                                invalidCSBDataError = new InvalidCSBDataError(m17298a2.toString());
                            }
                        }
                        invalidCSBDataError = null;
                    }
                }
            }
            if (invalidCSBDataError != null) {
                interfaceC5983a.onFailure(invalidCSBDataError.setLogEntry$vungle_ads_release(this.f42624m).logError$vungle_ads_release());
                return;
            }
        }
        m28392a(EnumC5949h.f41818b);
        Context context = this.f42612a;
        OM0 om0 = OM0.f10861a;
        Lazy m34079V = AbstractC13019s81.m34079V(om0, new C6140n(context));
        Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new C6182o(this.f42612a));
        Lazy m34079V3 = AbstractC13019s81.m34079V(om0, new C6192p(this.f42612a));
        Lazy m34079V4 = AbstractC13019s81.m34079V(om0, new C6246q(this.f42612a));
        if (vungleCSBData != null) {
            C6362u c6362u = this.f42624m;
            this.f42619h = new C5992j(this.f42612a, (VungleApiClient) this.f42618g.getValue(), (C5934d) m34079V2.getValue(), (C6188c) m34079V.getValue(), (InterfaceC5883n) m34079V4.getValue(), (PathProvider) m34079V3.getValue(), new C5984b(c6124w3, null, mo27624b, vungleCSBData, (c6362u == null || (m28580k2 = c6362u.m28580k()) == null || AbstractC13814x12.m35599K0(m28580k2)) ? null : m28580k2));
        } else if (str2 == null || str2.length() == 0) {
            C6362u c6362u2 = this.f42624m;
            this.f42619h = new C5994l(this.f42612a, (VungleApiClient) this.f42618g.getValue(), (C5934d) m34079V2.getValue(), (C6188c) m34079V.getValue(), (InterfaceC5883n) m34079V4.getValue(), (PathProvider) m34079V3.getValue(), new C5984b(c6124w3, null, mo27624b, null, (c6362u2 == null || (m28580k = c6362u2.m28580k()) == null || AbstractC13814x12.m35599K0(m28580k)) ? null : m28580k));
        } else {
            this.f42619h = new C5998p(this.f42612a, (VungleApiClient) this.f42618g.getValue(), (C5934d) m34079V2.getValue(), (C6188c) m34079V.getValue(), (InterfaceC5883n) m34079V4.getValue(), (PathProvider) m34079V3.getValue(), new C5984b(c6124w3, this.f42616e, mo27624b));
        }
        AbstractC5991i abstractC5991i = this.f42619h;
        if (abstractC5991i != null) {
            abstractC5991i.m27849a(this.f42624m);
        }
        AbstractC5991i abstractC5991i2 = this.f42619h;
        if (abstractC5991i2 != null) {
            abstractC5991i2.m27847a(this);
        }
    }

    /* renamed from: c */
    public final void m28398c(String str, String str2, VungleCSBData vungleCSBData, InterfaceC5983a interfaceC5983a) {
        C6362u c6362u;
        long j;
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(interfaceC5983a, "adLoaderCallback");
        C6362u c6362u2 = this.f42624m;
        if (c6362u2 != null) {
            c6362u2.m28560a(this.f42613b);
        }
        if (this.f42613b == EnumC5949h.f41817a && (c6362u = this.f42624m) != null) {
            if (vungleCSBData != null) {
                j = Long.valueOf(vungleCSBData.getPhase() == 2 ? 4L : 3L);
            } else {
                j = (str2 == null || str2.length() == 0) ? 1L : 2L;
            }
            c6362u.m28562a(j);
        }
        AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.LOAD_AD_API, 0L, this.f42624m, null, 10);
        C6143n2 c6143n2 = new C6143n2(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS);
        this.f42621j = c6143n2;
        c6143n2.mo28077e();
        this.f42617f = interfaceC5983a;
        if (VungleAds.INSTANCE.isInitialized()) {
            m28396b(str, str2, vungleCSBData, interfaceC5983a);
        } else {
            m28393a(str, str2, vungleCSBData, interfaceC5983a);
        }
    }

    /* renamed from: a */
    public final VungleError m28390a(boolean z) {
        VungleError adExpiredError;
        C6050i m27958k;
        VungleError mo28307j = mo28307j();
        C6071m0 c6071m0 = this.f42614c;
        if (c6071m0 == null) {
            mo28307j = new AdNotLoadedCantPlay("adv is null on onPlay=" + z);
        } else if (mo28307j == null) {
            Integer num = null;
            if (!c6071m0.m27969v()) {
                return null;
            }
            StringBuilder m17298a = AbstractC3251l.m17298a("Ad expiry: ");
            C6071m0 c6071m02 = this.f42614c;
            if (c6071m02 != null && (m27958k = c6071m02.m27958k()) != null) {
                num = m27958k.f42015d;
            }
            m17298a.append(num);
            m17298a.append(", device: ");
            m17298a.append(System.currentTimeMillis());
            String sb = m17298a.toString();
            if (z) {
                adExpiredError = new AdExpiredOnPlayError(sb);
            } else {
                adExpiredError = new AdExpiredError(sb);
            }
            mo28307j = adExpiredError;
        }
        if (z) {
            mo28307j.setLogEntry$vungle_ads_release(this.f42624m).logErrorNoReturnValue$vungle_ads_release();
        }
        return mo28307j;
    }

    /* renamed from: a */
    public final void m28393a(String str, String str2, VungleCSBData vungleCSBData, InterfaceC5983a interfaceC5983a) {
        ((C5934d) ((InterfaceC5931a) AbstractC13019s81.m34079V(OM0.f10861a, new C5975k(this.f42612a)).getValue())).m27772b().execute(new RunnableC8319vg(this, interfaceC5983a, str, str2, vungleCSBData, 11));
    }

    /* renamed from: a */
    public static final void m28389a(AbstractC6295u abstractC6295u, InterfaceC5983a interfaceC5983a, String str, String str2, VungleCSBData vungleCSBData) {
        AbstractC10379bz0.m10865q(abstractC6295u, "this$0");
        AbstractC10379bz0.m10865q(interfaceC5983a, "$adLoaderCallback");
        AbstractC10379bz0.m10865q(str, "$placementId");
        Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6000m(abstractC6295u.f42612a));
        ConfigManager.INSTANCE.getClass();
        String m27588b = ConfigManager.m27588b();
        if (m27588b == null) {
            m27588b = ConfigManager.m27578a((FilePreferences) m34079V.getValue());
        }
        if (m27588b != null && m27588b.length() != 0) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("AdInternal", "SDK not initialized. Auto-initializing with known app ID.");
            VungleAds.INSTANCE.init(abstractC6295u.f42612a, m27588b, new C5979l(abstractC6295u, interfaceC5983a, str, str2, vungleCSBData));
            return;
        }
        interfaceC5983a.onFailure(new SdkNotInitialized("SDK not initialized").setLogEntry$vungle_ads_release(abstractC6295u.f42624m).logError$vungle_ads_release());
    }

    /* renamed from: a */
    public final void m28391a() {
        AbstractC5991i abstractC5991i = this.f42619h;
        if (abstractC5991i != null) {
            abstractC5991i.m27845a();
        }
    }

    /* renamed from: a */
    public final boolean m28395a(int i) {
        return this.f42613b == EnumC5949h.f41819c && i == 304;
    }

    /* renamed from: a */
    public final void m28394a(List list, String str, double d, String str2) {
        if (!this.f42625n.compareAndSet(false, true)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("AdInternal", "CSB notification (" + str2 + ") skipped: an outcome was already sent for this ad");
            return;
        }
        Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6254s(this.f42612a));
        String valueOf = (Double.isInfinite(d) || Double.isNaN(d) || d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? "" : String.valueOf(d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            String m11018d = f42611p.m11018d(E12.m1732s0(str3, str, valueOf), "");
            if (!AbstractC13814x12.m35632z0(m11018d, '{') && !AbstractC13814x12.m35632z0(m11018d, '}')) {
                if (AbstractC6357p.m28547a(m11018d)) {
                    ((C6173r) m34079V.getValue()).m28159a(new C6171p(m11018d).m28143b(str2).m28138a(this.f42624m).m28146d().m28142a(), false);
                } else {
                    String m4812s = AbstractC9327Mm1.m4812s("tpat key: ", str2, ", ", AbstractC3234d.m17210a("Invalid URL skipped: ", m11018d));
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28589c("AdInternal", m4812s);
                    new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, m4812s).setLogEntry$vungle_ads_release(this.f42624m).logErrorNoReturnValue$vungle_ads_release();
                }
            } else {
                String m4812s2 = AbstractC9327Mm1.m4812s("tpat key: ", str2, ", ", AbstractC3234d.m17210a("Malformed macro in URL: ", str3));
                boolean z3 = AbstractC6364w.f42790a;
                AbstractC6363v.m28589c("AdInternal", m4812s2);
                new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, m4812s2).setLogEntry$vungle_ads_release(this.f42624m).logErrorNoReturnValue$vungle_ads_release();
            }
        }
    }
}
