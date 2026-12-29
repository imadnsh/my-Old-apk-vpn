package p000;

import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: E1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0265E1 implements ZZ0 {
    protected int memoizedHashCode;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0133C1.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC8264us abstractC8264us) throws IllegalArgumentException {
        if (!abstractC8264us.mo33969m()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    /* renamed from: a */
    public final String m1717a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int getSerializedSize(InterfaceC12399oM1 interfaceC12399oM1);

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException();
    }

    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC7505jz.f50510j;
            C6598fz c6598fz = new C6598fz(bArr, serializedSize);
            writeTo(c6598fz);
            if (c6598fz.m29676o1() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(m1717a("byte array"), e);
        }
    }

    public AbstractC8264us toByteString() {
        try {
            int serializedSize = getSerializedSize();
            C8065rs c8065rs = AbstractC8264us.f58684b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC7505jz.f50510j;
            C6598fz c6598fz = new C6598fz(bArr, serializedSize);
            writeTo(c6598fz);
            if (c6598fz.m29676o1() == 0) {
                return new C8065rs(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(m1717a("ByteString"), e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int m31828R0 = AbstractC7505jz.m31828R0(serializedSize) + serializedSize;
        if (m31828R0 > 4096) {
            m31828R0 = 4096;
        }
        C6729hz c6729hz = new C6729hz(outputStream, m31828R0);
        c6729hz.mo29673l1(serializedSize);
        writeTo(c6729hz);
        if (c6729hz.f46736n > 0) {
            c6729hz.m30150t1();
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        Logger logger = AbstractC7505jz.f50510j;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        C6729hz c6729hz = new C6729hz(outputStream, serializedSize);
        writeTo(c6729hz);
        if (c6729hz.f46736n > 0) {
            c6729hz.m30150t1();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0133C1.addAll((Iterable) iterable, (List) list);
    }
}
