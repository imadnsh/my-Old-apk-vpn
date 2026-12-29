package p000;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Cs2 implements O22 {

    /* renamed from: a */
    public final List f2260a;

    /* renamed from: b */
    public final long[] f2261b;

    /* renamed from: c */
    public final long[] f2262c;

    public Cs2(ArrayList arrayList) {
        this.f2260a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f2261b = new long[arrayList.size() * 2];
        for (int i = 0; i < arrayList.size(); i++) {
            C13461us2 c13461us2 = (C13461us2) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = this.f2261b;
            jArr[i2] = c13461us2.f58688b;
            jArr[i2 + 1] = c13461us2.f58689c;
        }
        long[] jArr2 = this.f2261b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f2262c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // p000.O22
    /* renamed from: a */
    public final int mo1406a(long j) {
        long[] jArr = this.f2262c;
        int binarySearchCeil = Util.binarySearchCeil(jArr, j, false, false);
        if (binarySearchCeil < jArr.length) {
            return binarySearchCeil;
        }
        return -1;
    }

    @Override // p000.O22
    /* renamed from: b */
    public final List mo1407b(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            List list = this.f2260a;
            if (i >= list.size()) {
                break;
            }
            int i2 = i * 2;
            long[] jArr = this.f2261b;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                C13461us2 c13461us2 = (C13461us2) list.get(i);
                Cue cue = c13461us2.f58687a;
                if (cue.line == -3.4028235E38f) {
                    arrayList2.add(c13461us2);
                } else {
                    arrayList.add(cue);
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new C8579za(26));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((C13461us2) arrayList2.get(i3)).f58687a.buildUpon().setLine((-1) - i3, 1).build());
        }
        return arrayList;
    }

    @Override // p000.O22
    /* renamed from: c */
    public final long mo1408c(int i) {
        Assertions.checkArgument(i >= 0);
        long[] jArr = this.f2262c;
        Assertions.checkArgument(i < jArr.length);
        return jArr[i];
    }

    @Override // p000.O22
    /* renamed from: d */
    public final int mo1409d() {
        return this.f2262c.length;
    }
}
