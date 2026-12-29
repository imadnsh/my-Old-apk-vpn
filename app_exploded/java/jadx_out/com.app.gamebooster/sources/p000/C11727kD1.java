package p000;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.nio.ByteBuffer;

/* renamed from: kD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11727kD1 implements BV0 {

    /* renamed from: a */
    public final int f50697a;

    /* renamed from: b */
    public final /* synthetic */ ReadableMapBuffer f50698b;

    public C11727kD1(ReadableMapBuffer readableMapBuffer, int i) {
        this.f50698b = readableMapBuffer;
        this.f50697a = i;
    }

    @Override // p000.BV0
    /* renamed from: a */
    public final long mo645a() {
        m31890g(AV0.f244f);
        return this.f50698b.f26761a.getLong(this.f50697a + 4);
    }

    @Override // p000.BV0
    /* renamed from: b */
    public final double mo646b() {
        m31890g(AV0.f241c);
        return this.f50698b.f26761a.getDouble(this.f50697a + 4);
    }

    @Override // p000.BV0
    /* renamed from: c */
    public final String mo647c() {
        m31890g(AV0.f242d);
        int i = this.f50697a + 4;
        AV0[] av0Arr = ReadableMapBuffer.f26760d;
        return this.f50698b.m16169j(i);
    }

    @Override // p000.BV0
    /* renamed from: d */
    public final int mo648d() {
        m31890g(AV0.f240b);
        return this.f50698b.f26761a.getInt(this.f50697a + 4);
    }

    @Override // p000.BV0
    /* renamed from: e */
    public final CV0 mo649e() {
        m31890g(AV0.f243e);
        int i = this.f50697a + 4;
        AV0[] av0Arr = ReadableMapBuffer.f26760d;
        return this.f50698b.m16168f(i);
    }

    @Override // p000.BV0
    /* renamed from: f */
    public final boolean mo650f() {
        m31890g(AV0.f239a);
        int i = this.f50697a + 4;
        AV0[] av0Arr = ReadableMapBuffer.f26760d;
        return this.f50698b.f26761a.getInt(i) == 1;
    }

    /* renamed from: g */
    public final void m31890g(AV0 av0) {
        AV0 type = getType();
        if (av0 == type) {
            return;
        }
        throw new IllegalStateException(("Expected " + av0 + " for key: " + getKey() + " found " + type + " instead.").toString());
    }

    @Override // p000.BV0
    public final int getKey() {
        return this.f50698b.f26761a.getShort(this.f50697a) & 65535;
    }

    @Override // p000.BV0
    public final AV0 getType() {
        ByteBuffer byteBuffer = this.f50698b.f26761a;
        boolean enableAndroidTextMeasurementOptimizations = ((JA1) AbstractC1676ZI.f19141f).enableAndroidTextMeasurementOptimizations();
        int i = this.f50697a;
        return enableAndroidTextMeasurementOptimizations ? ReadableMapBuffer.f26760d[byteBuffer.getShort(i + 2) & 65535] : AV0.values()[byteBuffer.getShort(i + 2) & 65535];
    }
}
