package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.clientreport.C7146a;
import io.sentry.clientreport.C7147b;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.profilemeasurements.C7266a;
import io.sentry.profilemeasurements.C7267b;
import io.sentry.protocol.C7271A;
import io.sentry.protocol.C7273C;
import io.sentry.protocol.C7274D;
import io.sentry.protocol.C7275E;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7280J;
import io.sentry.protocol.C7281K;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7285d;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7289h;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7293l;
import io.sentry.protocol.C7294m;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7301q;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7304t;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7306v;
import io.sentry.protocol.C7308x;
import io.sentry.protocol.C7309y;
import io.sentry.protocol.C7310z;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.EnumC7272B;
import io.sentry.protocol.EnumC7288g;
import io.sentry.rrweb.C7340a;
import io.sentry.rrweb.C7346g;
import io.sentry.rrweb.C7348i;
import io.sentry.rrweb.C7349j;
import io.sentry.rrweb.C7351l;
import io.sentry.rrweb.C7352m;
import io.sentry.rrweb.EnumC7342c;
import io.sentry.util.AbstractC7386b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.p027io.IOUtils;
import p000.C6454dm;

/* renamed from: io.sentry.N0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6835N0 implements InterfaceC7251n0 {

    /* renamed from: c */
    public static final Charset f47493c = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final C6864U2 f47494a;

    /* renamed from: b */
    public final HashMap f47495b;

    public C6835N0(C6864U2 c6864u2) {
        this.f47494a = c6864u2;
        HashMap hashMap = new HashMap();
        this.f47495b = hashMap;
        hashMap.put(C7282a.class, new C7146a(4));
        hashMap.put(C7176g.class, new C7167f(0));
        hashMap.put(C7285d.class, new C7146a(5));
        hashMap.put(C7286e.class, new C7146a(6));
        hashMap.put(DebugImage.class, new C7146a(7));
        hashMap.put(C7287f.class, new C7146a(8));
        hashMap.put(C7289h.class, new C7146a(9));
        hashMap.put(EnumC7288g.class, new C7146a(10));
        hashMap.put(C7292k.class, new C7146a(12));
        hashMap.put(C7294m.class, new C7146a(14));
        hashMap.put(EnumC7272B.class, new C7146a(29));
        hashMap.put(C7295n.class, new C7146a(15));
        hashMap.put(C7296o.class, new C7146a(16));
        hashMap.put(C7297p.class, new C7146a(17));
        hashMap.put(C7301q.class, new C7146a(18));
        hashMap.put(C7383u1.class, new C7167f(1));
        hashMap.put(C7408v1.class, new C7167f(2));
        hashMap.put(C7420x1.class, new C7167f(3));
        hashMap.put(C7424y1.class, new C7167f(4));
        hashMap.put(C7266a.class, new C7146a(2));
        hashMap.put(C7267b.class, new C7146a(3));
        hashMap.put(C7302r.class, new C7146a(19));
        hashMap.put(C6792C1.class, new C7167f(5));
        hashMap.put(C7340a.class, new C7274D(9));
        hashMap.put(EnumC7342c.class, new C7274D(10));
        hashMap.put(C7346g.class, new C7274D(12));
        hashMap.put(C7348i.class, new C7274D(14));
        hashMap.put(C7349j.class, new C7274D(16));
        hashMap.put(C7351l.class, new C7274D(17));
        hashMap.put(C7352m.class, new C7274D(18));
        hashMap.put(C7304t.class, new C7146a(20));
        hashMap.put(C7305u.class, new C7146a(21));
        hashMap.put(C7160d2.class, new C7167f(7));
        hashMap.put(C7225j2.class, new C7167f(8));
        hashMap.put(C7230k2.class, new C7167f(9));
        hashMap.put(C7306v.class, new C7146a(22));
        hashMap.put(EnumC7356s2.class, new C7167f(10));
        hashMap.put(EnumC7361t2.class, new C7167f(11));
        hashMap.put(C7384u2.class, new C7167f(12));
        hashMap.put(C7417w2.class, new C7167f(15));
        hashMap.put(C6789B2.class, new C7167f(18));
        hashMap.put(C7308x.class, new C7146a(24));
        hashMap.put(C7309y.class, new C7146a(25));
        hashMap.put(C6872W2.class, new C7167f(19));
        hashMap.put(C7310z.class, new C7146a(26));
        hashMap.put(C7271A.class, new C7146a(27));
        hashMap.put(C7273C.class, new C7146a(28));
        hashMap.put(C6859T1.class, new C7167f(6));
        hashMap.put(C7275E.class, new C7274D(0));
        hashMap.put(C7276F.class, new C7274D(1));
        hashMap.put(C7171f3.class, new C7167f(21));
        hashMap.put(C7185h3.class, new C7167f(22));
        hashMap.put(C7226j3.class, new C7167f(23));
        hashMap.put(EnumC7236l3.class, new C7167f(24));
        hashMap.put(C7279I.class, new C7274D(2));
        hashMap.put(C7293l.class, new C7146a(13));
        hashMap.put(C7357s3.class, new C7167f(26));
        hashMap.put(C7147b.class, new C7146a(0));
        hashMap.put(C7281K.class, new C7274D(4));
        hashMap.put(C7280J.class, new C7274D(3));
    }

    @Override // io.sentry.InterfaceC7251n0
    /* renamed from: a */
    public final C7213c mo30578a(BufferedInputStream bufferedInputStream) {
        C6864U2 c6864u2 = this.f47494a;
        try {
            return c6864u2.getEnvelopeReader().mo30443a(bufferedInputStream);
        } catch (IOException e) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Error deserializing envelope.", e);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7251n0
    /* renamed from: b */
    public final void mo30579b(C7213c c7213c, OutputStream outputStream) {
        C6864U2 c6864u2 = this.f47494a;
        AbstractC7386b.m31279t(c7213c, "The SentryEnvelope object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f47493c), 512);
        try {
            ((C7160d2) c7213c.f48805b).serialize(new C7213c(bufferedWriter, c6864u2.getMaxDepth()), c6864u2.getLogger());
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            for (C7201i2 c7201i2 : (Iterable) c7213c.f48806c) {
                try {
                    byte[] m31133g = c7201i2.m31133g();
                    c7201i2.f48783a.serialize(new C7213c(bufferedWriter, c6864u2.getMaxDepth()), c6864u2.getLogger());
                    bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                    bufferedWriter.flush();
                    outputStream.write(m31133g);
                    bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                } catch (Exception e) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to create envelope item. Dropping it.", e);
                }
            }
        } finally {
            bufferedWriter.flush();
        }
    }

    @Override // io.sentry.InterfaceC7251n0
    /* renamed from: c */
    public final void mo30580c(Object obj, Writer writer) {
        AbstractC7386b.m31279t(obj, "The entity is required.");
        C6864U2 c6864u2 = this.f47494a;
        ILogger logger = c6864u2.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (logger.mo30506k(enumC7361t2)) {
            c6864u2.getLogger().mo30505i(enumC7361t2, "Serializing object: %s", m30583f(obj, c6864u2.isEnablePrettySerializationOutput()));
        }
        C7213c c7213c = new C7213c(writer, c6864u2.getMaxDepth());
        ((C6454dm) c7213c.f48806c).m28894H(c7213c, c6864u2.getLogger(), obj);
        writer.flush();
    }

    @Override // io.sentry.InterfaceC7251n0
    /* renamed from: d */
    public final Object mo30581d(Reader reader, Class cls) {
        Object mo30534c0;
        C6864U2 c6864u2 = this.f47494a;
        try {
            C6827L0 c6827l0 = new C6827L0(reader);
            try {
                InterfaceC7427z0 interfaceC7427z0 = (InterfaceC7427z0) this.f47495b.get(cls);
                if (interfaceC7427z0 != null) {
                    mo30534c0 = cls.cast(interfaceC7427z0.mo31009a(c6827l0, c6864u2.getLogger()));
                } else {
                    if (!cls.isArray() && !Collection.class.isAssignableFrom(cls) && !String.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
                        c6827l0.close();
                        return null;
                    }
                    mo30534c0 = c6827l0.mo30534c0();
                }
                c6827l0.close();
                return mo30534c0;
            } finally {
            }
        } catch (Exception e) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Error when deserializing", e);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7251n0
    /* renamed from: e */
    public final String mo30582e(Map map) {
        return m30583f(map, false);
    }

    /* renamed from: f */
    public final String m30583f(Object obj, boolean z) {
        StringWriter stringWriter = new StringWriter();
        C6864U2 c6864u2 = this.f47494a;
        C7213c c7213c = new C7213c(stringWriter, c6864u2.getMaxDepth());
        if (z) {
            c7213c.mo30643q("\t");
        }
        ((C6454dm) c7213c.f48806c).m28894H(c7213c, c6864u2.getLogger(), obj);
        return stringWriter.toString();
    }
}
