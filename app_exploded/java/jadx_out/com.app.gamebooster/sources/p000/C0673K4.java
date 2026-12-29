package p000;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: K4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0673K4 extends AbstractC0397G4 {

    /* renamed from: a */
    public final /* synthetic */ int f7600a;

    public /* synthetic */ C0673K4(int i) {
        this.f7600a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ae, code lost:
    
        if (r0 >= 2) goto L28;
     */
    @Override // p000.AbstractC0397G4
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent mo2481a(android.content.Context r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0673K4.mo2481a(android.content.Context, java.lang.Object):android.content.Intent");
    }

    @Override // p000.AbstractC0397G4
    /* renamed from: b */
    public C0332F4 mo2482b(Context context, Object obj) {
        switch (this.f7600a) {
            case 0:
                AbstractC10379bz0.m10865q((C9167Jn1) obj, "input");
                return null;
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC10379bz0.m10865q(strArr, "input");
                if (strArr.length == 0) {
                    return new C0332F4(C13157t00.f57499a);
                }
                for (String str : strArr) {
                    if (AbstractC6490eM.m29076n(context, str) != 0) {
                        return null;
                    }
                }
                int m29786e0 = AbstractC11112gW0.m29786e0(strArr.length);
                if (m29786e0 < 16) {
                    m29786e0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C0332F4(linkedHashMap);
            default:
                return super.mo2482b(context, obj);
        }
    }

    @Override // p000.AbstractC0397G4
    /* renamed from: c */
    public final Object mo2483c(int i, Intent intent) {
        List arrayList;
        switch (this.f7600a) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Uri data2 = intent.getData();
                        if (data2 != null) {
                            linkedHashSet.add(data2);
                        }
                        ClipData clipData = intent.getClipData();
                        if (clipData == null && linkedHashSet.isEmpty()) {
                            arrayList = C12994s00.f56619a;
                        } else {
                            if (clipData != null) {
                                int itemCount = clipData.getItemCount();
                                for (int i2 = 0; i2 < itemCount; i2++) {
                                    Uri uri = clipData.getItemAt(i2).getUri();
                                    if (uri != null) {
                                        linkedHashSet.add(uri);
                                    }
                                }
                            }
                            arrayList = new ArrayList(linkedHashSet);
                        }
                        break;
                    }
                }
                break;
            case 1:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList2 = new ArrayList(intArrayExtra.length);
                        for (int i3 : intArrayExtra) {
                            arrayList2.add(Boolean.valueOf(i3 == 0));
                        }
                        break;
                    }
                }
                break;
        }
        return new C0204D4(i, intent);
    }
}
