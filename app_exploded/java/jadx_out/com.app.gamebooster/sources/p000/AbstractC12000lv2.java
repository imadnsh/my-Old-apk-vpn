package p000;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/* renamed from: lv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12000lv2 {

    /* renamed from: a */
    public final UUID f51951a;

    /* renamed from: b */
    public final C12655pv2 f51952b;

    /* renamed from: c */
    public final Set f51953c;

    public AbstractC12000lv2(UUID uuid, C12655pv2 c12655pv2, LinkedHashSet linkedHashSet) {
        AbstractC10379bz0.m10865q(uuid, "id");
        AbstractC10379bz0.m10865q(c12655pv2, "workSpec");
        AbstractC10379bz0.m10865q(linkedHashSet, "tags");
        this.f51951a = uuid;
        this.f51952b = c12655pv2;
        this.f51953c = linkedHashSet;
    }
}
