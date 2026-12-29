package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: R4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1141R4 extends AbstractC0810M4 {

    /* renamed from: a */
    public final /* synthetic */ int f12879a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1206S4 f12880b;

    /* renamed from: c */
    public final /* synthetic */ String f12881c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC0397G4 f12882d;

    public /* synthetic */ C1141R4(AbstractC1206S4 abstractC1206S4, String str, AbstractC0397G4 abstractC0397G4, int i) {
        this.f12879a = i;
        this.f12880b = abstractC1206S4;
        this.f12881c = str;
        this.f12882d = abstractC0397G4;
    }

    @Override // p000.AbstractC0810M4
    /* renamed from: a */
    public final void mo4619a(Object obj) {
        switch (this.f12879a) {
            case 0:
                AbstractC1206S4 abstractC1206S4 = this.f12880b;
                ArrayList arrayList = abstractC1206S4.f13616d;
                LinkedHashMap linkedHashMap = abstractC1206S4.f13614b;
                String str = this.f12881c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC0397G4 abstractC0397G4 = this.f12882d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0397G4 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    abstractC1206S4.mo6634b(intValue, abstractC0397G4, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                AbstractC1206S4 abstractC1206S42 = this.f12880b;
                ArrayList arrayList2 = abstractC1206S42.f13616d;
                LinkedHashMap linkedHashMap2 = abstractC1206S42.f13614b;
                String str2 = this.f12881c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC0397G4 abstractC0397G42 = this.f12882d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0397G42 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                arrayList2.add(str2);
                try {
                    abstractC1206S42.mo6634b(intValue2, abstractC0397G42, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str2);
                    throw e2;
                }
        }
    }

    /* renamed from: b */
    public void m6196b() {
        this.f12880b.m6638f(this.f12881c);
    }
}
