package p000;

import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: pI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7880pI implements InterfaceC9922Xn0 {

    /* renamed from: a */
    public final InterfaceC10667dm0 f54697a;

    /* renamed from: b */
    public final InterfaceC9864Wl0 f54698b;

    /* renamed from: c */
    public final InterfaceC12297nm0 f54699c;

    /* renamed from: d */
    public final QD0 f54700d;

    /* renamed from: e */
    public final C9550Qq0 f54701e;

    /* renamed from: f */
    public final C13497v42 f54702f;

    /* renamed from: pI$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: pI$b */
    public static final class b extends EI0 implements InterfaceC13254te0 {
        public b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            C7880pI c7880pI = C7880pI.this;
            String name = ((C6630gT) c7880pI.f54699c).m29774a().name();
            C10157af1.f20200a.getClass();
            String m9308a = C10157af1.m9308a();
            AndroidUtils androidUtils = AndroidUtils.f38450a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c7880pI.f54698b).f38468e;
            AbstractC10379bz0.m10862n(context);
            androidUtils.getClass();
            return new C7796oI(name, m9308a, AndroidUtils.m24979a(context), "AndroidPush", Build.MODEL, Build.VERSION.RELEASE);
        }
    }

    static {
        new a(null);
    }

    public C7880pI(InterfaceC10667dm0 interfaceC10667dm0, InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC12297nm0 interfaceC12297nm0, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(interfaceC10667dm0, "customEventBackendService");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "applicationService");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "deviceService");
        AbstractC10379bz0.m10865q(qd0, "jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "identityVerificationService");
        this.f54697a = interfaceC10667dm0;
        this.f54698b = interfaceC9864Wl0;
        this.f54699c = interfaceC12297nm0;
        this.f54700d = qd0;
        this.f54701e = c9550Qq0;
        this.f54702f = AbstractC13019s81.m34078U(new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // p000.InterfaceC9922Xn0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo1452a(java.util.List r14, p000.InterfaceC8489yF r15) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7880pI.mo1452a(java.util.List, yF):java.lang.Object");
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: b */
    public final List mo1453b() {
        return Uv2.m7483R("custom-event");
    }
}
