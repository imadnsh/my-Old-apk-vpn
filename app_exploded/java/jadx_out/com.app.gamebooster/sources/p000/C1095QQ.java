package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* renamed from: QQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1095QQ extends AbstractC14045yU1 implements P22 {

    /* renamed from: n */
    public final X22 f12463n;

    public C1095QQ(X22 x22) {
        super(new U22[2], new C1918av[2]);
        int i = this.f61183g;
        C0616JM[] c0616jmArr = this.f61181e;
        Assertions.checkState(i == c0616jmArr.length);
        for (C0616JM c0616jm : c0616jmArr) {
            c0616jm.m3792v(1024);
        }
        this.f12463n = x22;
    }

    @Override // p000.P22
    /* renamed from: a */
    public final void mo5517a(long j) {
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: f */
    public final C0616JM mo6032f() {
        return new U22(1);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: g */
    public final AbstractC0691KM mo6033g() {
        return new C1918av(this);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: h */
    public final DecoderException mo6034h(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Override // p000.AbstractC14045yU1
    /* renamed from: i */
    public final DecoderException mo6035i(C0616JM c0616jm, AbstractC0691KM abstractC0691KM, boolean z) {
        U22 u22 = (U22) c0616jm;
        C1918av c1918av = (C1918av) abstractC0691KM;
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(u22.f7065e);
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            X22 x22 = this.f12463n;
            if (z) {
                x22.reset();
            }
            O22 mo8105f = x22.mo8105f(0, array, limit);
            long j = u22.f7067g;
            long j2 = u22.f15153j;
            c1918av.f7874c = j;
            c1918av.f21573e = mo8105f;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            c1918av.f21574f = j;
            c1918av.f7875d = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
