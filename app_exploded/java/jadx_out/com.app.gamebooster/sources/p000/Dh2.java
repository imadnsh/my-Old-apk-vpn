package p000;

import android.location.Location;
import android.webkit.WebView;
import com.facebook.react.uimanager.UIManagerModule;
import com.speedchecker.android.sdk.Public.EDebug;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Dh2 implements Gh2, InterfaceC13913xg1, InterfaceC11991ls2, Nw2, InterfaceC12866rB2 {

    /* renamed from: a */
    public final Object f2856a;

    public /* synthetic */ Dh2(Object obj) {
        this.f2856a = obj;
    }

    @Override // p000.InterfaceC13913xg1
    /* renamed from: a */
    public void mo1578a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f2856a)) {
            ((ByteBuffer) this.f2856a).position(0);
            messageDigest.update(((ByteBuffer) this.f2856a).putLong(l.longValue()).array());
        }
    }

    @Override // p000.Gh2
    /* renamed from: b */
    public String mo1579b(String str) {
        return ((UIManagerModule) this.f2856a).resolveCustomDirectEventName(str);
    }

    @Override // p000.InterfaceC11991ls2
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) LV1.m4389k(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2856a).createWebView(webView));
    }

    @Override // p000.InterfaceC11991ls2
    /* renamed from: e */
    public String[] mo1580e() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2856a).getSupportedFeatures();
    }

    @Override // p000.InterfaceC11991ls2
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) LV1.m4389k(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2856a).getProfileStore());
    }

    @Override // p000.InterfaceC11991ls2
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) LV1.m4389k(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2856a).getStatics());
    }

    @Override // p000.InterfaceC11991ls2
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) LV1.m4389k(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2856a).getWebkitToCompatConverter());
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        ((Location[]) this.f2856a)[0] = location;
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        return ((C7437iw) this.f2856a).f49648a;
    }

    public Dh2() {
        this.f2856a = ByteBuffer.allocate(8);
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        EDebug.m27038l("@ AkamaiTest::SendToLogA:requestOneTimeLocation:onFailed: " + str);
    }
}
