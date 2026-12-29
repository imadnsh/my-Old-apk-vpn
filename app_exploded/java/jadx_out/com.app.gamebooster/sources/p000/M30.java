package p000;

import com.app.gamebooster.turbomodule.auth.NativeAuthModule;
import com.app.gamebooster.turbomodule.dnsoptimizer.NativeDnsOptimizerModule;
import com.app.gamebooster.turbomodule.icmpping.NativeIcmpPingModule;
import com.app.gamebooster.turbomodule.network.NativeappNetworkModule;
import com.app.gamebooster.turbomodule.optimization.NativeOptimizationModule;
import com.app.gamebooster.turbomodule.session.NativeSessionModule;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.ironsource.mediationsdk.C5142d;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M30 extends AbstractC0515Hm implements InterfaceC10431cI0 {

    /* renamed from: a */
    public final Object f9149a;

    public M30() {
        final int i = 0;
        final int i2 = 1;
        final int i3 = 2;
        final int i4 = 3;
        final int i5 = 4;
        final int i6 = 5;
        final int i7 = 6;
        this.f9149a = AbstractC10949fW0.m29437j0(new Pair("NativeAndroidOverlay", E30.f3110b), new Pair("NativeApkUpdater", H30.f5443b), new Pair("NativeAuth", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeappNetwork", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i2) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeappDeviceInfo", I30.f6168b), new Pair("NativeEventDispatch", J30.f6819b), new Pair("NativeIcmpPing", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i3) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeLogging", K30.f7593b), new Pair("NativeMgmNotifications", L30.f8389b), new Pair("NativeLocalNotifications", C13981y30.f60887b), new Pair("NativeRamCleaner", C14143z30.f61610b), new Pair("NativeOptimization", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i4) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativePlatform", A30.f36b), new Pair("NativeSession", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i5) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeSpeedTest", B30.f793b), new Pair("NativeUser", C30.f1569b), new Pair("NativeVpn", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i6) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeConnectionStats", D30.f2400b), new Pair("NativeDnsOptimizer", new Function1(this) { // from class: x30

            /* renamed from: b */
            public final /* synthetic */ M30 f60110b;

            {
                this.f60110b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
                switch (i7) {
                    case 0:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m30 = this.f60110b;
                        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e;
                        JF1 jf1 = IF1.f6249a;
                        return new NativeAuthModule(reactApplicationContext, (C6452dk) AbstractC0804Lz.m4589f(jf1, C6452dk.class, c13052sM1, null, null), (InterfaceC12348o30) AbstractC0804Lz.m4589f(jf1, InterfaceC12348o30.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf1, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m30.mo4618a().f50020b).f15041e, null, null));
                    case 1:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeappNetworkModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 2:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m302 = this.f60110b;
                        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e;
                        JF1 jf12 = IF1.f6249a;
                        return new NativeIcmpPingModule(reactApplicationContext, (C9548Qp0) AbstractC0804Lz.m4589f(jf12, C9548Qp0.class, c13052sM12, null, null), (InterfaceC0560IU) AbstractC0804Lz.m4589f(jf12, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) m302.mo4618a().f50020b).f15041e, null, null));
                    case 3:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        M30 m303 = this.f60110b;
                        C13052sM1 c13052sM13 = (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e;
                        JF1 jf13 = IF1.f6249a;
                        return new NativeOptimizationModule(reactApplicationContext, (X70) AbstractC0804Lz.m4589f(jf13, X70.class, c13052sM13, null, null), (G01) AbstractC0804Lz.m4589f(jf13, G01.class, (C13052sM1) ((C1320Ts) m303.mo4618a().f50020b).f15041e, null, null));
                    case 4:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeSessionModule(reactApplicationContext, (C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    case 5:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeVpnModule(reactApplicationContext, (Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                    default:
                        AbstractC10379bz0.m10865q(reactApplicationContext, C5142d.f36183E);
                        return new NativeDnsOptimizerModule(reactApplicationContext, (InterfaceC0560IU) AbstractC0804Lz.m4589f(IF1.f6249a, InterfaceC0560IU.class, (C13052sM1) ((C1320Ts) this.f60110b.mo4618a().f50020b).f15041e, null, null));
                }
            }
        }), new Pair("NativeWidget", F30.f3933b), new Pair("NativeWebView", G30.f4753b));
    }

    @Override // p000.InterfaceC10431cI0
    /* renamed from: a */
    public final C7473jU mo4618a() {
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU != null) {
            return c7473jU;
        }
        throw new IllegalStateException("KoinApplication has not been started");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        Function1 function1 = (Function1) this.f9149a.get(str);
        if (function1 == null) {
            return null;
        }
        F51 f51 = (F51) AbstractC0804Lz.m4589f(IF1.f6249a, F51.class, (C13052sM1) ((C1320Ts) mo4618a().f50020b).f15041e, null, null);
        File filesDir = reactApplicationContext.getFilesDir();
        AbstractC10379bz0.m10864p(filesDir, "getFilesDir(...)");
        f51.m2085a(filesDir, str);
        return (NativeModule) function1.invoke(reactApplicationContext);
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        return new C0177Cg(3);
    }
}
