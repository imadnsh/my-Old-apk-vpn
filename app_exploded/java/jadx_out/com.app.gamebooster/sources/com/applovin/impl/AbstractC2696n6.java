package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.n6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2696n6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final AppLovinAdLoadListener f25144g;

    /* renamed from: h */
    private final a f25145h;

    /* renamed from: com.applovin.impl.n6$a */
    public static final class a extends AbstractC2864y7 {
        public a(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
            super(jSONObject, jSONObject2, c2782l);
        }

        /* renamed from: a */
        public void m13529a(C2818t8 c2818t8) {
            if (c2818t8 == null) {
                throw new IllegalArgumentException("No aggregated vast response specified");
            }
            this.f26397b.add(c2818t8);
        }
    }

    /* renamed from: com.applovin.impl.n6$b */
    public static final class b extends AbstractC2696n6 {

        /* renamed from: i */
        private final String f25146i;

        public b(String str, AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
            super(abstractC2864y7, appLovinAdLoadListener, c2782l);
            this.f25146i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2818t8 m13527b = m13527b(this.f25146i);
            if (m13527b != null) {
                m13525a(m13527b);
                return;
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to process XML: " + this.f25146i);
            }
            m13528c(this.f25146i);
            m13526a(EnumC2873z7.XML_PARSING);
        }
    }

    /* renamed from: com.applovin.impl.n6$c */
    public static final class c extends AbstractC2696n6 {

        /* renamed from: i */
        private final JSONObject f25147i;

        public c(AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
            super(abstractC2864y7, appLovinAdLoadListener, c2782l);
            this.f25147i = abstractC2864y7.m15815b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.f25147i, "xml", null);
            if (!StringUtils.isValidString(string)) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "No VAST response received.");
                }
                m13526a(EnumC2873z7.NO_WRAPPER_RESPONSE);
            } else {
                if (string.length() >= ((Integer) this.f25138a.m14652a(C2548c5.f23627Z4)).intValue()) {
                    if (C2803p.m15039a()) {
                        this.f25140c.m15053b(this.f25139b, "VAST response is over max length");
                    }
                    m13526a(EnumC2873z7.XML_PARSING);
                    return;
                }
                C2818t8 m13527b = m13527b(string);
                if (m13527b != null) {
                    m13525a(m13527b);
                    return;
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Unable to process XML: ".concat(string));
                }
                m13528c(string);
                m13526a(EnumC2873z7.XML_PARSING);
            }
        }
    }

    /* renamed from: com.applovin.impl.n6$d */
    public static final class d extends AbstractC2696n6 {

        /* renamed from: i */
        private final C2818t8 f25148i;

        public d(C2818t8 c2818t8, AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
            super(abstractC2864y7, appLovinAdLoadListener, c2782l);
            if (c2818t8 == null) {
                throw new IllegalArgumentException("No response specified.");
            }
            if (abstractC2864y7 == null) {
                throw new IllegalArgumentException("No context specified.");
            }
            if (appLovinAdLoadListener == null) {
                throw new IllegalArgumentException("No callback specified.");
            }
            this.f25148i = c2818t8;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processing VAST Wrapper response...");
            }
            m13525a(this.f25148i);
        }
    }

    public AbstractC2696n6(AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super("TaskProcessVastResponse", c2782l);
        if (abstractC2864y7 == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.f25144g = appLovinAdLoadListener;
        this.f25145h = (a) abstractC2864y7;
    }

    /* renamed from: a */
    public static AbstractC2696n6 m13524a(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        return new c(new a(jSONObject, jSONObject2, c2782l), appLovinAdLoadListener, c2782l);
    }

    /* renamed from: b */
    public C2818t8 m13527b(String str) {
        try {
            return C2828u8.m15369a(str, this.f25138a);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Failed to process VAST response", th);
            }
            m13526a(EnumC2873z7.XML_PARSING);
            this.f25138a.m14617E().m14054a(this.f25139b, th);
            return null;
        }
    }

    /* renamed from: c */
    public void m13528c(String str) {
        if (str == null) {
            return;
        }
        Iterator<String> it = StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f25138a.m14652a(C2548c5.f23796s5)), 1).iterator();
        while (it.hasNext()) {
            C2818t8 m13527b = m13527b("<VAST>" + it.next() + "</VAST>");
            if (m13527b != null) {
                this.f25145h.m13529a(m13527b);
            }
        }
    }

    /* renamed from: a */
    public static AbstractC2696n6 m13523a(String str, JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        return new b(str, new a(jSONObject, jSONObject2, c2782l), appLovinAdLoadListener, c2782l);
    }

    /* renamed from: a */
    public static AbstractC2696n6 m13522a(C2818t8 c2818t8, AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        return new d(c2818t8, abstractC2864y7, appLovinAdLoadListener, c2782l);
    }

    /* renamed from: a */
    public void m13525a(C2818t8 c2818t8) {
        int m15817d = this.f25145h.m15817d();
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finished parsing XML at depth " + m15817d);
        }
        this.f25145h.m13529a(c2818t8);
        if (AbstractC2591g8.m12455b(c2818t8)) {
            int intValue = ((Integer) this.f25138a.m14652a(C2548c5.f23635a5)).intValue();
            if (m15817d < intValue) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "VAST response is wrapper. Resolving...");
                }
                this.f25138a.m14706s0().m12641a(new C2836v6(this.f25145h, this.f25144g, this.f25138a));
                return;
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Reached beyond max wrapper depth of " + intValue);
            }
            m13526a(EnumC2873z7.WRAPPER_LIMIT_REACHED);
            return;
        }
        if (AbstractC2591g8.m12452a(c2818t8)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "VAST response is inline. Rendering ad...");
            }
            this.f25138a.m14706s0().m12641a(new C2733q6(this.f25145h, this.f25144g, this.f25138a));
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "VAST response is an error");
        }
        m13526a(EnumC2873z7.NO_WRAPPER_RESPONSE);
    }

    /* renamed from: a */
    public void m13526a(EnumC2873z7 enumC2873z7) {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Failed to process VAST response due to VAST error code " + enumC2873z7);
        }
        AbstractC2591g8.m12447a(this.f25145h, this.f25144g, enumC2873z7, -6, this.f25138a);
    }
}
