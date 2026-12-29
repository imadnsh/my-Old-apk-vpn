package p000;

import java.util.Set;
import org.json.JSONObject;

/* renamed from: Uf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9745Uf1 extends AbstractC10386c11 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9745Uf1(InterfaceC8790Co0 interfaceC8790Co0) {
        super("operations", interfaceC8790Co0);
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "prefs");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // p000.InterfaceC12137mn0
    /* renamed from: j */
    public final Q01 mo2292j(JSONObject jSONObject) {
        Q01 c1163rq;
        if (jSONObject == null) {
            PS0.m5635b("null jsonObject sent to OperationModelStore.create", null);
            return null;
        }
        if (!jSONObject.has("name")) {
            PS0.m5635b("jsonObject must have 'name' attribute", null);
            return null;
        }
        String string = jSONObject.getString("name");
        Set m32280R0 = AbstractC7626li.m32280R0(new String[]{"login-user", "login-user-from-subscription"});
        if (!jSONObject.has("onesignalId") && !m32280R0.contains(string)) {
            PS0.m5635b(string + " jsonObject must have 'onesignalId' attribute", null);
            return null;
        }
        String string2 = jSONObject.getString("name");
        if (string2 != null) {
            switch (string2.hashCode()) {
                case -1865677906:
                    if (string2.equals("delete-alias")) {
                        c1163rq = new C1163RQ();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -1793763409:
                    if (string2.equals("login-user")) {
                        c1163rq = new C12412oT0();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -1606689981:
                    if (string2.equals("track-purchase")) {
                        c1163rq = new Zc2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -1188793632:
                    if (string2.equals("set-property")) {
                        c1163rq = new C10616dS1();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -1080179201:
                    if (string2.equals("delete-subscription")) {
                        c1163rq = new C1291TQ();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -828599391:
                    if (string2.equals("update-subscription")) {
                        c1163rq = new C12458ok2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -713885378:
                    if (string2.equals("custom-event")) {
                        c1163rq = new Qc2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -516221659:
                    if (string2.equals("set-alias")) {
                        c1163rq = new ZR1();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case -92337283:
                    if (string2.equals("refresh-user")) {
                        c1163rq = new XF1();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 532599746:
                    if (string2.equals("login-user-from-subscription")) {
                        c1163rq = new C11758kT0();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 846157390:
                    if (string2.equals("create-subscription")) {
                        c1163rq = new C7728nH();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 1707031487:
                    if (string2.equals("transfer-subscription")) {
                        c1163rq = new C13742wd2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 1763437688:
                    if (string2.equals("delete-tag")) {
                        c1163rq = new C1487WQ();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 1852485538:
                    if (string2.equals("track-session-end")) {
                        c1163rq = new C11294hd2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 1983836079:
                    if (string2.equals("set-tag")) {
                        c1163rq = new C11105gS1();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
                case 2135250281:
                    if (string2.equals("track-session-start")) {
                        c1163rq = new C11457id2();
                        c1163rq.m5840t(jSONObject);
                        return c1163rq;
                    }
                    break;
            }
        }
        throw new Exception(AbstractC8323vk.m35202m("Unrecognized operation: ", string2));
    }
}
