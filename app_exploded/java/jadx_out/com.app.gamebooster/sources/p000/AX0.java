package p000;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AX0 {

    /* renamed from: a */
    public final MeasurementManager f270a;

    public AX0(MeasurementManager measurementManager) {
        AbstractC10379bz0.m10865q(measurementManager, "mMeasurementManager");
        this.f270a = measurementManager;
    }

    /* renamed from: b */
    public static Object m193b(AX0 ax0, AbstractC1617YQ abstractC1617YQ, InterfaceC8489yF interfaceC8489yF) {
        new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF)).m32863t();
        MeasurementManager measurementManager = ax0.f270a;
        throw null;
    }

    /* renamed from: d */
    public static Object m194d(AX0 ax0, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        ax0.f270a.getMeasurementApiStatus(new ExecutorC0308Eh(2), new C0148CF(c7770nu));
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    /* renamed from: g */
    public static Object m195g(AX0 ax0, MX1 mx1, InterfaceC8489yF interfaceC8489yF) {
        Object m8934m = AbstractC1676ZI.m8934m(new C14212zX0(ax0, null), interfaceC8489yF);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }

    /* renamed from: h */
    public static Object m196h(AX0 ax0, Uri uri, InputEvent inputEvent, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        ax0.f270a.registerSource(uri, inputEvent, new ExecutorC0308Eh(2), new C0148CF(c7770nu));
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : Ti2.f14964a;
    }

    /* renamed from: j */
    public static Object m197j(AX0 ax0, Uri uri, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        ax0.f270a.registerTrigger(uri, new ExecutorC0308Eh(2), new C0148CF(c7770nu));
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : Ti2.f14964a;
    }

    /* renamed from: l */
    public static Object m198l(AX0 ax0, Ar2 ar2, InterfaceC8489yF interfaceC8489yF) {
        new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF)).m32863t();
        MeasurementManager measurementManager = ax0.f270a;
        throw null;
    }

    /* renamed from: n */
    public static Object m199n(AX0 ax0, Br2 br2, InterfaceC8489yF interfaceC8489yF) {
        new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF)).m32863t();
        MeasurementManager measurementManager = ax0.f270a;
        throw null;
    }

    /* renamed from: a */
    public Object m200a(AbstractC1617YQ abstractC1617YQ, InterfaceC8489yF interfaceC8489yF) {
        return m193b(this, abstractC1617YQ, interfaceC8489yF);
    }

    /* renamed from: c */
    public Object m201c(InterfaceC8489yF interfaceC8489yF) {
        return m194d(this, interfaceC8489yF);
    }

    /* renamed from: e */
    public Object m202e(MX1 mx1, InterfaceC8489yF interfaceC8489yF) {
        return m195g(this, mx1, interfaceC8489yF);
    }

    /* renamed from: f */
    public Object m203f(Uri uri, InputEvent inputEvent, InterfaceC8489yF interfaceC8489yF) {
        return m196h(this, uri, inputEvent, interfaceC8489yF);
    }

    /* renamed from: i */
    public Object m204i(Uri uri, InterfaceC8489yF interfaceC8489yF) {
        return m197j(this, uri, interfaceC8489yF);
    }

    /* renamed from: k */
    public Object m205k(Ar2 ar2, InterfaceC8489yF interfaceC8489yF) {
        return m198l(this, ar2, interfaceC8489yF);
    }

    /* renamed from: m */
    public Object m206m(Br2 br2, InterfaceC8489yF interfaceC8489yF) {
        return m199n(this, br2, interfaceC8489yF);
    }
}
