package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: kg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11790kg0 {

    /* renamed from: a */
    public final int f51056a;

    /* renamed from: b */
    public final int f51057b;

    /* renamed from: c */
    public final int f51058c;

    /* renamed from: d */
    public final int f51059d;

    public AbstractC11790kg0(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        this.f51056a = abstractC11627jg0.f50223x;
        this.f51057b = abstractC11627jg0.f50203d;
        this.f51058c = abstractC11627jg0.f50205f;
        this.f51059d = abstractC11627jg0.f50194C;
    }

    /* renamed from: a */
    public void mo1191a(WritableMap writableMap) {
        writableMap.putInt("numberOfPointers", this.f51056a);
        writableMap.putInt("handlerTag", this.f51057b);
        writableMap.putInt("state", this.f51058c);
        writableMap.putInt("pointerType", this.f51059d);
    }
}
