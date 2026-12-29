package p000;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: C1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0133C1 implements YZ0 {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll((Iterable) iterable, (List) collection);
    }

    public static UninitializedMessageException newUninitializedMessageException(ZZ0 zz0) {
        return new UninitializedMessageException();
    }

    /* renamed from: a */
    public final String m986a() {
        return "Reading " + getClass().getName() + " from a ByteString threw an IOException (should never happen).";
    }

    public abstract AbstractC0133C1 internalMergeFrom(AbstractC0265E1 abstractC0265E1);

    public boolean mergeDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        m36423mergeFrom((InputStream) new C0069B1(inputStream, AbstractC6466dz.m28985s(read, inputStream), 1), w40);
        return true;
    }

    /* renamed from: mergeFrom */
    public abstract AbstractC0133C1 m36433mergeFrom(AbstractC6466dz abstractC6466dz, W40 w40);

    /* renamed from: mergeFrom */
    public abstract AbstractC0133C1 m36434mergeFrom(byte[] bArr, int i, int i2);

    /* renamed from: mergeFrom */
    public abstract AbstractC0133C1 m36435mergeFrom(byte[] bArr, int i, int i2, W40 w40);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = AbstractC12333ny0.f53668a;
        iterable.getClass();
        if (iterable instanceof KM0) {
            List mo2563c = ((KM0) iterable).mo2563c();
            KM0 km0 = (KM0) list;
            int size = list.size();
            for (Object obj : mo2563c) {
                if (obj == null) {
                    String str = "Element at index " + (km0.size() - size) + " is null.";
                    for (int size2 = km0.size() - 1; size2 >= size; size2--) {
                        km0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC8264us) {
                    km0.mo2566g0((AbstractC8264us) obj);
                } else {
                    km0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC9715Tr1) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (T t : iterable) {
            if (t == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(t);
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
        return mergeDelimitedFrom(inputStream, W40.m7826a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36421mergeFrom(AbstractC6466dz abstractC6466dz) throws IOException {
        return m36433mergeFrom(abstractC6466dz, W40.m7826a());
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36424mergeFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
        try {
            AbstractC6466dz mo33970n = abstractC8264us.mo33970n();
            m36421mergeFrom(mo33970n);
            mo33970n.mo16659a(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m986a(), e2);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36425mergeFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
        try {
            AbstractC6466dz mo33970n = abstractC8264us.mo33970n();
            m36433mergeFrom(mo33970n, w40);
            mo33970n.mo16659a(0);
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m986a(), e2);
        }
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36426mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return m36434mergeFrom(bArr, 0, bArr.length);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36427mergeFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
        return m36435mergeFrom(bArr, 0, bArr.length, w40);
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36422mergeFrom(InputStream inputStream) throws IOException {
        AbstractC6466dz m28983f = AbstractC6466dz.m28983f(inputStream);
        m36421mergeFrom(m28983f);
        m28983f.mo16659a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36423mergeFrom(InputStream inputStream, W40 w40) throws IOException {
        AbstractC6466dz m28983f = AbstractC6466dz.m28983f(inputStream);
        m36433mergeFrom(m28983f, w40);
        m28983f.mo16659a(0);
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC0133C1 m36420mergeFrom(ZZ0 zz0) {
        if (getDefaultInstanceForType().getClass().isInstance(zz0)) {
            return internalMergeFrom((AbstractC0265E1) zz0);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
