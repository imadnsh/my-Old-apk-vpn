package p000;

import java.util.ArrayList;

/* renamed from: rW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8029rW implements A90 {

    /* renamed from: a */
    public final /* synthetic */ int f56183a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f56184b;

    /* renamed from: c */
    public final /* synthetic */ V31 f56185c;

    public /* synthetic */ C8029rW(ArrayList arrayList, V31 v31, int i) {
        this.f56183a = i;
        this.f56184b = arrayList;
        this.f56185c = v31;
    }

    @Override // p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        switch (this.f56183a) {
            case 0:
                InterfaceC9618Rx0 interfaceC9618Rx0 = (InterfaceC9618Rx0) obj;
                boolean z = interfaceC9618Rx0 instanceof C7895pW;
                ArrayList arrayList = this.f56184b;
                if (z) {
                    arrayList.add(interfaceC9618Rx0);
                } else if (interfaceC9618Rx0 instanceof C7963qW) {
                    arrayList.remove(((C7963qW) interfaceC9618Rx0).f55628a);
                } else if (interfaceC9618Rx0 instanceof C7814oW) {
                    arrayList.remove(((C7814oW) interfaceC9618Rx0).f54033a);
                }
                this.f56185c.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                InterfaceC9618Rx0 interfaceC9618Rx02 = (InterfaceC9618Rx0) obj;
                boolean z2 = interfaceC9618Rx02 instanceof C9300Ma0;
                ArrayList arrayList2 = this.f56184b;
                if (z2) {
                    arrayList2.add(interfaceC9618Rx02);
                } else if (interfaceC9618Rx02 instanceof C9354Na0) {
                    arrayList2.remove(((C9354Na0) interfaceC9618Rx02).f10268a);
                }
                this.f56185c.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                break;
            default:
                InterfaceC9618Rx0 interfaceC9618Rx03 = (InterfaceC9618Rx0) obj;
                boolean z3 = interfaceC9618Rx03 instanceof C8959Fr1;
                ArrayList arrayList3 = this.f56184b;
                if (z3) {
                    arrayList3.add(interfaceC9618Rx03);
                } else if (interfaceC9618Rx03 instanceof C9013Gr1) {
                    arrayList3.remove(((C9013Gr1) interfaceC9618Rx03).f5313a);
                } else if (interfaceC9618Rx03 instanceof C8905Er1) {
                    arrayList3.remove(((C8905Er1) interfaceC9618Rx03).f3770a);
                }
                this.f56185c.setValue(Boolean.valueOf(!arrayList3.isEmpty()));
                break;
        }
        return Ti2.f14964a;
    }
}
