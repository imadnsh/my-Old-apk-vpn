package p000;

import android.util.Log;
import com.app.gamebooster.BridgeModule;
import com.app.gamebooster.SoftrouterService;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5216o9;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.util.ArrayDeque;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Kq2 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Nq2 f8225f;

    /* renamed from: g */
    public final /* synthetic */ JU1 f8226g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kq2(Nq2 nq2, JU1 ju1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8225f = nq2;
        this.f8226g = ju1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Kq2(this.f8225f, this.f8226g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Kq2 kq2 = (Kq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        kq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        SoftrouterService softrouterService;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Nq2 nq2 = this.f8225f;
        JU1 ju1 = this.f8226g;
        int i = ju1.f7187h;
        int i2 = i == 0 ? nq2.f10486r : i;
        int i3 = i == 0 ? nq2.f10487s : ju1.f7188i;
        if (ju1.f7182c != 0 && ju1.f7183d != 0) {
            C11037g02 c11037g02 = nq2.f10471c.f51870b;
            Boolean bool = Boolean.TRUE;
            c11037g02.getClass();
            c11037g02.m29682k(null, bool);
            nq2.f10485q = ((Number) nq2.f10473e.invoke()).longValue();
            String m2525g = GD0.m2525g(i2, "Ping ", i3, "ms\nJitter ", "ms");
            int i4 = ju1.f7185f;
            if (i4 != -1) {
                m2525g = (ju1.f7184e == 0 ? "TCP" : "UDP") + " FS " + i4 + IOUtils.LINE_SEPARATOR_UNIX + m2525g;
            }
            nq2.f10484p = m2525g;
            nq2.m5044f();
            SoftrouterService softrouterService2 = (SoftrouterService) nq2.f10469a;
            softrouterService2.getClass();
            int i5 = ju1.f7186g;
            int i6 = ju1.f7185f;
            int i7 = ju1.f7182c;
            int i8 = ju1.f7183d;
            int i9 = ju1.f7184e;
            int i10 = ju1.f7189j;
            String str = ju1.f7180a;
            String str2 = ju1.f7181b;
            long j = ju1.f7190k;
            Double d = ju1.f7191l;
            int i11 = ju1.f7192m;
            long incrementAndGet = AbstractC9977Yn1.f18819c.incrementAndGet();
            try {
                JSONObject jSONObject = new JSONObject();
                softrouterService = softrouterService2;
                try {
                    jSONObject.put("id", incrementAndGet);
                    jSONObject.put("time", i5);
                    jSONObject.put("fs_id", i6);
                    jSONObject.put("ip", i7);
                    jSONObject.put("port", i8);
                    jSONObject.put("type", i9);
                    jSONObject.put("ping", i2);
                    jSONObject.put("jitter", i3);
                    jSONObject.put("est_ping", i10);
                    jSONObject.put(C5216o9.f36910i, str);
                    jSONObject.put("city", str2);
                    jSONObject.put("last_fs_activity", j);
                    jSONObject.put("estimated_packet_loss", JSONObject.wrap(d));
                    jSONObject.put("estimated_packet_loss_confidence", i11);
                    String jSONObject2 = jSONObject.toString();
                    AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", incrementAndGet);
                    jSONObject3.put("session_time", i5);
                    jSONObject3.put("fs_id", i6);
                    jSONObject3.put(SafeDKWebAppInterface.f40850j, i7);
                    jSONObject3.put("port", i8);
                    jSONObject3.put("protocol", i9);
                    jSONObject3.put("last_rtt", i2);
                    jSONObject3.put("jitter", i3);
                    jSONObject3.put("estimated_ping", i10);
                    jSONObject3.put("last_fs_activity", j);
                    jSONObject3.put("estimated_packet_loss", JSONObject.wrap(d));
                    jSONObject3.put("estimated_packet_loss_confidence", i11);
                    jSONObject3.put(C5216o9.f36910i, str);
                    jSONObject3.put("city", str2);
                    String jSONObject4 = jSONObject3.toString();
                    AbstractC10379bz0.m10864p(jSONObject4, "toString(...)");
                    WritableMap createMap = Arguments.createMap();
                    createMap.putString("json", jSONObject2);
                    BridgeModule.sendEvent(AbstractC1676ZI.f19137b, "softrouterSimpleStatistic", createMap);
                    if (!AbstractC13814x12.m35599K0(jSONObject4)) {
                        synchronized (AbstractC9977Yn1.f18817a) {
                            try {
                                ArrayDeque arrayDeque = AbstractC9977Yn1.f18818b;
                                if (arrayDeque.size() >= 500) {
                                    arrayDeque.removeFirst();
                                }
                                arrayDeque.addLast(jSONObject4);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                softrouterService = softrouterService2;
            }
            softrouterService.f26613e.f50403a.mo6630b(new C11333hq2(ju1, i2, i3));
            nq2.f10486r = i2;
            nq2.f10487s = i3;
            int i12 = ju1.f7187h;
            int i13 = ju1.f7189j;
            int i14 = ju1.f7188i;
            Double d2 = ju1.f7191l;
            int i15 = ju1.f7192m;
            StringBuilder m2533o = GD0.m2533o(i12, "receiveSimpleStatistics raw={ping=", i13, ", est_ping=", ", jitter=");
            m2533o.append(i14);
            m2533o.append(", estimated_packet_loss=");
            m2533o.append(d2);
            m2533o.append(", estimated_packet_loss_confidence=");
            m2533o.append(i15);
            m2533o.append("}");
            Log.d("Softrouter service", m2533o.toString());
        }
        return Ti2.f14964a;
    }
}
