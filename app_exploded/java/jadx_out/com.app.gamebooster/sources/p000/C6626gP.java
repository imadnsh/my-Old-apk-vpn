package p000;

import android.content.Context;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: gP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6626gP implements InterfaceC12749qY0 {

    /* renamed from: a */
    public final C6493eP f45574a;

    /* renamed from: b */
    public final InterfaceC0826MJ f45575b;

    /* renamed from: c */
    public C1162RP f45576c;

    /* renamed from: d */
    public final long f45577d;

    /* renamed from: e */
    public final long f45578e;

    /* renamed from: f */
    public final long f45579f;

    /* renamed from: g */
    public final float f45580g;

    /* renamed from: h */
    public final float f45581h;

    /* renamed from: i */
    public boolean f45582i;

    public C6626gP(Context context, C7467jO c7467jO) {
        this(new C0352FN(context), c7467jO);
    }

    /* renamed from: e */
    public static InterfaceC12749qY0 m29767e(Class cls, InterfaceC0826MJ interfaceC0826MJ) {
        try {
            return (InterfaceC12749qY0) cls.getConstructor(InterfaceC0826MJ.class).newInstance(interfaceC0826MJ);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: a */
    public final InterfaceC13238tY0 mo10207a(MediaItem mediaItem) {
        InterfaceC8308vX interfaceC8308vX;
        InterfaceC8308vX interfaceC8308vX2;
        MediaItem mediaItem2 = mediaItem;
        Assertions.checkNotNull(mediaItem2.localConfiguration);
        String scheme = mediaItem2.localConfiguration.uri.getScheme();
        if (scheme != null && scheme.equals(C1848C.SSAI_SCHEME)) {
            return ((InterfaceC12749qY0) Assertions.checkNotNull(null)).mo10207a(mediaItem2);
        }
        if (Objects.equals(mediaItem2.localConfiguration.mimeType, MimeTypes.APPLICATION_EXTERNALLY_LOADED_IMAGE)) {
            long msToUs = Util.msToUs(mediaItem2.localConfiguration.imageDurationMs);
            if (Assertions.checkNotNull(null) == null) {
                return new C11702k50(mediaItem2, msToUs);
            }
            throw new ClassCastException();
        }
        MediaItem.LocalConfiguration localConfiguration = mediaItem2.localConfiguration;
        int inferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(localConfiguration.uri, localConfiguration.mimeType);
        if (mediaItem2.localConfiguration.imageDurationMs != C1848C.TIME_UNSET) {
            C7467jO c7467jO = this.f45574a.f44076a;
            synchronized (c7467jO) {
                c7467jO.f49974d = 1;
            }
        }
        try {
            InterfaceC12749qY0 m29109a = this.f45574a.m29109a(inferContentTypeForUriAndMimeType);
            MediaItem.LiveConfiguration.Builder buildUpon = mediaItem2.liveConfiguration.buildUpon();
            if (mediaItem2.liveConfiguration.targetOffsetMs == C1848C.TIME_UNSET) {
                buildUpon.setTargetOffsetMs(this.f45577d);
            }
            if (mediaItem2.liveConfiguration.minPlaybackSpeed == -3.4028235E38f) {
                buildUpon.setMinPlaybackSpeed(this.f45580g);
            }
            if (mediaItem2.liveConfiguration.maxPlaybackSpeed == -3.4028235E38f) {
                buildUpon.setMaxPlaybackSpeed(this.f45581h);
            }
            if (mediaItem2.liveConfiguration.minOffsetMs == C1848C.TIME_UNSET) {
                buildUpon.setMinOffsetMs(this.f45578e);
            }
            if (mediaItem2.liveConfiguration.maxOffsetMs == C1848C.TIME_UNSET) {
                buildUpon.setMaxOffsetMs(this.f45579f);
            }
            MediaItem.LiveConfiguration build = buildUpon.build();
            if (!build.equals(mediaItem2.liveConfiguration)) {
                mediaItem2 = mediaItem2.buildUpon().setLiveConfiguration(build).build();
            }
            InterfaceC13238tY0 mo10207a = m29109a.mo10207a(mediaItem2);
            AbstractC12315ns0 abstractC12315ns0 = ((MediaItem.LocalConfiguration) Util.castNonNull(mediaItem2.localConfiguration)).subtitleConfigurations;
            if (!abstractC12315ns0.isEmpty()) {
                InterfaceC13238tY0[] interfaceC13238tY0Arr = new InterfaceC13238tY0[abstractC12315ns0.size() + 1];
                interfaceC13238tY0Arr[0] = mo10207a;
                for (int i = 0; i < abstractC12315ns0.size(); i++) {
                    if (this.f45582i) {
                        C8585zg c8585zg = new C8585zg(7, this, new Format.Builder().setSampleMimeType(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).mimeType).setLanguage(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).language).setSelectionFlags(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).selectionFlags).setRoleFlags(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).roleFlags).setLabel(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).label).setId(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).f21173id).build());
                        InterfaceC0826MJ interfaceC0826MJ = this.f45575b;
                        WX0 wx0 = new WX0(c8585zg, 7);
                        Object obj = new Object();
                        C1550XO c1550xo = new C1550XO();
                        int i2 = i + 1;
                        MediaItem fromUri = MediaItem.fromUri(((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i)).uri.toString());
                        Assertions.checkNotNull(fromUri.localConfiguration);
                        Assertions.checkNotNull(fromUri.localConfiguration);
                        MediaItem.DrmConfiguration drmConfiguration = fromUri.localConfiguration.drmConfiguration;
                        if (drmConfiguration == null) {
                            interfaceC8308vX2 = InterfaceC8308vX.f59095a;
                        } else {
                            synchronized (obj) {
                                try {
                                    interfaceC8308vX = (InterfaceC8308vX) Assertions.checkNotNull(!Util.areEqual(drmConfiguration, null) ? C1949bO.m10643a(drmConfiguration) : null);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            interfaceC8308vX2 = interfaceC8308vX;
                        }
                        interfaceC13238tY0Arr[i2] = new C10852et1(fromUri, interfaceC0826MJ, wx0, interfaceC8308vX2, c1550xo, 1048576);
                    } else {
                        interfaceC13238tY0Arr[i + 1] = new C10295bV1((MediaItem.SubtitleConfiguration) abstractC12315ns0.get(i), (InterfaceC0826MJ) Assertions.checkNotNull(this.f45575b), new C1550XO());
                    }
                }
                mo10207a = new TZ0(interfaceC13238tY0Arr);
            }
            InterfaceC13238tY0 interfaceC13238tY0 = mo10207a;
            MediaItem.ClippingConfiguration clippingConfiguration = mediaItem2.clippingConfiguration;
            long j = clippingConfiguration.startPositionUs;
            if (j != 0 || clippingConfiguration.endPositionUs != Long.MIN_VALUE || clippingConfiguration.relativeToDefaultPosition) {
                interfaceC13238tY0 = new C8401wy(interfaceC13238tY0, j, clippingConfiguration.endPositionUs, !clippingConfiguration.startsAtKeyFrame, clippingConfiguration.relativeToLiveWindow, clippingConfiguration.relativeToDefaultPosition);
            }
            Assertions.checkNotNull(mediaItem2.localConfiguration);
            if (mediaItem2.localConfiguration.adsConfiguration == null) {
                return interfaceC13238tY0;
            }
            Log.m10132w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return interfaceC13238tY0;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: b */
    public final InterfaceC12749qY0 mo10208b(InterfaceC8374wX interfaceC8374wX) {
        InterfaceC8374wX interfaceC8374wX2 = (InterfaceC8374wX) Assertions.checkNotNull(interfaceC8374wX, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        C6493eP c6493eP = this.f45574a;
        c6493eP.f44082g = interfaceC8374wX2;
        Iterator it = c6493eP.f44078c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC12749qY0) it.next()).mo10208b(interfaceC8374wX2);
        }
        return this;
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: c */
    public final void mo10209c(C1162RP c1162rp) {
        this.f45576c = (C1162RP) Assertions.checkNotNull(c1162rp);
        C6493eP c6493eP = this.f45574a;
        c6493eP.f44081f = c1162rp;
        C7467jO c7467jO = c6493eP.f44076a;
        synchronized (c7467jO) {
            c7467jO.f49973c = c1162rp;
        }
        Iterator it = c6493eP.f44078c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC12749qY0) it.next()).mo10209c(c1162rp);
        }
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: d */
    public final void mo10210d(boolean z) {
        this.f45582i = z;
        C6493eP c6493eP = this.f45574a;
        c6493eP.f44080e = z;
        C7467jO c7467jO = c6493eP.f44076a;
        synchronized (c7467jO) {
            c7467jO.f49972b = z;
        }
        Iterator it = c6493eP.f44078c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC12749qY0) it.next()).mo10210d(z);
        }
    }

    public C6626gP(InterfaceC0826MJ interfaceC0826MJ, C7467jO c7467jO) {
        this.f45575b = interfaceC0826MJ;
        C1162RP c1162rp = new C1162RP(0);
        this.f45576c = c1162rp;
        C6493eP c6493eP = new C6493eP(c7467jO, c1162rp);
        this.f45574a = c6493eP;
        if (interfaceC0826MJ != c6493eP.f44079d) {
            c6493eP.f44079d = interfaceC0826MJ;
            c6493eP.f44077b.clear();
            c6493eP.f44078c.clear();
        }
        this.f45577d = C1848C.TIME_UNSET;
        this.f45578e = C1848C.TIME_UNSET;
        this.f45579f = C1848C.TIME_UNSET;
        this.f45580g = -3.4028235E38f;
        this.f45581h = -3.4028235E38f;
        this.f45582i = true;
    }
}
