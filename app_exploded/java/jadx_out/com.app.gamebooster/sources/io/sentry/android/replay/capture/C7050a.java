package io.sentry.android.replay.capture;

import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.C7115y;
import io.sentry.config.AbstractC7152a;
import java.util.Date;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: io.sentry.android.replay.capture.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7050a extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f48359i;

    /* renamed from: j */
    public final /* synthetic */ Object f48360j;

    /* renamed from: k */
    public final /* synthetic */ Object f48361k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC7052c f48362l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7050a(Object obj, Object obj2, AbstractC7052c abstractC7052c, int i) {
        super(0);
        this.f48359i = i;
        this.f48360j = obj;
        this.f48361k = obj2;
        this.f48362l = abstractC7052c;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f48359i) {
            case 0:
                C7070i c7070i = this.f48362l.f48375h;
                if (c7070i != null) {
                    c7070i.m30937h("replay.id", String.valueOf(this.f48361k));
                }
                break;
            case 1:
                C7070i c7070i2 = this.f48362l.f48375h;
                if (c7070i2 != null) {
                    c7070i2.m30937h("segment.id", String.valueOf(this.f48361k));
                }
                break;
            case 2:
                C7070i c7070i3 = this.f48362l.f48375h;
                if (c7070i3 != null) {
                    c7070i3.m30937h("replay.type", String.valueOf(this.f48361k));
                }
                break;
            case 3:
                C7070i c7070i4 = this.f48362l.f48375h;
                if (c7070i4 != null) {
                    c7070i4.m30937h("replay.flushed", String.valueOf(this.f48361k));
                }
                break;
            case 4:
                C7115y c7115y = (C7115y) this.f48361k;
                if (c7115y != null) {
                    AbstractC7052c abstractC7052c = this.f48362l;
                    C7070i c7070i5 = abstractC7052c.f48375h;
                    if (c7070i5 != null) {
                        c7070i5.m30937h("config.height", String.valueOf(c7115y.f48568b));
                    }
                    C7070i c7070i6 = abstractC7052c.f48375h;
                    if (c7070i6 != null) {
                        c7070i6.m30937h("config.width", String.valueOf(c7115y.f48567a));
                    }
                    C7070i c7070i7 = abstractC7052c.f48375h;
                    if (c7070i7 != null) {
                        c7070i7.m30937h("config.frame-rate", String.valueOf(c7115y.f48571e));
                    }
                    C7070i c7070i8 = abstractC7052c.f48375h;
                    if (c7070i8 != null) {
                        c7070i8.m30937h("config.bit-rate", String.valueOf(c7115y.f48572f));
                    }
                }
                break;
            case 5:
                Date date = (Date) this.f48361k;
                C7070i c7070i9 = this.f48362l.f48375h;
                if (c7070i9 != null) {
                    c7070i9.m30937h("segment.timestamp", date == null ? null : AbstractC7152a.m31018E(date.getTime()));
                }
                break;
            default:
                C7070i c7070i10 = this.f48362l.f48375h;
                if (c7070i10 != null) {
                    c7070i10.m30937h("replay.screen-at-start", String.valueOf(this.f48361k));
                }
                break;
        }
        return Ti2.f14964a;
    }
}
