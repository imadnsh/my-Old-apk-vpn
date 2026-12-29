package com.unity3d.ads.core.domain;

import android.graphics.Bitmap;
import androidx.media3.common.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10987fk0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2", m28806f = "WebViewScreenCapture.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_UNPLAYED_AT_CLEANUP_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WebViewScreenCapture$captureScreenshot$2 extends P32 implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $id;
    final /* synthetic */ boolean $isPng;
    final /* synthetic */ int $quality;
    final /* synthetic */ double $samplingRate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebViewScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewScreenCapture$captureScreenshot$2(double d, Bitmap bitmap, boolean z, int i, WebViewScreenCapture webViewScreenCapture, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$samplingRate = d;
        this.$bitmap = bitmap;
        this.$isPng = z;
        this.$quality = i;
        this.this$0 = webViewScreenCapture;
        this.$id = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        WebViewScreenCapture$captureScreenshot$2 webViewScreenCapture$captureScreenshot$2 = new WebViewScreenCapture$captureScreenshot$2(this.$samplingRate, this.$bitmap, this.$isPng, this.$quality, this.this$0, this.$id, interfaceC8489yF);
        webViewScreenCapture$captureScreenshot$2.L$0 = obj;
        return webViewScreenCapture$captureScreenshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((WebViewScreenCapture$captureScreenshot$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Bitmap createScaledBitmap;
        AndroidScreenshotUploader androidScreenshotUploader;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                double d = this.$samplingRate;
                Bitmap bitmap = this.$bitmap;
                boolean z = this.$isPng;
                int i2 = this.$quality;
                WebViewScreenCapture webViewScreenCapture = this.this$0;
                String str = this.$id;
                if (d >= 1.0d) {
                    createScaledBitmap = bitmap;
                } else {
                    int m29574k0 = C10987fk0.m29574k0(bitmap.getWidth() * d);
                    if (m29574k0 < 1) {
                        m29574k0 = 1;
                    }
                    int m29574k02 = C10987fk0.m29574k0(bitmap.getHeight() * d);
                    if (m29574k02 < 1) {
                        m29574k02 = 1;
                    }
                    createScaledBitmap = Bitmap.createScaledBitmap(bitmap, m29574k0, m29574k02, true);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (z) {
                    createScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                } else {
                    createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                }
                if (createScaledBitmap != bitmap) {
                    createScaledBitmap.recycle();
                }
                androidScreenshotUploader = webViewScreenCapture.uploader;
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC10379bz0.m10864p(byteArray, "toByteArray(...)");
                String str2 = z ? MimeTypes.IMAGE_PNG : MimeTypes.IMAGE_JPEG;
                this.label = 1;
                if (androidScreenshotUploader.invoke(str, byteArray, str2, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        return Ti2.f14964a;
    }
}
