package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC0265E1;
import p000.AbstractC10826ek2;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC7505jz;
import p000.AbstractC8264us;
import p000.AbstractC9042Hf0;
import p000.AbstractC9327Mm1;
import p000.Au2;
import p000.C0069B1;
import p000.C10368bv1;
import p000.C1114Qh;
import p000.C11682jy1;
import p000.C12366o90;
import p000.C12659px0;
import p000.C13717wT0;
import p000.C7915pp;
import p000.C8105sV;
import p000.C9528Qf0;
import p000.C9636Sf0;
import p000.C9991Yu1;
import p000.EnumC9690Tf0;
import p000.InterfaceC10540cy0;
import p000.InterfaceC10866ey0;
import p000.InterfaceC11029fy0;
import p000.InterfaceC11518iy0;
import p000.InterfaceC11844ky0;
import p000.InterfaceC12399oM1;
import p000.InterfaceC9865Wl1;
import p000.InterfaceC9942Xx0;
import p000.InterfaceC9996Yx0;
import p000.P40;
import p000.Q71;
import p000.W40;
import p000.ZZ0;

/* renamed from: com.google.protobuf.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC3086e extends AbstractC0265E1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC3086e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C3093l unknownFields;

    public AbstractC3086e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C3093l.f27449f;
    }

    public static C9636Sf0 access$000(P40 p40) {
        p40.getClass();
        return (C9636Sf0) p40;
    }

    /* renamed from: b */
    public static void m16725b(AbstractC3086e abstractC3086e) {
        if (abstractC3086e == null || abstractC3086e.isInitialized()) {
            return;
        }
        UninitializedMessageException newUninitializedMessageException = abstractC3086e.newUninitializedMessageException();
        newUninitializedMessageException.getClass();
        throw new InvalidProtocolBufferException(newUninitializedMessageException.getMessage());
    }

    /* renamed from: c */
    public static AbstractC3086e m16726c(AbstractC3086e abstractC3086e, InputStream inputStream, W40 w40) {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            AbstractC6466dz m28983f = AbstractC6466dz.m28983f(new C0069B1(inputStream, AbstractC6466dz.m28985s(read, inputStream), 1));
            AbstractC3086e parsePartialFrom = parsePartialFrom(abstractC3086e, m28983f, w40);
            m28983f.mo16659a(0);
            return parsePartialFrom;
        } catch (InvalidProtocolBufferException e) {
            if (e.f27399a) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage(), e2);
        }
    }

    /* renamed from: d */
    public static AbstractC3086e m16727d(AbstractC3086e abstractC3086e, byte[] bArr, int i, int i2, W40 w40) {
        AbstractC3086e newMutableInstance = abstractC3086e.newMutableInstance();
        try {
            InterfaceC12399oM1 m8728b = C9991Yu1.f18909c.m8728b(newMutableInstance);
            m8728b.mo16767j(newMutableInstance, bArr, i, i + i2, new C1114Qh(w40));
            m8728b.mo16760c(newMutableInstance);
            return newMutableInstance;
        } catch (InvalidProtocolBufferException e) {
            if (e.f27399a) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m16648g();
        }
    }

    public static InterfaceC9942Xx0 emptyBooleanList() {
        return C7915pp.f55113d;
    }

    public static InterfaceC9996Yx0 emptyDoubleList() {
        return C8105sV.f57028d;
    }

    public static InterfaceC10866ey0 emptyFloatList() {
        return C12366o90.f53782d;
    }

    public static InterfaceC11029fy0 emptyIntList() {
        return C12659px0.f55228d;
    }

    public static InterfaceC11518iy0 emptyLongList() {
        return C13717wT0.f59743d;
    }

    public static <E> InterfaceC11844ky0 emptyProtobufList() {
        return C10368bv1.f22147d;
    }

    public static <T extends AbstractC3086e> T getDefaultInstance(Class<T> cls) {
        T t = (T) defaultInstanceMap.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((AbstractC3086e) AbstractC10826ek2.m29184b(cls)).getDefaultInstanceForType();
        if (t2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t2);
        return t2;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static InterfaceC11029fy0 mutableCopy(InterfaceC11029fy0 interfaceC11029fy0) {
        int size = interfaceC11029fy0.size();
        int i = size == 0 ? 10 : size * 2;
        C12659px0 c12659px0 = (C12659px0) interfaceC11029fy0;
        if (i >= c12659px0.f55230c) {
            return new C12659px0(Arrays.copyOf(c12659px0.f55229b, i), c12659px0.f55230c, true);
        }
        throw new IllegalArgumentException();
    }

    public static Object newMessageInfo(ZZ0 zz0, String str, Object[] objArr) {
        return new C11682jy1(zz0, str, objArr);
    }

    public static <ContainingType extends ZZ0, Type> C9636Sf0 newRepeatedGeneratedExtension(ContainingType containingtype, ZZ0 zz0, InterfaceC10540cy0 interfaceC10540cy0, int i, Au2 au2, boolean z, Class cls) {
        return new C9636Sf0(containingtype, Collections.EMPTY_LIST, zz0, new C9528Qf0(interfaceC10540cy0, i, au2, true, z));
    }

    public static <ContainingType extends ZZ0, Type> C9636Sf0 newSingularGeneratedExtension(ContainingType containingtype, Type type, ZZ0 zz0, InterfaceC10540cy0 interfaceC10540cy0, int i, Au2 au2, Class cls) {
        return new C9636Sf0(containingtype, type, zz0, new C9528Qf0(interfaceC10540cy0, i, au2, false, false));
    }

    public static <T extends AbstractC3086e> T parseDelimitedFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        T t2 = (T) m16726c(t, inputStream, W40.m7826a());
        m16725b(t2);
        return t2;
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
        AbstractC6466dz m28984g;
        if (byteBuffer.hasArray()) {
            m28984g = AbstractC6466dz.m28984g(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && AbstractC10826ek2.f44370d) {
            m28984g = new C3084c(byteBuffer, false);
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            m28984g = AbstractC6466dz.m28984g(bArr, 0, remaining, true);
        }
        T t2 = (T) parseFrom(t, m28984g, w40);
        m16725b(t2);
        return t2;
    }

    public static <T extends AbstractC3086e> T parsePartialFrom(T t, AbstractC6466dz abstractC6466dz, W40 w40) throws InvalidProtocolBufferException {
        T t2 = (T) t.newMutableInstance();
        try {
            InterfaceC12399oM1 m8728b = C9991Yu1.f18909c.m8728b(t2);
            C3085d c3085d = abstractC6466dz.f43721b;
            if (c3085d == null) {
                c3085d = new C3085d(abstractC6466dz);
            }
            m8728b.mo16763f(t2, c3085d, w40);
            m8728b.mo16760c(t2);
            return t2;
        } catch (InvalidProtocolBufferException e) {
            if (e.f27399a) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends AbstractC3086e> void registerDefaultInstance(Class<T> cls, T t) {
        t.markImmutable();
        defaultInstanceMap.put(cls, t);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(EnumC9690Tf0.f14891c);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
        c9991Yu1.getClass();
        return c9991Yu1.m8727a(getClass()).mo16764g(this);
    }

    public final <MessageType extends AbstractC3086e, BuilderType extends AbstractC9042Hf0> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(EnumC9690Tf0.f14893e);
    }

    public Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj) {
        return dynamicMethod(enumC9690Tf0, obj, null);
    }

    public abstract Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
        c9991Yu1.getClass();
        return c9991Yu1.m8727a(getClass()).mo16766i(this, (AbstractC3086e) obj);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final InterfaceC9865Wl1 getParserForType() {
        return (InterfaceC9865Wl1) dynamicMethod(EnumC9690Tf0.f14895g);
    }

    @Override // p000.AbstractC0265E1
    public int getSerializedSize(InterfaceC12399oM1 interfaceC12399oM1) {
        int mo16765h;
        int mo16765h2;
        if (isMutable()) {
            if (interfaceC12399oM1 == null) {
                C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
                c9991Yu1.getClass();
                mo16765h2 = c9991Yu1.m8727a(getClass()).mo16765h(this);
            } else {
                mo16765h2 = interfaceC12399oM1.mo16765h(this);
            }
            if (mo16765h2 >= 0) {
                return mo16765h2;
            }
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(mo16765h2, "serialized size must be non-negative, was "));
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (interfaceC12399oM1 == null) {
            C9991Yu1 c9991Yu12 = C9991Yu1.f18909c;
            c9991Yu12.getClass();
            mo16765h = c9991Yu12.m8727a(getClass()).mo16765h(this);
        } else {
            mo16765h = interfaceC12399oM1.mo16765h(this);
        }
        setMemoizedSerializedSize(mo16765h);
        return mo16765h;
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void makeImmutable() {
        C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
        c9991Yu1.getClass();
        c9991Yu1.m8727a(getClass()).mo16760c(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i, AbstractC8264us abstractC8264us) {
        if (this.unknownFields == C3093l.f27449f) {
            this.unknownFields = new C3093l();
        }
        C3093l c3093l = this.unknownFields;
        c3093l.m16816a();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        c3093l.m16820f((i << 3) | 2, abstractC8264us);
    }

    public final void mergeUnknownFields(C3093l c3093l) {
        this.unknownFields = C3093l.m16815e(this.unknownFields, c3093l);
    }

    public void mergeVarintField(int i, int i2) {
        if (this.unknownFields == C3093l.f27449f) {
            this.unknownFields = new C3093l();
        }
        C3093l c3093l = this.unknownFields;
        c3093l.m16816a();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        c3093l.m16820f(i << 3, Long.valueOf(i2));
    }

    public AbstractC3086e newMutableInstance() {
        return (AbstractC3086e) dynamicMethod(EnumC9690Tf0.f14892d);
    }

    public boolean parseUnknownField(int i, AbstractC6466dz abstractC6466dz) throws IOException {
        if ((i & 7) == 4) {
            return false;
        }
        if (this.unknownFields == C3093l.f27449f) {
            this.unknownFields = new C3093l();
        }
        return this.unknownFields.m16819d(i, abstractC6466dz);
    }

    public void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    public void setMemoizedSerializedSize(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC3087f.f27427a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC3087f.m16730c(this, sb, 0);
        return sb.toString();
    }

    @Override // p000.ZZ0
    public void writeTo(AbstractC7505jz abstractC7505jz) throws IOException {
        C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
        c9991Yu1.getClass();
        InterfaceC12399oM1 m8727a = c9991Yu1.m8727a(getClass());
        Q71 q71 = abstractC7505jz.f50512i;
        if (q71 == null) {
            q71 = new Q71();
            AbstractC12333ny0.m32878a(abstractC7505jz, "output");
            q71.f12243a = abstractC7505jz;
            abstractC7505jz.f50512i = q71;
        }
        m8727a.mo16762e(this, q71);
    }

    public static final <T extends AbstractC3086e> boolean isInitialized(T t, boolean z) {
        byte byteValue = ((Byte) t.dynamicMethod(EnumC9690Tf0.f14889a)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C9991Yu1 c9991Yu1 = C9991Yu1.f18909c;
        c9991Yu1.getClass();
        boolean mo16761d = c9991Yu1.m8727a(t.getClass()).mo16761d(t);
        if (z) {
            t.dynamicMethod(EnumC9690Tf0.f14890b, mo16761d ? t : null);
        }
        return mo16761d;
    }

    public final <MessageType extends AbstractC3086e, BuilderType extends AbstractC9042Hf0> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((AbstractC3086e) messagetype);
    }

    public Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0) {
        return dynamicMethod(enumC9690Tf0, null, null);
    }

    @Override // p000.InterfaceC10220b01
    public final AbstractC3086e getDefaultInstanceForType() {
        return (AbstractC3086e) dynamicMethod(EnumC9690Tf0.f14894f);
    }

    @Override // p000.ZZ0
    public final AbstractC9042Hf0 newBuilderForType() {
        return (AbstractC9042Hf0) dynamicMethod(EnumC9690Tf0.f14893e);
    }

    /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] */
    public final AbstractC9042Hf0 m36801toBuilder() {
        return ((AbstractC9042Hf0) dynamicMethod(EnumC9690Tf0.f14893e)).mergeFrom(this);
    }

    public static <T extends AbstractC3086e> T parseDelimitedFrom(T t, InputStream inputStream, W40 w40) throws InvalidProtocolBufferException {
        T t2 = (T) m16726c(t, inputStream, w40);
        m16725b(t2);
        return t2;
    }

    public static InterfaceC11518iy0 mutableCopy(InterfaceC11518iy0 interfaceC11518iy0) {
        int size = interfaceC11518iy0.size();
        int i = size == 0 ? 10 : size * 2;
        C13717wT0 c13717wT0 = (C13717wT0) interfaceC11518iy0;
        if (i >= c13717wT0.f59745c) {
            return new C13717wT0(Arrays.copyOf(c13717wT0.f59744b, i), c13717wT0.f59745c, true);
        }
        throw new IllegalArgumentException();
    }

    public static InterfaceC10866ey0 mutableCopy(InterfaceC10866ey0 interfaceC10866ey0) {
        int size = interfaceC10866ey0.size();
        int i = size == 0 ? 10 : size * 2;
        C12366o90 c12366o90 = (C12366o90) interfaceC10866ey0;
        if (i >= c12366o90.f53784c) {
            return new C12366o90(Arrays.copyOf(c12366o90.f53783b, i), c12366o90.f53784c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) parseFrom(t, byteBuffer, W40.m7826a());
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
        T t2 = (T) parseFrom(t, abstractC8264us, W40.m7826a());
        m16725b(t2);
        return t2;
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
        AbstractC6466dz mo33970n = abstractC8264us.mo33970n();
        T t2 = (T) parsePartialFrom(t, mo33970n, w40);
        mo33970n.mo16659a(0);
        m16725b(t2);
        return t2;
    }

    public static InterfaceC9996Yx0 mutableCopy(InterfaceC9996Yx0 interfaceC9996Yx0) {
        int size = interfaceC9996Yx0.size();
        int i = size == 0 ? 10 : size * 2;
        C8105sV c8105sV = (C8105sV) interfaceC9996Yx0;
        if (i >= c8105sV.f57030c) {
            return new C8105sV(Arrays.copyOf(c8105sV.f57029b, i), c8105sV.f57030c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, byte[] bArr) throws InvalidProtocolBufferException {
        T t2 = (T) m16727d(t, bArr, 0, bArr.length, W40.m7826a());
        m16725b(t2);
        return t2;
    }

    public static InterfaceC9942Xx0 mutableCopy(InterfaceC9942Xx0 interfaceC9942Xx0) {
        int size = interfaceC9942Xx0.size();
        int i = size == 0 ? 10 : size * 2;
        C7915pp c7915pp = (C7915pp) interfaceC9942Xx0;
        if (i >= c7915pp.f55115c) {
            return new C7915pp(Arrays.copyOf(c7915pp.f55114b, i), c7915pp.f55115c, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
        T t2 = (T) m16727d(t, bArr, 0, bArr.length, w40);
        m16725b(t2);
        return t2;
    }

    @Override // p000.ZZ0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public static <T extends AbstractC3086e> T parsePartialFrom(T t, AbstractC6466dz abstractC6466dz) throws InvalidProtocolBufferException {
        return (T) parsePartialFrom(t, abstractC6466dz, W40.m7826a());
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        T t2 = (T) parsePartialFrom(t, AbstractC6466dz.m28983f(inputStream), W40.m7826a());
        m16725b(t2);
        return t2;
    }

    public static <E> InterfaceC11844ky0 mutableCopy(InterfaceC11844ky0 interfaceC11844ky0) {
        int size = interfaceC11844ky0.size();
        return interfaceC11844ky0.mo2565g(size == 0 ? 10 : size * 2);
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, InputStream inputStream, W40 w40) throws InvalidProtocolBufferException {
        T t2 = (T) parsePartialFrom(t, AbstractC6466dz.m28983f(inputStream), w40);
        m16725b(t2);
        return t2;
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, AbstractC6466dz abstractC6466dz) throws InvalidProtocolBufferException {
        return (T) parseFrom(t, abstractC6466dz, W40.m7826a());
    }

    public static <T extends AbstractC3086e> T parseFrom(T t, AbstractC6466dz abstractC6466dz, W40 w40) throws InvalidProtocolBufferException {
        T t2 = (T) parsePartialFrom(t, abstractC6466dz, w40);
        m16725b(t2);
        return t2;
    }
}
