package com.adapty.internal.utils;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/utils/ConnectivityHelper;", "", "Landroid/net/ConnectivityManager;", "connectivityManager", "<init>", "(Landroid/net/ConnectivityManager;)V", "Landroid/net/NetworkCapabilities;", "", "isInternetAvailable", "(Landroid/net/NetworkCapabilities;)Z", "Landroid/net/ConnectivityManager$NetworkCallback;", "callback", "LTi2;", "unregisterNetworkCallbackQuietly", "(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V", "hasInternetConnectivity", "()Z", "waitForInternetConnectivity", "(LyF;)Ljava/lang/Object;", "Landroid/net/ConnectivityManager;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ConnectivityHelper {
    private final ConnectivityManager connectivityManager;

    public ConnectivityHelper(ConnectivityManager connectivityManager) {
        AbstractC10379bz0.m10865q(connectivityManager, "connectivityManager");
        this.connectivityManager = connectivityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInternetAvailable(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterNetworkCallbackQuietly(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        try {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void waitForInternetConnectivity$lambda$3$onNetworkAvailable(AtomicBoolean atomicBoolean, ConnectivityHelper connectivityHelper, InterfaceC7640lu interfaceC7640lu, ConnectivityManager.NetworkCallback networkCallback) {
        if (atomicBoolean.compareAndSet(false, true)) {
            connectivityHelper.unregisterNetworkCallbackQuietly(connectivityHelper.connectivityManager, networkCallback);
            interfaceC7640lu.mo30168f(Ti2.f14964a, C2179xaa2d10f0.INSTANCE);
        }
    }

    public final boolean hasInternetConnectivity() {
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(this.connectivityManager.getActiveNetwork());
        return networkCapabilities != null && isInternetAvailable(networkCapabilities);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.net.ConnectivityManager$NetworkCallback, com.adapty.internal.utils.ConnectivityHelper$waitForInternetConnectivity$2$callback$1] */
    public final Object waitForInternetConnectivity(InterfaceC8489yF interfaceC8489yF) {
        Object m34972o;
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        boolean hasInternetConnectivity = hasInternetConnectivity();
        Ti2 ti2 = Ti2.f14964a;
        if (hasInternetConnectivity) {
            c7770nu.mo30168f(ti2, ConnectivityHelper$waitForInternetConnectivity$2$1.INSTANCE);
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ?? r4 = new ConnectivityManager.NetworkCallback() { // from class: com.adapty.internal.utils.ConnectivityHelper$waitForInternetConnectivity$2$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    AbstractC10379bz0.m10865q(network, "network");
                    ConnectivityHelper.waitForInternetConnectivity$lambda$3$onNetworkAvailable(atomicBoolean, this, c7770nu, this);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    boolean isInternetAvailable;
                    AbstractC10379bz0.m10865q(network, "network");
                    AbstractC10379bz0.m10865q(networkCapabilities, "networkCapabilities");
                    isInternetAvailable = this.isInternetAvailable(networkCapabilities);
                    if (isInternetAvailable) {
                        ConnectivityHelper.waitForInternetConnectivity$lambda$3$onNetworkAvailable(atomicBoolean, this, c7770nu, this);
                    }
                }
            };
            try {
                this.connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addCapability(16).build(), (ConnectivityManager.NetworkCallback) r4);
                m34972o = ti2;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (C11574jI1.m31478a(m34972o) == null) {
                c7770nu.m32865v(new ConnectivityHelper$waitForInternetConnectivity$2$4(atomicBoolean, this, r4));
            } else if (atomicBoolean.compareAndSet(false, true)) {
                c7770nu.mo30168f(ti2, ConnectivityHelper$waitForInternetConnectivity$2$3$1.INSTANCE);
            }
        }
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : ti2;
    }
}
