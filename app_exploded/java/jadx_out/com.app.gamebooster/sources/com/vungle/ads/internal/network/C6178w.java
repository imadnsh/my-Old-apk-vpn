package com.vungle.ads.internal.network;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.Uv2;

/* renamed from: com.vungle.ads.internal.network.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6178w extends ProxySelector {
    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        try {
            ProxySelector.getDefault().connectFailed(uri, socketAddress, iOException);
        } catch (Exception unused) {
        }
    }

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        try {
            List<Proxy> select = ProxySelector.getDefault().select(uri);
            AbstractC10379bz0.m10864p(select, "{\n                      …ri)\n                    }");
            return select;
        } catch (Exception unused) {
            return Uv2.m7483R(Proxy.NO_PROXY);
        }
    }
}
