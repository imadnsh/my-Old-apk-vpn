package p000;

import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.common.C1848C;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class CY1 implements InterfaceC12858r90, MX0, InterfaceC12259nZ0, Hx2, Nw2, InterfaceC12866rB2 {

    /* renamed from: a */
    public Object f2029a;

    public /* synthetic */ CY1(Object obj) {
        this.f2029a = obj;
    }

    @Override // p000.MX0
    /* renamed from: a */
    public void mo1235a(int i, C0611JH c0611jh, long j, int i2) {
        ((MediaCodec) this.f2029a).queueSecureInputBuffer(i, 0, c0611jh.f7007i, j, i2);
    }

    @Override // p000.MX0
    /* renamed from: b */
    public void mo1238b(Bundle bundle) {
        ((MediaCodec) this.f2029a).setParameters(bundle);
    }

    @Override // p000.MX0
    /* renamed from: c */
    public void mo1239c(int i, int i2, int i3, long j) {
        ((MediaCodec) this.f2029a).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: d */
    public float mo1240d(float f, long j) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        C10246b90 m33256a = ((C7897pY) this.f2029a).m33256a(f);
        long j3 = m33256a.f21681c;
        return (((Math.signum(m33256a.f21679a) * AbstractC0011A9.m105a(j3 > 0 ? j2 / j3 : 1.0f).f61658b) * m33256a.f21680b) / j3) * 1000.0f;
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: e */
    public float mo1241e(float f, float f2, long j) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        C10246b90 m33256a = ((C7897pY) this.f2029a).m33256a(f2);
        long j3 = m33256a.f21681c;
        return (Math.signum(m33256a.f21679a) * m33256a.f21680b * AbstractC0011A9.m105a(j3 > 0 ? j2 / j3 : 1.0f).f61657a) + f;
    }

    @Override // p000.MX0
    /* renamed from: f */
    public void mo1242f() {
    }

    @Override // p000.MX0
    public void flush() {
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: g */
    public float mo1243g() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
        Toolbar toolbar = (Toolbar) this.f2029a;
        C0672K3 c0672k3 = toolbar.f20524a.f20481t;
        if (c0672k3 == null || !c0672k3.m3957m()) {
            Iterator it = toolbar.f20510G.f57806b.iterator();
            while (it.hasNext()) {
                ((C10966fd0) ((JZ0) it.next())).f45081a.m9892t(menuC12588pZ0);
            }
        }
        C11381i62 c11381i62 = toolbar.f20518O;
        if (c11381i62 != null) {
            c11381i62.mo1244h(menuC12588pZ0);
        }
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        return false;
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: j */
    public long mo1246j(float f) {
        return ((long) (Math.exp(((C7897pY) this.f2029a).m33257b(f) / (AbstractC10409c90.f22289a - 1.0d)) * 1000.0d)) * C1848C.MICROS_PER_SECOND;
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: k */
    public float mo1247k(float f, float f2) {
        double m33257b = ((C7897pY) this.f2029a).m33257b(f2);
        double d = AbstractC10409c90.f22289a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * m33257b) * r0.f54868a * r0.f54869b))) + f;
    }

    /* renamed from: l */
    public long m1248l(long j) {
        C8170tQ c8170tQ = (C8170tQ) this.f2029a;
        c8170tQ.getClass();
        if (C13280tm2.m34748b(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || C13280tm2.m34749c(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13145sw0.m34491b("maximumVelocity should be a positive value. You specified=" + ((Object) C13280tm2.m34753g(j)));
        }
        return IK1.m3462J(((C13769wm2) c8170tQ.f57688b).m35508b(C13280tm2.m34748b(j)), ((C13769wm2) c8170tQ.f57689c).m35508b(C13280tm2.m34749c(j)));
    }

    /* renamed from: m */
    public void mo1249m(int i) {
        ((WebSettingsBoundaryInterface) this.f2029a).setForceDark(i);
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        EDebug.m27038l("SCOldLocationManagerHelper:requestOneTimeLocation():onNewLocation");
        Ny2 ny2 = (Ny2) this.f2029a;
        Dh2 dh2 = ny2.f10554e;
        if (dh2 != null) {
            dh2.mo1250n(location);
        }
        ny2.mo5075a();
    }

    /* renamed from: o */
    public void mo1251o() {
        ((WebSettingsBoundaryInterface) this.f2029a).setForceDarkBehavior(2);
    }

    /* renamed from: p */
    public void mo1252p(boolean z) {
        ((WebSettingsBoundaryInterface) this.f2029a).setPaymentRequestEnabled(z);
    }

    @Override // p000.MX0
    public void shutdown() {
    }

    @Override // p000.MX0
    public void start() {
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        ZB2 zb2 = (ZB2) ((InterfaceC12866rB2) this.f2029a).zza();
        if (zb2 != null) {
            return zb2;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public CY1(InterfaceC2015cR interfaceC2015cR) {
        float f = DY1.f2725a;
        C7897pY c7897pY = new C7897pY();
        c7897pY.f54868a = f;
        float density = interfaceC2015cR.getDensity();
        float f2 = AbstractC10409c90.f22289a;
        c7897pY.f54869b = density * 386.0878f * 160.0f * 0.84f;
        this.f2029a = c7897pY;
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        EDebug.m27038l("SCOldLocationManagerHelper:requestOneTimeLocation():onFailed: " + str);
        Ny2 ny2 = (Ny2) this.f2029a;
        Dh2 dh2 = ny2.f10554e;
        if (dh2 != null) {
            dh2.mo1236a(str);
        }
        ny2.mo5075a();
    }

    public CY1() {
        this.f2029a = new C8170tQ(0);
    }

    @Override // p000.Hx2
    /* renamed from: a */
    public void mo1237a(boolean z) {
        EDebug.m27038l("AkamaiTest::TCP test finished!");
        C6773ig c6773ig = (C6773ig) this.f2029a;
        C6773ig.m30352a(c6773ig, (C12332nx2) c6773ig.f47238d);
    }
}
