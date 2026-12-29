package p000;

import androidx.media3.common.util.Assertions;
import java.util.Collections;
import java.util.List;

/* renamed from: cv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6397cv implements O22 {

    /* renamed from: a */
    public final List f42885a;

    public C6397cv(List list) {
        this.f42885a = list;
    }

    @Override // p000.O22
    /* renamed from: a */
    public final int mo1406a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p000.O22
    /* renamed from: b */
    public final List mo1407b(long j) {
        return j >= 0 ? this.f42885a : Collections.EMPTY_LIST;
    }

    @Override // p000.O22
    /* renamed from: c */
    public final long mo1408c(int i) {
        Assertions.checkArgument(i == 0);
        return 0L;
    }

    @Override // p000.O22
    /* renamed from: d */
    public final int mo1409d() {
        return 1;
    }
}
