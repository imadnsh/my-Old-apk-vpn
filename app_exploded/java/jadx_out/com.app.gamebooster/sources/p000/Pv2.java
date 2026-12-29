package p000;

import android.util.SparseArray;
import com.facebook.react.common.mapbuffer.WritableMapBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Pv2 implements BV0 {

    /* renamed from: a */
    public final int f12042a;

    /* renamed from: b */
    public final int f12043b;

    /* renamed from: c */
    public final AV0 f12044c;

    /* renamed from: d */
    public final /* synthetic */ WritableMapBuffer f12045d;

    public Pv2(WritableMapBuffer writableMapBuffer, int i) {
        AV0 av0;
        this.f12045d = writableMapBuffer;
        this.f12042a = i;
        SparseArray sparseArray = writableMapBuffer.f26764a;
        int keyAt = sparseArray.keyAt(i);
        this.f12043b = keyAt;
        Object valueAt = sparseArray.valueAt(i);
        AbstractC10379bz0.m10864p(valueAt, "valueAt(...)");
        if (valueAt instanceof Boolean) {
            av0 = AV0.f239a;
        } else if (valueAt instanceof Integer) {
            av0 = AV0.f240b;
        } else if (valueAt instanceof Long) {
            av0 = AV0.f244f;
        } else if (valueAt instanceof Double) {
            av0 = AV0.f241c;
        } else if (valueAt instanceof String) {
            av0 = AV0.f242d;
        } else {
            if (!(valueAt instanceof CV0)) {
                throw new IllegalStateException("Key " + keyAt + " has value of unknown type: " + valueAt.getClass());
            }
            av0 = AV0.f243e;
        }
        this.f12044c = av0;
    }

    @Override // p000.BV0
    /* renamed from: a */
    public final long mo645a() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof Long) {
            return ((Number) valueAt).longValue();
        }
        throw new IllegalStateException(("Expected " + Long.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    /* renamed from: b */
    public final double mo646b() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof Double) {
            return ((Number) valueAt).doubleValue();
        }
        throw new IllegalStateException(("Expected " + Double.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    /* renamed from: c */
    public final String mo647c() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof String) {
            return (String) valueAt;
        }
        throw new IllegalStateException(("Expected " + String.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    /* renamed from: d */
    public final int mo648d() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof Integer) {
            return ((Number) valueAt).intValue();
        }
        throw new IllegalStateException(("Expected " + Integer.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    /* renamed from: e */
    public final CV0 mo649e() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof CV0) {
            return (CV0) valueAt;
        }
        throw new IllegalStateException(("Expected " + CV0.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    /* renamed from: f */
    public final boolean mo650f() {
        Object valueAt = this.f12045d.f26764a.valueAt(this.f12042a);
        int i = this.f12043b;
        if (valueAt == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (valueAt instanceof Boolean) {
            return ((Boolean) valueAt).booleanValue();
        }
        throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + i + ", found " + valueAt.getClass() + " instead.").toString());
    }

    @Override // p000.BV0
    public final int getKey() {
        return this.f12043b;
    }

    @Override // p000.BV0
    public final AV0 getType() {
        return this.f12044c;
    }
}
