package p000;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.image.ImageDecoderException;
import com.adapty.internal.crossplatform.ActivityProvider;
import com.adapty.internal.crossplatform.CrossplatformHelper;
import com.adapty.internal.crossplatform.FileLocationTransformer;
import com.adapty.utils.FileLocation;
import com.applovin.impl.C2594h1;
import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.Key;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Provider;

/* renamed from: Ps */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1058Ps implements InterfaceC13009s50, ActivityProvider, L11, InterfaceC9418Oe0, InterfaceC7855ou, InterfaceC8372wV, ComponentRegistrarProcessor, FileLocationTransformer, Provider, DebugViewProvider, ListenerSet.Event {

    /* renamed from: b */
    public static final C1058Ps f11936b = new C1058Ps(0);

    /* renamed from: a */
    public final /* synthetic */ int f11937a;

    public /* synthetic */ C1058Ps(int i) {
        this.f11937a = i;
    }

    /* renamed from: d */
    public static Bitmap m5717d(int i, byte[] bArr) {
        try {
            return LV1.m4403r(i, bArr);
        } catch (ParserException e) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new ImageDecoderException(e2);
        }
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        C2594h1 lambda$getCustomTabsSettings$1;
        lambda$getCustomTabsSettings$1 = AppLovinNativeAdImpl.lambda$getCustomTabsSettings$1((C2648m5) obj);
        return lambda$getCustomTabsSettings$1;
    }

    @Override // p000.InterfaceC8372wV
    /* renamed from: c */
    public double mo5718c(double d) {
        switch (this.f11937a) {
            case 17:
                double d2 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 18:
                double d3 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 19:
                float[] fArr = C1067Pz.f12088a;
                return C1067Pz.m5795b(C1067Pz.f12090c, d);
            case 20:
                float[] fArr2 = C1067Pz.f12088a;
                return C1067Pz.m5794a(C1067Pz.f12090c, d);
            case 21:
                float[] fArr3 = C1067Pz.f12088a;
                return C1067Pz.m5797d(C1067Pz.f12091d, d);
            default:
                float[] fArr4 = C1067Pz.f12088a;
                return C1067Pz.m5796c(C1067Pz.f12091d, d);
        }
    }

    @Override // p000.InterfaceC7855ou
    public void cancel() {
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public InterfaceC12354o50[] mo3197e() {
        switch (this.f11937a) {
            case 1:
                return new InterfaceC12354o50[]{new C7999r2()};
            case 2:
                return new InterfaceC12354o50[]{new C8211u2()};
            case 3:
            default:
                return new InterfaceC12354o50[]{new C0075B7()};
            case 4:
                return new InterfaceC12354o50[]{new C0008A6(0)};
        }
    }

    /* renamed from: f */
    public void m5719f(Cipher cipher, Key key, ByteArrayInputStream byteArrayInputStream) {
        switch (this.f11937a) {
            case 11:
                cipher.init(2, key);
                return;
            case 12:
            default:
                byte[] bArr = new byte[12];
                if (byteArrayInputStream.read(bArr, 0, 12) != 12) {
                    throw new IOException("Input stream has insufficient data.");
                }
                cipher.init(2, key, new GCMParameterSpec(128, bArr));
                return;
            case 13:
                byte[] bArr2 = new byte[16];
                if (byteArrayInputStream.read(bArr2, 0, 16) != 16) {
                    throw new IOException("Input stream has insufficient data.");
                }
                cipher.init(2, key, new IvParameterSpec(bArr2));
                return;
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new DebuggingOverlayManager();
    }

    @Override // androidx.media3.common.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
        SurfaceView lambda$static$0;
        lambda$static$0 = DebugViewProvider.lambda$static$0(i, i2);
        return lambda$static$0;
    }

    @Override // com.adapty.internal.crossplatform.ActivityProvider
    public Activity invoke() {
        Activity Empty$lambda$0;
        Empty$lambda$0 = ActivityProvider.Companion.Empty$lambda$0();
        return Empty$lambda$0;
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List processRegistrar(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // com.adapty.internal.crossplatform.FileLocationTransformer
    public FileLocation invoke(String str) {
        FileLocation init$lambda$0;
        FileLocation init$lambda$1;
        switch (this.f11937a) {
            case 24:
                init$lambda$0 = CrossplatformHelper.Companion.init$lambda$0(str);
                return init$lambda$0;
            default:
                init$lambda$1 = CrossplatformHelper.Companion.init$lambda$1(str);
                return init$lambda$1;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        InterfaceC0943O7 interfaceC0943O7 = (InterfaceC0943O7) obj;
        switch (this.f11937a) {
            case 28:
                interfaceC0943O7.getClass();
                break;
            default:
                interfaceC0943O7.getClass();
                break;
        }
    }
}
