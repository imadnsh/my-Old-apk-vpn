package com.ironsource.mediationsdk.adunit.adapter.internal;

import com.ironsource.C3751Zf;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import p000.EnumC12072mN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class BaseAdAdapter<NetworkAdapter extends AdapterBaseInterface, Listener> {
    private final EnumC12072mN0 mAdFormat;
    protected final UUID mAdUnitObjectId;
    protected final NetworkSettings mNetworkSettings;

    public BaseAdAdapter(EnumC12072mN0 enumC12072mN0, NetworkSettings networkSettings) {
        this(enumC12072mN0, networkSettings, null);
    }

    public NetworkAdapter getNetworkAdapter() {
        NetworkAdapter networkadapter = (NetworkAdapter) C5141c.m22536c().m22553b(this.mNetworkSettings, C3751Zf.m20372b(this.mAdFormat), this.mAdUnitObjectId);
        if (networkadapter != null) {
            return networkadapter;
        }
        return null;
    }

    public NetworkSettings getNetworkSettings() {
        return this.mNetworkSettings;
    }

    public BaseAdAdapter(EnumC12072mN0 enumC12072mN0, NetworkSettings networkSettings, UUID uuid) {
        this.mAdFormat = enumC12072mN0;
        this.mNetworkSettings = networkSettings;
        this.mAdUnitObjectId = uuid;
    }
}
