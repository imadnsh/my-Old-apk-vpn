package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;

/* renamed from: gm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11157gm1 implements IO1 {

    /* renamed from: a */
    public Format f45816a;

    /* renamed from: b */
    public TimestampAdjuster f45817b;

    /* renamed from: c */
    public Yc2 f45818c;

    public C11157gm1(String str) {
        this.f45816a = new Format.Builder().setSampleMimeType(str).build();
    }

    @Override // p000.IO1
    /* renamed from: a */
    public final void mo1147a(ParsableByteArray parsableByteArray) {
        Assertions.checkStateNotNull(this.f45817b);
        Util.castNonNull(this.f45818c);
        long lastAdjustedTimestampUs = this.f45817b.getLastAdjustedTimestampUs();
        long timestampOffsetUs = this.f45817b.getTimestampOffsetUs();
        if (lastAdjustedTimestampUs == C1848C.TIME_UNSET || timestampOffsetUs == C1848C.TIME_UNSET) {
            return;
        }
        Format format = this.f45816a;
        if (timestampOffsetUs != format.subsampleOffsetUs) {
            Format build = format.buildUpon().setSubsampleOffsetUs(timestampOffsetUs).build();
            this.f45816a = build;
            this.f45818c.mo3880c(build);
        }
        int bytesLeft = parsableByteArray.bytesLeft();
        this.f45818c.mo3879b(parsableByteArray, bytesLeft, 0);
        this.f45818c.mo3878a(lastAdjustedTimestampUs, 1, bytesLeft, 0, null);
    }

    @Override // p000.IO1
    /* renamed from: b */
    public final void mo1148b(TimestampAdjuster timestampAdjuster, InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        this.f45817b = timestampAdjuster;
        c1350ul.m7301b();
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 5);
        this.f45818c = mo4490n;
        mo4490n.mo3880c(this.f45816a);
    }
}
