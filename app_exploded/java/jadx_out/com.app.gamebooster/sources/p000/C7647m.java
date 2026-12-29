package p000;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Util;
import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.facebook.animated.gif.GifImage;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.ironsource.AbstractC3286A;
import com.ironsource.C3296A9;
import com.ironsource.C3304B;
import com.ironsource.C3383F6;
import com.ironsource.C3412H;
import com.ironsource.C3597R5;
import com.ironsource.InterfaceC3340D;
import com.ironsource.InterfaceC3730Yc;
import com.speedchecker.android.sdk.Workers.AkamaiWorker;
import com.speedchecker.android.sdk.Workers.BackupWorker;
import com.speedchecker.android.sdk.Workers.ConfigWorker;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7647m implements InterfaceC3730Yc, InterfaceC8396wt, OnSuccessListener, InterfaceC10519cr0, InterfaceC9418Oe0, SuccessContinuation, JNINoArgsFunctionBody, InterfaceC12626pm0, CO1, ListenerSet.Event, InterfaceC7606lQ, InterfaceC3340D, Continuation, InterfaceC0988On, InterfaceC9605Rq1, JNIFunctionBody {

    /* renamed from: a */
    public final /* synthetic */ int f52006a;

    /* renamed from: b */
    public final /* synthetic */ Object f52007b;

    public /* synthetic */ C7647m(C0877N7 c0877n7, YP0 yp0, C11279hY0 c11279hY0, IOException iOException, boolean z) {
        this.f52006a = 19;
        this.f52007b = c11279hY0;
    }

    @Override // com.ironsource.InterfaceC3340D
    /* renamed from: a */
    public AbstractC3286A mo11146a(C3304B c3304b, C3412H c3412h) {
        AbstractC3286A m18309b;
        m18309b = C3383F6.m18309b((C3383F6) this.f52007b, c3304b, c3412h);
        return m18309b;
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        List lambda$getOpenMeasurementVerificationScriptResources$11;
        lambda$getOpenMeasurementVerificationScriptResources$11 = AppLovinNativeAdImpl.lambda$getOpenMeasurementVerificationScriptResources$11((C0243Dg) this.f52007b, (C2648m5) obj);
        return lambda$getOpenMeasurementVerificationScriptResources$11;
    }

    @Override // p000.InterfaceC8396wt
    public Object attachCompleter(C8265ut c8265ut) {
        switch (this.f52006a) {
            case 1:
                c8265ut.m35005a(new C13574vc0(101, Hs2.m3329b(((AkamaiWorker) this.f52007b).getApplicationContext()), 0));
                return "Completer";
            case 5:
                c8265ut.m35005a(new C13574vc0(101, Hs2.m3329b(((BackupWorker) this.f52007b).getApplicationContext()), 0));
                return "Completer";
            case 9:
                c8265ut.m35005a(new C13574vc0(101, Hs2.m3329b(((ConfigWorker) this.f52007b).getApplicationContext()), 0));
                return "Completer";
            case 12:
                C8301vQ c8301vQ = (C8301vQ) this.f52007b;
                c8301vQ.mo8849A(new C6471e3(11, c8265ut, c8301vQ));
                return "Deferred.asListenableFuture";
            default:
                c8265ut.m35006b(((C0383Fr) ((C13893xZ1) this.f52007b).f60442b).m2418a());
                return "evaluateJavascript Future";
        }
    }

    @Override // p000.InterfaceC0988On
    /* renamed from: b */
    public long mo5377b(long j) {
        return Util.constrainValue((j * r0.f5491e) / C1848C.MICROS_PER_SECOND, 0L, ((H80) this.f52007b).f5496j - 1);
    }

    @Override // p000.CO1
    /* renamed from: c */
    public boolean mo1176c() {
        C8359wI c8359wI = (C8359wI) this.f52007b;
        CO1 co1 = c8359wI.f59623k0;
        boolean mo1176c = co1 != null ? co1.mo1176c() : false;
        C7923pu c7923pu = c8359wI.f59625m0;
        if (c7923pu.f55170a) {
            ((C8293vI) c7923pu.f55173d).remove();
            c7923pu.f55170a = false;
        }
        return mo1176c;
    }

    @Override // p000.InterfaceC10519cr0
    /* renamed from: d */
    public InterfaceC1458Vy mo3201d(F00 f00, int i, InterfaceC9345Mv1 interfaceC9345Mv1, C10192ar0 c10192ar0) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.f52007b;
        if (animatedFactoryV2Impl.f26670e == null) {
            animatedFactoryV2Impl.f26670e = new C0106Bc(new C0941O5(animatedFactoryV2Impl, 5), animatedFactoryV2Impl.f26666a, animatedFactoryV2Impl.f26676k);
        }
        C0106Bc c0106Bc = animatedFactoryV2Impl.f26670e;
        Bitmap.Config config = c10192ar0.f21547b;
        c0106Bc.getClass();
        if (C0106Bc.f1173b == null) {
            throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
        }
        C0025AN m163g = C0025AN.m163g(f00.f3893a);
        m163g.getClass();
        try {
            C11607jZ0 c11607jZ0 = (C11607jZ0) m163g.m169p();
            C1326Ty m694a = C0106Bc.m694a(f00.f3903k, c10192ar0, c11607jZ0.m31620e() != null ? GifImage.m16097a(c11607jZ0.m31620e(), c10192ar0) : GifImage.m16098b(c11607jZ0.m31621g(), c11607jZ0.m31624p(), c10192ar0));
            m163g.close();
            return m694a;
        } catch (Throwable th) {
            m163g.close();
            throw th;
        }
    }

    /* renamed from: e */
    public C1131Qu m32345e(C0495HS c0495hs) {
        C1195Ru c1195Ru = (C1195Ru) this.f52007b;
        URL url = (URL) c0495hs.f5793a;
        String concat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(concat, 4)) {
            Log.i(concat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1195Ru.f13441g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", C3597R5.f29669M);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) c0495hs.f5795c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    c1195Ru.f13435a.encode((C0576Ik) c0495hs.f5794b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String concat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(concat2, 4)) {
                        Log.i(concat2, String.format("Status Code: %d", valueOf));
                    }
                    AbstractC13019s81.m34122w(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    AbstractC13019s81.m34122w(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C1131Qu(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C1131Qu(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C1131Qu c1131Qu = new C1131Qu(responseCode, null, C1185Rk.m6471a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f13311a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c1131Qu;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (EncodingException e) {
            e = e;
            AbstractC13019s81.m34123x("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1131Qu(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            AbstractC13019s81.m34123x("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1131Qu(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            AbstractC13019s81.m34123x("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new C1131Qu(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            AbstractC13019s81.m34123x("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new C1131Qu(400, null, 0L);
        }
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        C1401V9 c1401v9 = (C1401V9) this.f52007b;
        AbstractC10379bz0.m10865q(objArr, "it");
        c1401v9.invoke();
        return Ti2.f14964a;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((C7507k0) this.f52007b).invoke(obj);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$fetchFromBackendAndCacheResponse$4;
        lambda$fetchFromBackendAndCacheResponse$4 = ConfigFetchHandler.lambda$fetchFromBackendAndCacheResponse$4((ConfigFetchHandler.FetchResponse) this.f52007b, (ConfigContainer) obj);
        return lambda$fetchFromBackendAndCacheResponse$4;
    }

    public /* synthetic */ C7647m(C0877N7 c0877n7, Object obj, int i) {
        this.f52006a = i;
        this.f52007b = obj;
    }

    @Override // com.ironsource.InterfaceC3730Yc
    /* renamed from: a */
    public void mo20279a(boolean z) {
        ((C3296A9) this.f52007b).m17601a(z);
    }

    @Override // p000.InterfaceC9605Rq1
    /* renamed from: apply, reason: collision with other method in class */
    public boolean mo36879apply(Object obj) {
        Uri uri = (Uri) this.f52007b;
        InterfaceC0993Os interfaceC0993Os = (InterfaceC0993Os) obj;
        AbstractC10379bz0.m10865q(uri, "$uri");
        AbstractC10379bz0.m10865q(interfaceC0993Os, "key");
        return interfaceC0993Os.mo2004b(uri);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        FirebaseRemoteConfigInfo lambda$ensureInitialized$0;
        lambda$ensureInitialized$0 = FirebaseRemoteConfig.lambda$ensureInitialized$0((Task) this.f52007b, task);
        return lambda$ensureInitialized$0;
    }

    public /* synthetic */ C7647m(C0877N7 c0877n7, Object obj, long j) {
        this.f52006a = 18;
        this.f52007b = obj;
    }

    @Override // p000.InterfaceC7606lQ
    /* renamed from: a */
    public C11081gG1 mo10649a(int i, TrackGroup trackGroup, int[] iArr) {
        C6693hQ c6693hQ = (C6693hQ) this.f52007b;
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (int i2 = 0; i2 < trackGroup.length; i2++) {
            m32841n.m29208a(new C6494eQ(i, trackGroup, i2, c6693hQ, iArr[i2]));
        }
        return m32841n.m31341g();
    }

    public /* synthetic */ C7647m(Object obj, int i) {
        this.f52006a = i;
        this.f52007b = obj;
    }

    @Override // expo.modules.kotlin.jni.JNINoArgsFunctionBody
    public Object invoke() {
        return Y81.m8445p(6, ((C0543ID) this.f52007b).f6238b.invoke());
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f52006a) {
            case 14:
                C0552IM c0552im = (C0552IM) this.f52007b;
                C11768kY0 c11768kY0 = (C11768kY0) ((InterfaceC0943O7) obj);
                c11768kY0.f50973x += c0552im.f6336g;
                c11768kY0.f50974y += c0552im.f6334e;
                break;
            case 15:
                ((InterfaceC0943O7) obj).getClass();
                break;
            case 16:
                ((C11768kY0) ((InterfaceC0943O7) obj)).f50963n = (PlaybackException) this.f52007b;
                break;
            case 17:
                VideoSize videoSize = (VideoSize) this.f52007b;
                C11768kY0 c11768kY02 = (C11768kY0) ((InterfaceC0943O7) obj);
                C0473H9 c0473h9 = c11768kY02.f50964o;
                if (c0473h9 != null) {
                    Format format = (Format) c0473h9.f5504c;
                    if (format.height == -1) {
                        c11768kY02.f50964o = new C0473H9(format.buildUpon().setWidth(videoSize.width).setHeight(videoSize.height).build(), c0473h9.f5503b, (String) c0473h9.f5505d, 8);
                    }
                }
                int i = videoSize.width;
                break;
            case 18:
                ((InterfaceC0943O7) obj).getClass();
                break;
            default:
                C11279hY0 c11279hY0 = (C11279hY0) this.f52007b;
                C11768kY0 c11768kY03 = (C11768kY0) ((InterfaceC0943O7) obj);
                c11768kY03.getClass();
                c11768kY03.f50971v = c11279hY0.f46345a;
                break;
        }
    }
}
