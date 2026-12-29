package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.u8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2828u8 {

    /* renamed from: a */
    private final C2803p f26081a;

    /* renamed from: b */
    private Stack f26082b;

    /* renamed from: c */
    private StringBuilder f26083c;

    /* renamed from: d */
    private long f26084d;

    /* renamed from: e */
    private b f26085e;

    /* renamed from: com.applovin.impl.u8$a */
    public class a implements ContentHandler {
        public a() {
        }

        @Override // org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            String trim = new String(Arrays.copyOfRange(cArr, i, i2)).trim();
            if (StringUtils.isValidString(trim)) {
                C2828u8.this.f26083c.append(trim);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endDocument() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - C2828u8.this.f26084d;
            C2803p unused = C2828u8.this.f26081a;
            if (C2803p.m15039a()) {
                C2828u8.this.f26081a.m15050a("XmlParser", AbstractC9327Mm1.m4806m(seconds, "Finished parsing in ", " seconds"));
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            C2828u8 c2828u8 = C2828u8.this;
            c2828u8.f26085e = (b) c2828u8.f26082b.pop();
            C2828u8.this.f26085e.m15379d(C2828u8.this.f26083c.toString().trim());
            C2828u8.this.f26083c.setLength(0);
        }

        @Override // org.xml.sax.ContentHandler
        public void endPrefixMapping(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i, int i2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void setDocumentLocator(Locator locator) {
        }

        @Override // org.xml.sax.ContentHandler
        public void skippedEntity(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void startDocument() {
            C2803p unused = C2828u8.this.f26081a;
            if (C2803p.m15039a()) {
                C2828u8.this.f26081a.m15050a("XmlParser", "Begin parsing...");
            }
            C2828u8.this.f26084d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }

        @Override // org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) {
            try {
                b bVar = !C2828u8.this.f26082b.isEmpty() ? (b) C2828u8.this.f26082b.peek() : null;
                b bVar2 = new b(str2, C2828u8.this.m15372a(attributes), bVar);
                if (bVar != null) {
                    bVar.m15378a(bVar2);
                }
                C2828u8.this.f26082b.push(bVar2);
            } catch (Exception e) {
                C2803p unused = C2828u8.this.f26081a;
                if (C2803p.m15039a()) {
                    C2828u8.this.f26081a.m15051a("XmlParser", AbstractC8323vk.m35203n("Unable to process element <", str2, ">"), e);
                }
                throw new SAXException("Failed to start element", e);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void startPrefixMapping(String str, String str2) {
        }
    }

    /* renamed from: com.applovin.impl.u8$b */
    public static class b extends C2818t8 {
        public b(String str, Map map, C2818t8 c2818t8) {
            super(str, map, c2818t8);
        }

        /* renamed from: a */
        public void m15378a(C2818t8 c2818t8) {
            if (c2818t8 == null) {
                throw new IllegalArgumentException("None specified.");
            }
            this.f26014e.add(c2818t8);
        }

        /* renamed from: d */
        public void m15379d(String str) {
            this.f26013d = str;
        }
    }

    public C2828u8(C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f26081a = c2782l.m14635Q();
    }

    /* renamed from: a */
    public static C2818t8 m15369a(String str, C2782l c2782l) {
        return new C2828u8(c2782l).m15377a(str);
    }

    /* renamed from: a */
    public C2818t8 m15377a(String str) {
        if (str != null) {
            this.f26083c = new StringBuilder();
            this.f26082b = new Stack();
            this.f26085e = null;
            Xml.parse(str, new a());
            b bVar = this.f26085e;
            if (bVar != null) {
                return bVar;
            }
            throw new SAXException("Unable to parse XML into node");
        }
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map m15372a(Attributes attributes) {
        if (attributes != null) {
            int length = attributes.getLength();
            HashMap hashMap = new HashMap(length);
            for (int i = 0; i < length; i++) {
                hashMap.put(attributes.getQName(i), attributes.getValue(i));
            }
            return hashMap;
        }
        return Collections.EMPTY_MAP;
    }
}
