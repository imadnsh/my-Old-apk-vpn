package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XT0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final /* synthetic */ int f17688a;

    /* renamed from: b */
    public final /* synthetic */ int f17689b;

    /* renamed from: c */
    public final /* synthetic */ Map f17690c;

    /* renamed from: d */
    public final /* synthetic */ Function1 f17691d;

    /* renamed from: e */
    public final /* synthetic */ Function1 f17692e;

    /* renamed from: f */
    public final /* synthetic */ YT0 f17693f;

    public XT0(int i, int i2, Map map, Function1 function1, Function1 function12, YT0 yt0) {
        this.f17688a = i;
        this.f17689b = i2;
        this.f17690c = map;
        this.f17691d = function1;
        this.f17692e = function12;
        this.f17693f = yt0;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f17690c;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        this.f17692e.invoke(this.f17693f.f18588l);
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f17691d;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f17689b;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f17688a;
    }
}
