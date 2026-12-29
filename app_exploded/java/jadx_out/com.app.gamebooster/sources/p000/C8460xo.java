package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.nio.ByteBuffer;

/* renamed from: xo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8460xo extends AbstractC14045yU1 {

    /* renamed from: n */
    public final C1058Ps f60612n;

    public C8460xo(C1058Ps c1058Ps) {
        super(new C0616JM[1], new C8391wo[1]);
        this.f60612n = c1058Ps;
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: f */
    public final C0616JM mo6032f() {
        return new C0616JM(1);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: g */
    public final AbstractC0691KM mo6033g() {
        return new C8391wo(this);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: h */
    public final DecoderException mo6034h(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: i */
    public final DecoderException mo6035i(C0616JM c0616jm, AbstractC0691KM abstractC0691KM, boolean z) {
        C8391wo c8391wo = (C8391wo) abstractC0691KM;
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c0616jm.f7065e);
            Assertions.checkState(byteBuffer.hasArray());
            Assertions.checkArgument(byteBuffer.arrayOffset() == 0);
            C1058Ps c1058Ps = this.f60612n;
            byte[] array = byteBuffer.array();
            int remaining = byteBuffer.remaining();
            c1058Ps.getClass();
            c8391wo.f59974e = C1058Ps.m5717d(remaining, array);
            c8391wo.f7874c = c0616jm.f7067g;
            return null;
        } catch (ImageDecoderException e) {
            return e;
        }
    }
}
