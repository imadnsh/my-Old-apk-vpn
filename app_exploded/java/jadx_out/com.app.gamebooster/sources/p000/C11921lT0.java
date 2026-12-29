package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: lT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11921lT0 implements InterfaceC9922Xn0 {

    /* renamed from: e */
    public static final /* synthetic */ int f51583e = 0;

    /* renamed from: a */
    public final InterfaceC11165gp0 f51584a;

    /* renamed from: b */
    public final C9280Lq0 f51585b;

    /* renamed from: c */
    public final C12811qt1 f51586c;

    /* renamed from: d */
    public final C9550Qq0 f51587d;

    /* renamed from: lT0$a */
    public static final class C7611a {
        public /* synthetic */ C7611a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7611a() {
        }
    }

    static {
        new C7611a(null);
    }

    public C11921lT0(InterfaceC11165gp0 interfaceC11165gp0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(interfaceC11165gp0, "_subscriptionBackend");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        this.f51584a = interfaceC11165gp0;
        this.f51585b = c9280Lq0;
        this.f51586c = c12811qt1;
        this.f51587d = c9550Qq0;
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: a */
    public final Object mo1452a(List list, InterfaceC8489yF interfaceC8489yF) {
        PS0.m5634a("LoginUserFromSubscriptionOperationExecutor(operation: " + list + ')', null);
        C9550Qq0 c9550Qq0 = this.f51587d;
        if (c9550Qq0.m6103b() && c9550Qq0.m6102a()) {
            PS0.m5640g("LoginUserFromSubscriptionOperation is not supported when identity verification is enabled. Dropping.", null);
            return new O20(P20.FAIL_NORETRY, null, null, null, 14, null);
        }
        if (((ArrayList) list).size() > 1) {
            throw new Exception("Only supports one operation! Attempted operations:\n" + list);
        }
        AbstractC9637Sf1 abstractC9637Sf1 = (AbstractC9637Sf1) AbstractC8207tz.m34795Q0(list);
        if (abstractC9637Sf1 instanceof C11758kT0) {
            return m32222c((C11758kT0) abstractC9637Sf1, (AbstractC0017AF) interfaceC8489yF);
        }
        throw new Exception("Unrecognized operation: " + abstractC9637Sf1);
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: b */
    public final List mo1453b() {
        return Uv2.m7483R("login-user-from-subscription");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[Catch: BackendException -> 0x002f, TryCatch #0 {BackendException -> 0x002f, blocks: (B:11:0x002b, B:12:0x0058, B:16:0x0066, B:19:0x008c, B:21:0x00b8, B:22:0x00bb, B:24:0x00c9, B:25:0x00ce, B:30:0x003e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c A[Catch: BackendException -> 0x002f, TryCatch #0 {BackendException -> 0x002f, blocks: (B:11:0x002b, B:12:0x0058, B:16:0x0066, B:19:0x008c, B:21:0x00b8, B:22:0x00bb, B:24:0x00c9, B:25:0x00ce, B:30:0x003e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32222c(p000.C11758kT0 r14, p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11921lT0.m32222c(kT0, AF):java.lang.Object");
    }
}
