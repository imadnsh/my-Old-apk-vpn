package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: if2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11463if2 implements O22 {

    /* renamed from: a */
    public final C10811ef2 f47230a;

    /* renamed from: b */
    public final long[] f47231b;

    /* renamed from: c */
    public final Map f47232c;

    /* renamed from: d */
    public final HashMap f47233d;

    /* renamed from: e */
    public final HashMap f47234e;

    public C11463if2(C10811ef2 c10811ef2, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f47230a = c10811ef2;
        this.f47233d = hashMap2;
        this.f47234e = hashMap3;
        this.f47232c = Collections.unmodifiableMap(hashMap);
        c10811ef2.getClass();
        TreeSet treeSet = new TreeSet();
        int i = 0;
        c10811ef2.m29170d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.f47231b = jArr;
    }

    @Override // p000.O22
    /* renamed from: a */
    public final int mo1406a(long j) {
        long[] jArr = this.f47231b;
        int binarySearchCeil = Util.binarySearchCeil(jArr, j, false, false);
        if (binarySearchCeil < jArr.length) {
            return binarySearchCeil;
        }
        return -1;
    }

    @Override // p000.O22
    /* renamed from: b */
    public final List mo1407b(long j) {
        C10811ef2 c10811ef2 = this.f47230a;
        c10811ef2.getClass();
        ArrayList arrayList = new ArrayList();
        c10811ef2.m29172g(j, c10811ef2.f44291h, arrayList);
        TreeMap treeMap = new TreeMap();
        c10811ef2.m29174i(j, false, c10811ef2.f44291h, treeMap);
        String str = c10811ef2.f44291h;
        Map map = this.f47232c;
        HashMap hashMap = this.f47233d;
        c10811ef2.m29173h(j, map, hashMap, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str2 = (String) this.f47234e.get(pair.second);
            if (str2 != null) {
                byte[] decode = Base64.decode(str2, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C11137gf2 c11137gf2 = (C11137gf2) Assertions.checkNotNull((C11137gf2) hashMap.get(pair.first));
                arrayList2.add(new Cue.Builder().setBitmap(decodeByteArray).setPosition(c11137gf2.f45733b).setPositionAnchor(0).setLine(c11137gf2.f45734c, 0).setLineAnchor(c11137gf2.f45736e).setSize(c11137gf2.f45737f).setBitmapHeight(c11137gf2.f45738g).setVerticalType(c11137gf2.f45741j).build());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C11137gf2 c11137gf22 = (C11137gf2) Assertions.checkNotNull((C11137gf2) hashMap.get(entry.getKey()));
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) Assertions.checkNotNull(builder.getText());
            for (C1552XQ c1552xq : (C1552XQ[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1552XQ.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c1552xq), spannableStringBuilder.getSpanEnd(c1552xq), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            builder.setLine(c11137gf22.f45734c, c11137gf22.f45735d);
            builder.setLineAnchor(c11137gf22.f45736e);
            builder.setPosition(c11137gf22.f45733b);
            builder.setSize(c11137gf22.f45737f);
            builder.setTextSize(c11137gf22.f45740i, c11137gf22.f45739h);
            builder.setVerticalType(c11137gf22.f45741j);
            arrayList2.add(builder.build());
        }
        return arrayList2;
    }

    @Override // p000.O22
    /* renamed from: c */
    public final long mo1408c(int i) {
        return this.f47231b[i];
    }

    @Override // p000.O22
    /* renamed from: d */
    public final int mo1409d() {
        return this.f47231b.length;
    }
}
