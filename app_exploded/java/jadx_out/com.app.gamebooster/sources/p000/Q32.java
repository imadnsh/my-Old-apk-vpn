package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LQ32;", "Ll11;", "LZ32;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q32 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Object f12187a;

    /* renamed from: b */
    public final Object f12188b;

    /* renamed from: c */
    public final PointerInputEventHandler f12189c;

    public Q32(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj2 = (i & 2) != 0 ? null : obj2;
        this.f12187a = obj;
        this.f12188b = obj2;
        this.f12189c = pointerInputEventHandler;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new Z32(this.f12187a, this.f12188b, this.f12189c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q32)) {
            return false;
        }
        Q32 q32 = (Q32) obj;
        return AbstractC10379bz0.m10859k(this.f12187a, q32.f12187a) && AbstractC10379bz0.m10859k(this.f12188b, q32.f12188b) && this.f12189c == q32.f12189c;
    }

    public final int hashCode() {
        Object obj = this.f12187a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f12188b;
        return this.f12189c.hashCode() + ((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 961);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "pointerInput";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f12187a, "key1");
        c7826oi.m33063c(this.f12188b, "key2");
        c7826oi.m33063c(null, "keys");
        c7826oi.m33063c(this.f12189c, "pointerInputEventHandler");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        Z32 z32 = (Z32) abstractC11039g11;
        Object obj = z32.f18974a;
        Object obj2 = this.f12187a;
        boolean z = !AbstractC10379bz0.m10859k(obj, obj2);
        z32.f18974a = obj2;
        Object obj3 = z32.f18975b;
        Object obj4 = this.f12188b;
        if (!AbstractC10379bz0.m10859k(obj3, obj4)) {
            z = true;
        }
        z32.f18975b = obj4;
        Class<?> cls = z32.f18977d.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f12189c;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            z32.m8801t0();
        }
        z32.f18977d = pointerInputEventHandler;
    }
}
