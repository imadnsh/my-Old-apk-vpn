package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.BufferedSource;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.EI0;
import p000.TE1;
import p000.Ti2;
import p000.XE1;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"", "headerId", "", "dataSize", "LTi2;", "invoke", "(IJ)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 9, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZipFilesKt$readEntry$1 extends EI0 implements Function2 {
    final /* synthetic */ XE1 $compressedSize;
    final /* synthetic */ TE1 $hasZip64Extra;
    final /* synthetic */ XE1 $offset;
    final /* synthetic */ long $requiredZip64ExtraSize;
    final /* synthetic */ XE1 $size;
    final /* synthetic */ BufferedSource $this_readEntry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFilesKt$readEntry$1(TE1 te1, long j, XE1 xe1, BufferedSource bufferedSource, XE1 xe12, XE1 xe13) {
        super(2);
        this.$hasZip64Extra = te1;
        this.$requiredZip64ExtraSize = j;
        this.$size = xe1;
        this.$this_readEntry = bufferedSource;
        this.$compressedSize = xe12;
        this.$offset = xe13;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
        return Ti2.f14964a;
    }

    public final void invoke(int i, long j) {
        if (i == 1) {
            TE1 te1 = this.$hasZip64Extra;
            if (te1.f14597a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            te1.f14597a = true;
            if (j < this.$requiredZip64ExtraSize) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            XE1 xe1 = this.$size;
            long j2 = xe1.f17533a;
            if (j2 == 4294967295L) {
                j2 = this.$this_readEntry.readLongLe();
            }
            xe1.f17533a = j2;
            XE1 xe12 = this.$compressedSize;
            xe12.f17533a = xe12.f17533a == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
            XE1 xe13 = this.$offset;
            xe13.f17533a = xe13.f17533a == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
        }
    }
}
