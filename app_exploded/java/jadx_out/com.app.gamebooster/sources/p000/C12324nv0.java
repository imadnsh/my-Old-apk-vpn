package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* renamed from: nv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12324nv0 implements InterfaceC9326Mm0, InterfaceC10032Zo0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f53626a;

    /* renamed from: b */
    public final ConcurrentHashMap f53627b;

    public C12324nv0(InterfaceC10349bp0 interfaceC10349bp0, InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, InterfaceC8790Co0 interfaceC8790Co0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_sessionService");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "preferences");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "timeProvider");
        this.f53626a = interfaceC9864Wl0;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f53627b = concurrentHashMap;
        C12161mv0 c12161mv0 = new C12161mv0(interfaceC8790Co0, c7875pD);
        C11998lv0.f51946a.getClass();
        concurrentHashMap.put(C11998lv0.f51947b, new C12973rt0(c12161mv0, interfaceC11817kp0));
        concurrentHashMap.put(C11998lv0.f51948c, new C10801ec1(c12161mv0, interfaceC11817kp0));
        ((HR1) interfaceC10349bp0).mo2069i(this);
        Collection values = concurrentHashMap.values();
        AbstractC10379bz0.m10864p(values, "<get-values>(...)");
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((AbstractC1063Pv) it.next()).mo5765j();
        }
    }

    /* renamed from: a */
    public final void m32871a(EnumC7690mg enumC7690mg, String str) {
        boolean z;
        C11509iv0 c11509iv0;
        PS0.m5634a("InfluenceManager.attemptSessionUpgrade(entryAction: " + enumC7690mg + ", directId: " + str + ')', null);
        enumC7690mg.getClass();
        AbstractC1063Pv m32875g = enumC7690mg == EnumC7690mg.NOTIFICATION_CLICK ? m32875g() : null;
        ArrayList m32872b = m32872b(enumC7690mg);
        ArrayList arrayList = new ArrayList();
        if (m32875g != null) {
            c11509iv0 = m32875g.m5759d();
            EnumC12653pv0 enumC12653pv0 = EnumC12653pv0.DIRECT;
            if (str == null) {
                str = m32875g.f12040d;
            }
            z = m32877i(m32875g, enumC12653pv0, str, null);
        } else {
            z = false;
            c11509iv0 = null;
        }
        if (z) {
            PS0.m5634a("InfluenceManager.attemptSessionUpgrade: channel updated, search for ending direct influences on channels: " + m32872b, null);
            AbstractC10379bz0.m10862n(c11509iv0);
            arrayList.add(c11509iv0);
            Iterator it = m32872b.iterator();
            while (it.hasNext()) {
                AbstractC1063Pv abstractC1063Pv = (AbstractC1063Pv) it.next();
                EnumC12653pv0 enumC12653pv02 = abstractC1063Pv.f12038b;
                if (enumC12653pv02 != null && enumC12653pv02 == EnumC12653pv0.DIRECT) {
                    arrayList.add(abstractC1063Pv.m5759d());
                    abstractC1063Pv.m5766k();
                }
            }
        }
        PS0.m5634a("InfluenceManager.attemptSessionUpgrade: try UNATTRIBUTED to INDIRECT upgrade", null);
        Iterator it2 = m32872b.iterator();
        while (it2.hasNext()) {
            AbstractC1063Pv abstractC1063Pv2 = (AbstractC1063Pv) it2.next();
            EnumC12653pv0 enumC12653pv03 = abstractC1063Pv2.f12038b;
            if (enumC12653pv03 != null && enumC12653pv03 == EnumC12653pv0.UNATTRIBUTED) {
                JSONArray m5764i = abstractC1063Pv2.m5764i();
                if (m5764i.length() > 0 && enumC7690mg != EnumC7690mg.APP_CLOSE) {
                    C11509iv0 m5759d = abstractC1063Pv2.m5759d();
                    if (m32877i(abstractC1063Pv2, EnumC12653pv0.INDIRECT, null, m5764i)) {
                        arrayList.add(m5759d);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("InfluenceManager.attemptSessionUpgrade: Trackers after update attempt: ");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(m32875g());
        arrayList2.add(m32873c());
        sb.append(arrayList2);
        PS0.m5634a(sb.toString(), null);
    }

    /* renamed from: b */
    public final ArrayList m32872b(EnumC7690mg enumC7690mg) {
        ArrayList arrayList = new ArrayList();
        enumC7690mg.getClass();
        if (enumC7690mg == EnumC7690mg.APP_CLOSE) {
            return arrayList;
        }
        AbstractC1063Pv m32875g = enumC7690mg == EnumC7690mg.APP_OPEN ? m32875g() : null;
        if (m32875g != null) {
            arrayList.add(m32875g);
        }
        arrayList.add(m32873c());
        return arrayList;
    }

    /* renamed from: c */
    public final AbstractC1063Pv m32873c() {
        C11998lv0.f51946a.getClass();
        Object obj = this.f53627b.get(C11998lv0.f51947b);
        AbstractC10379bz0.m10862n(obj);
        return (AbstractC1063Pv) obj;
    }

    /* renamed from: d */
    public final ArrayList m32874d() {
        Collection values = this.f53627b.values();
        AbstractC10379bz0.m10864p(values, "<get-values>(...)");
        Collection collection = values;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1063Pv) it.next()).m5759d());
        }
        return arrayList;
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
        m32871a(((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f53626a).f38467d, null);
    }

    /* renamed from: g */
    public final AbstractC1063Pv m32875g() {
        C11998lv0.f51946a.getClass();
        Object obj = this.f53627b.get(C11998lv0.f51948c);
        AbstractC10379bz0.m10862n(obj);
        return (AbstractC1063Pv) obj;
    }

    /* renamed from: h */
    public final void m32876h(String str) {
        AbstractC10379bz0.m10865q(str, "messageId");
        PS0.m5634a("InfluenceManager.onDirectInfluenceFromIAM(messageId: " + str + ')', null);
        m32877i(m32873c(), EnumC12653pv0.DIRECT, str, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        r4 = r4 + 1;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32877i(p000.AbstractC1063Pv r10, p000.EnumC12653pv0 r11, java.lang.String r12, org.json.JSONArray r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12324nv0.m32877i(Pv, pv0, java.lang.String, org.json.JSONArray):boolean");
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        EnumC7690mg enumC7690mg = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f53626a).f38467d;
        ArrayList m32872b = m32872b(enumC7690mg);
        ArrayList arrayList = new ArrayList();
        PS0.m5634a("InfluenceManager.restartSessionIfNeeded(entryAction: " + enumC7690mg + "):\n channelTrackers: " + m32872b, null);
        Iterator it = m32872b.iterator();
        while (it.hasNext()) {
            AbstractC1063Pv abstractC1063Pv = (AbstractC1063Pv) it.next();
            JSONArray m5764i = abstractC1063Pv.m5764i();
            PS0.m5634a("InfluenceManager.restartSessionIfNeeded: lastIds: " + m5764i, null);
            C11509iv0 m5759d = abstractC1063Pv.m5759d();
            if (m5764i.length() > 0 ? m32877i(abstractC1063Pv, EnumC12653pv0.INDIRECT, null, m5764i) : m32877i(abstractC1063Pv, EnumC12653pv0.UNATTRIBUTED, null, null)) {
                arrayList.add(m5759d);
            }
        }
    }
}
