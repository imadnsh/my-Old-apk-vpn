package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: gz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11195gz0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final /* synthetic */ int f45968a;

    /* renamed from: b */
    public final /* synthetic */ int f45969b;

    /* renamed from: c */
    public final /* synthetic */ Map f45970c;

    /* renamed from: d */
    public final /* synthetic */ Function1 f45971d;

    public C11195gz0(int i, int i2, Map map, Function1 function1) {
        this.f45968a = i;
        this.f45969b = i2;
        this.f45970c = map;
        this.f45971d = function1;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f45970c;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f45971d;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f45969b;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f45968a;
    }
}
