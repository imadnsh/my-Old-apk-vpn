package p000;

import java.util.Iterator;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: GX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0434GX implements InterfaceC12571pQ1, InterfaceC0773LX {

    /* renamed from: a */
    public final /* synthetic */ int f5050a;

    /* renamed from: b */
    public final InterfaceC12571pQ1 f5051b;

    /* renamed from: c */
    public final int f5052c;

    public C0434GX(InterfaceC12571pQ1 interfaceC12571pQ1, int i, int i2) {
        this.f5050a = i2;
        switch (i2) {
            case 1:
                this.f5051b = interfaceC12571pQ1;
                this.f5052c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + FilenameUtils.EXTENSION_SEPARATOR).toString());
            default:
                AbstractC10379bz0.m10865q(interfaceC12571pQ1, "sequence");
                this.f5051b = interfaceC12571pQ1;
                this.f5052c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + FilenameUtils.EXTENSION_SEPARATOR).toString());
        }
    }

    @Override // p000.InterfaceC0773LX
    /* renamed from: a */
    public final InterfaceC12571pQ1 mo2654a(int i) {
        switch (this.f5050a) {
            case 0:
                int i2 = this.f5052c + i;
                return i2 < 0 ? new C0434GX(this, i, 0) : new C0434GX(this.f5051b, i2, 0);
            default:
                int i3 = this.f5052c;
                return i >= i3 ? C13809x00.f60063a : new U12(this.f5051b, i, i3);
        }
    }

    @Override // p000.InterfaceC0773LX
    /* renamed from: b */
    public final InterfaceC12571pQ1 mo2655b(int i) {
        switch (this.f5050a) {
            case 0:
                int i2 = this.f5052c;
                int i3 = i2 + i;
                return i3 < 0 ? new C0434GX(this, i, 1) : new U12(this.f5051b, i2, i3);
            default:
                return i >= this.f5052c ? this : new C0434GX(this.f5051b, i, 1);
        }
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        switch (this.f5050a) {
            case 0:
                return new C0363FX(this);
            default:
                return new C0363FX(this, (byte) 0);
        }
    }
}
