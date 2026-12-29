.class public abstract Lcom/google/protobuf/e;
.super LE1;
.source "SourceFile"


# static fields
.field private static final MEMOIZED_SERIALIZED_SIZE_MASK:I = 0x7fffffff

.field private static final MUTABLE_FLAG_MASK:I = -0x80000000

.field static final UNINITIALIZED_HASH_CODE:I = 0x0

.field static final UNINITIALIZED_SERIALIZED_SIZE:I = 0x7fffffff

.field private static defaultInstanceMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Lcom/google/protobuf/e;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private memoizedSerializedSize:I

.field protected unknownFields:Lcom/google/protobuf/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lcom/google/protobuf/e;->defaultInstanceMap:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LE1;->memoizedHashCode:I

    const/4 v0, -0x1

    iput v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    sget-object v0, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    iput-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    return-void
.end method

.method public static access$000(LP40;)LSf0;
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p0, LSf0;

    return-object p0
.end method

.method public static synthetic access$200(Lcom/google/protobuf/e;[BIILW40;)Lcom/google/protobuf/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    invoke-static {p0, p1, p2, p3, p4}, Lcom/google/protobuf/e;->d(Lcom/google/protobuf/e;[BIILW40;)Lcom/google/protobuf/e;

    move-result-object p0

    return-object p0
.end method

.method public static b(Lcom/google/protobuf/e;)V
    .locals 1

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/google/protobuf/e;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LE1;->newUninitializedMessageException()Lcom/google/protobuf/UninitializedMessageException;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public static c(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;
    .locals 3

    :try_start_0
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-static {v0, p1}, Ldz;->s(ILjava/io/InputStream;)I

    move-result v0
    :try_end_0
    .catch Lcom/google/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v1, LB1;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v0, v2}, LB1;-><init>(Ljava/io/InputStream;II)V

    invoke-static {v1}, Ldz;->f(Ljava/io/InputStream;)Ldz;

    move-result-object p1

    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Ldz;->a(I)V

    return-object p0

    :catch_0
    move-exception p0

    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :catch_1
    move-exception p0

    iget-boolean p1, p0, Lcom/google/protobuf/InvalidProtocolBufferException;->a:Z

    if-eqz p1, :cond_1

    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, p1

    :cond_1
    throw p0
.end method

.method public static d(Lcom/google/protobuf/e;[BIILW40;)Lcom/google/protobuf/e;
    .locals 6

    invoke-virtual {p0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object v1

    :try_start_0
    sget-object p0, LYu1;->c:LYu1;

    invoke-virtual {p0, v1}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v0

    add-int v4, p2, p3

    new-instance v5, LQh;

    invoke-direct {v5, p4}, LQh;-><init>(LW40;)V

    move-object v2, p1

    move v3, p2

    invoke-interface/range {v0 .. v5}, LoM1;->j(Ljava/lang/Object;[BIILQh;)V

    invoke-interface {v0, v1}, LoM1;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/google/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lcom/google/protobuf/UninitializedMessageException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0

    :catch_1
    move-exception v0

    move-object p0, v0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    instance-of p1, p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/InvalidProtocolBufferException;

    throw p0

    :cond_0
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :catch_2
    move-exception v0

    move-object p0, v0

    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catch_3
    move-exception v0

    move-object p0, v0

    iget-boolean p1, p0, Lcom/google/protobuf/InvalidProtocolBufferException;->a:Z

    if-eqz p1, :cond_1

    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, p1

    :cond_1
    throw p0
.end method

.method public static emptyBooleanList()LXx0;
    .locals 1

    sget-object v0, Lpp;->d:Lpp;

    return-object v0
.end method

.method public static emptyDoubleList()LYx0;
    .locals 1

    sget-object v0, LsV;->d:LsV;

    return-object v0
.end method

.method public static emptyFloatList()Ley0;
    .locals 1

    sget-object v0, Lo90;->d:Lo90;

    return-object v0
.end method

.method public static emptyIntList()Lfy0;
    .locals 1

    sget-object v0, Lpx0;->d:Lpx0;

    return-object v0
.end method

.method public static emptyLongList()Liy0;
    .locals 1

    sget-object v0, LwT0;->d:LwT0;

    return-object v0
.end method

.method public static emptyProtobufList()Lky0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">()",
            "Lky0;"
        }
    .end annotation

    sget-object v0, Lbv1;->d:Lbv1;

    return-object v0
.end method

.method public static getDefaultInstance(Ljava/lang/Class;)Lcom/google/protobuf/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    sget-object v0, Lcom/google/protobuf/e;->defaultInstanceMap:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/e;

    if-nez v0, :cond_0

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    sget-object v0, Lcom/google/protobuf/e;->defaultInstanceMap:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/e;

    goto :goto_0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Class initialization cannot fail."

    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    :goto_0
    if-nez v0, :cond_2

    invoke-static {p0}, Lek2;->b(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->getDefaultInstanceForType()Lcom/google/protobuf/e;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v1, Lcom/google/protobuf/e;->defaultInstanceMap:Ljava/util/Map;

    invoke-interface {v1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0

    :cond_2
    return-object v0
.end method

.method public static varargs getMethodOrDie(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 3

    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p2

    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Generated message class \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\" missing method \""

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\"."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static varargs invokeOrDie(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of p1, p0, Ljava/lang/RuntimeException;

    if-nez p1, :cond_1

    instance-of p1, p0, Ljava/lang/Error;

    if-eqz p1, :cond_0

    check-cast p0, Ljava/lang/Error;

    throw p0

    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Unexpected exception thrown by generated accessor method."

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_1
    check-cast p0, Ljava/lang/RuntimeException;

    throw p0

    :catch_1
    move-exception p0

    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Couldn\'t use Java reflection to implement protocol message reflection."

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static final isInitialized(Lcom/google/protobuf/e;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;Z)Z"
        }
    .end annotation

    .line 2
    sget-object v0, LTf0;->a:LTf0;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Byte;

    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    if-nez v0, :cond_1

    const/4 p0, 0x0

    return p0

    .line 4
    :cond_1
    sget-object v0, LYu1;->c:LYu1;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, LoM1;->d(Ljava/lang/Object;)Z

    move-result v0

    if-eqz p1, :cond_3

    if-eqz v0, :cond_2

    move-object p1, p0

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    .line 8
    :goto_0
    sget-object v1, LTf0;->b:LTf0;

    invoke-virtual {p0, v1, p1}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return v0
.end method

.method public static mutableCopy(LXx0;)LXx0;
    .locals 3

    .line 21
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 22
    :goto_0
    check-cast p0, Lpp;

    .line 23
    iget v1, p0, Lpp;->c:I

    if-lt v0, v1, :cond_1

    .line 24
    new-instance v1, Lpp;

    iget-object v2, p0, Lpp;->b:[Z

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object v0

    iget p0, p0, Lpp;->c:I

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, Lpp;-><init>([ZIZ)V

    return-object v1

    .line 25
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static mutableCopy(LYx0;)LYx0;
    .locals 3

    .line 16
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 17
    :goto_0
    check-cast p0, LsV;

    .line 18
    iget v1, p0, LsV;->c:I

    if-lt v0, v1, :cond_1

    .line 19
    new-instance v1, LsV;

    iget-object v2, p0, LsV;->b:[D

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([DI)[D

    move-result-object v0

    iget p0, p0, LsV;->c:I

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, LsV;-><init>([DIZ)V

    return-object v1

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static mutableCopy(Ley0;)Ley0;
    .locals 3

    .line 11
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 12
    :goto_0
    check-cast p0, Lo90;

    .line 13
    iget v1, p0, Lo90;->c:I

    if-lt v0, v1, :cond_1

    .line 14
    new-instance v1, Lo90;

    iget-object v2, p0, Lo90;->b:[F

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([FI)[F

    move-result-object v0

    iget p0, p0, Lo90;->c:I

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, Lo90;-><init>([FIZ)V

    return-object v1

    .line 15
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static mutableCopy(Lfy0;)Lfy0;
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 2
    :goto_0
    check-cast p0, Lpx0;

    .line 3
    iget v1, p0, Lpx0;->c:I

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v1, Lpx0;

    iget-object v2, p0, Lpx0;->b:[I

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    iget p0, p0, Lpx0;->c:I

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, Lpx0;-><init>([IIZ)V

    return-object v1

    .line 5
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static mutableCopy(Liy0;)Liy0;
    .locals 3

    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 7
    :goto_0
    check-cast p0, LwT0;

    .line 8
    iget v1, p0, LwT0;->c:I

    if-lt v0, v1, :cond_1

    .line 9
    new-instance v1, LwT0;

    iget-object v2, p0, LwT0;->b:[J

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v0

    iget p0, p0, LwT0;->c:I

    const/4 v2, 0x1

    invoke-direct {v1, v0, p0, v2}, LwT0;-><init>([JIZ)V

    return-object v1

    .line 10
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static mutableCopy(Lky0;)Lky0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lky0;",
            ")",
            "Lky0;"
        }
    .end annotation

    .line 26
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x2

    .line 27
    :goto_0
    invoke-interface {p0, v0}, Lky0;->g(I)Lky0;

    move-result-object p0

    return-object p0
.end method

.method public static newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljy1;

    invoke-direct {v0, p0, p1, p2}, Ljy1;-><init>(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public static newRepeatedGeneratedExtension(LZZ0;LZZ0;Lcy0;ILAu2;ZLjava/lang/Class;)LSf0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ContainingType::",
            "LZZ0;",
            "Type:",
            "Ljava/lang/Object;",
            ">(TContainingType;",
            "LZZ0;",
            "Lcy0;",
            "I",
            "LAu2;",
            "Z",
            "Ljava/lang/Class;",
            ")",
            "LSf0;"
        }
    .end annotation

    sget-object p6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    new-instance v0, LSf0;

    new-instance v1, LQf0;

    const/4 v5, 0x1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v6, p5

    invoke-direct/range {v1 .. v6}, LQf0;-><init>(Lcy0;ILAu2;ZZ)V

    invoke-direct {v0, p0, p6, p1, v1}, LSf0;-><init>(LZZ0;Ljava/lang/Object;LZZ0;LQf0;)V

    return-object v0
.end method

.method public static newSingularGeneratedExtension(LZZ0;Ljava/lang/Object;LZZ0;Lcy0;ILAu2;Ljava/lang/Class;)LSf0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ContainingType::",
            "LZZ0;",
            "Type:",
            "Ljava/lang/Object;",
            ">(TContainingType;TType;",
            "LZZ0;",
            "Lcy0;",
            "I",
            "LAu2;",
            "Ljava/lang/Class;",
            ")",
            "LSf0;"
        }
    .end annotation

    new-instance p6, LSf0;

    new-instance v0, LQf0;

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p3

    move v2, p4

    move-object v3, p5

    invoke-direct/range {v0 .. v5}, LQf0;-><init>(Lcy0;ILAu2;ZZ)V

    invoke-direct {p6, p0, p1, p2, v0}, LSf0;-><init>(LZZ0;Ljava/lang/Object;LZZ0;LQf0;)V

    return-object p6
.end method

.method public static parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/io/InputStream;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 1
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->c(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 3
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/io/InputStream;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 4
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->c(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ldz;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ldz;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 31
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ldz;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 32
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/io/InputStream;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 25
    invoke-static {p1}, Ldz;->f(Ljava/io/InputStream;)Ldz;

    move-result-object p1

    .line 26
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    .line 27
    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 28
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/io/InputStream;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 29
    invoke-static {p1}, Ldz;->f(Ljava/io/InputStream;)Ldz;

    move-result-object p1

    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 30
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/nio/ByteBuffer;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 12
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;LW40;)Lcom/google/protobuf/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ljava/nio/ByteBuffer;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->hasArray()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v2

    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v3

    add-int/2addr v3, v2

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p1

    .line 3
    invoke-static {v0, v3, p1, v1}, Ldz;->g([BIIZ)Lcom/google/protobuf/a;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->isDirect()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    sget-boolean v0, Lek2;->d:Z

    if-eqz v0, :cond_1

    .line 6
    new-instance v0, Lcom/google/protobuf/c;

    invoke-direct {v0, p1, v1}, Lcom/google/protobuf/c;-><init>(Ljava/nio/ByteBuffer;Z)V

    move-object p1, v0

    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    new-array v1, v0, [B

    .line 8
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    const/4 p1, 0x0

    const/4 v2, 0x1

    .line 9
    invoke-static {v1, p1, v0, v2}, Ldz;->g([BIIZ)Lcom/google/protobuf/a;

    move-result-object p1

    .line 10
    :goto_0
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Lus;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 13
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 14
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;Lus;LW40;)Lcom/google/protobuf/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Lus;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 15
    invoke-virtual {p1}, Lus;->n()Ldz;

    move-result-object p1

    .line 16
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    const/4 p2, 0x0

    .line 17
    invoke-virtual {p1, p2}, Ldz;->a(I)V

    .line 18
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;[B)Lcom/google/protobuf/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;[B)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 19
    array-length v0, p1

    .line 20
    invoke-static {}, LW40;->a()LW40;

    move-result-object v1

    const/4 v2, 0x0

    .line 21
    invoke-static {p0, p1, v2, v0, v1}, Lcom/google/protobuf/e;->d(Lcom/google/protobuf/e;[BIILW40;)Lcom/google/protobuf/e;

    move-result-object p0

    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/e;[BLW40;)Lcom/google/protobuf/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;[B",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 22
    array-length v1, p1

    .line 23
    invoke-static {p0, p1, v0, v1, p2}, Lcom/google/protobuf/e;->d(Lcom/google/protobuf/e;[BIILW40;)Lcom/google/protobuf/e;

    move-result-object p0

    .line 24
    invoke-static {p0}, Lcom/google/protobuf/e;->b(Lcom/google/protobuf/e;)V

    return-object p0
.end method

.method public static parsePartialFrom(Lcom/google/protobuf/e;Ldz;)Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ldz;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 23
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/google/protobuf/e;->parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    return-object p0
.end method

.method public static parsePartialFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(TT;",
            "Ldz;",
            "LW40;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object p0

    .line 2
    :try_start_0
    sget-object v0, LYu1;->c:LYu1;

    .line 3
    invoke-virtual {v0, p0}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v0

    .line 4
    iget-object v1, p1, Ldz;->b:Lcom/google/protobuf/d;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance v1, Lcom/google/protobuf/d;

    invoke-direct {v1, p1}, Lcom/google/protobuf/d;-><init>(Ldz;)V

    .line 6
    :goto_0
    invoke-interface {v0, p0, v1, p2}, LoM1;->f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V

    .line 7
    invoke-interface {v0, p0}, LoM1;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/google/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lcom/google/protobuf/UninitializedMessageException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    instance-of p1, p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    if-eqz p1, :cond_1

    .line 9
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/InvalidProtocolBufferException;

    throw p0

    .line 10
    :cond_1
    throw p0

    :catch_1
    move-exception p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    instance-of p1, p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    if-eqz p1, :cond_2

    .line 12
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/InvalidProtocolBufferException;

    throw p0

    .line 13
    :cond_2
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    throw p1

    :catch_2
    move-exception p0

    .line 16
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    .line 17
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1

    :catch_3
    move-exception p0

    .line 19
    iget-boolean p1, p0, Lcom/google/protobuf/InvalidProtocolBufferException;->a:Z

    if-eqz p1, :cond_3

    .line 20
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, p1

    .line 22
    :cond_3
    throw p0
.end method

.method public static registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/google/protobuf/e;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;TT;)V"
        }
    .end annotation

    invoke-virtual {p1}, Lcom/google/protobuf/e;->markImmutable()V

    sget-object v0, Lcom/google/protobuf/e;->defaultInstanceMap:Ljava/util/Map;

    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public buildMessageInfo()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    sget-object v0, LTf0;->c:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public clearMemoizedHashCode()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LE1;->memoizedHashCode:I

    return-void
.end method

.method public clearMemoizedSerializedSize()V
    .locals 1

    const v0, 0x7fffffff

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->setMemoizedSerializedSize(I)V

    return-void
.end method

.method public computeHashCode()I
    .locals 2

    sget-object v0, LYu1;->c:LYu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v0

    invoke-interface {v0, p0}, LoM1;->g(Lcom/google/protobuf/e;)I

    move-result v0

    return v0
.end method

.method public final createBuilder()LHf0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<MessageType:",
            "Lcom/google/protobuf/e;",
            "BuilderType:",
            "LHf0;",
            ">()TBuilderType;"
        }
    .end annotation

    .line 1
    sget-object v0, LTf0;->e:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHf0;

    return-object v0
.end method

.method public final createBuilder(Lcom/google/protobuf/e;)LHf0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<MessageType:",
            "Lcom/google/protobuf/e;",
            "BuilderType:",
            "LHf0;",
            ">(TMessageType;)TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    invoke-virtual {v0, p1}, LHf0;->mergeFrom(Lcom/google/protobuf/e;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public dynamicMethod(LTf0;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public dynamicMethod(LTf0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public abstract dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_2

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_2
    sget-object v0, LYu1;->c:LYu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v0

    check-cast p1, Lcom/google/protobuf/e;

    invoke-interface {v0, p0, p1}, LoM1;->i(Lcom/google/protobuf/e;Lcom/google/protobuf/e;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic getDefaultInstanceForType()LZZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->getDefaultInstanceForType()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/e;"
        }
    .end annotation

    .line 2
    sget-object v0, LTf0;->f:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/e;

    return-object v0
.end method

.method public getMemoizedHashCode()I
    .locals 1

    iget v0, p0, LE1;->memoizedHashCode:I

    return v0
.end method

.method public getMemoizedSerializedSize()I
    .locals 2

    iget v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    const v1, 0x7fffffff

    and-int/2addr v0, v1

    return v0
.end method

.method public final getParserForType()LWl1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LWl1;"
        }
    .end annotation

    sget-object v0, LTf0;->g:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWl1;

    return-object v0
.end method

.method public getSerializedSize()I
    .locals 1

    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->getSerializedSize(LoM1;)I

    move-result v0

    return v0
.end method

.method public getSerializedSize(LoM1;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-eqz v0, :cond_2

    if-nez p1, :cond_0

    .line 2
    sget-object p1, LYu1;->c:LYu1;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1, v0}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object p1

    .line 5
    invoke-interface {p1, p0}, LoM1;->h(Lcom/google/protobuf/e;)I

    move-result p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1, p0}, LoM1;->h(Lcom/google/protobuf/e;)I

    move-result p1

    :goto_0
    if-ltz p1, :cond_1

    return p1

    .line 7
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "serialized size must be non-negative, was "

    .line 8
    invoke-static {p1, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 10
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/e;->getMemoizedSerializedSize()I

    move-result v0

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_3

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/e;->getMemoizedSerializedSize()I

    move-result p1

    return p1

    :cond_3
    if-nez p1, :cond_4

    .line 12
    sget-object p1, LYu1;->c:LYu1;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1, v0}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object p1

    .line 15
    invoke-interface {p1, p0}, LoM1;->h(Lcom/google/protobuf/e;)I

    move-result p1

    goto :goto_1

    .line 16
    :cond_4
    invoke-interface {p1, p0}, LoM1;->h(Lcom/google/protobuf/e;)I

    move-result p1

    .line 17
    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/e;->setMemoizedSerializedSize(I)V

    return p1
.end method

.method public hashCode()I
    .locals 1

    invoke-virtual {p0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/protobuf/e;->computeHashCode()I

    move-result v0

    return v0

    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/e;->hashCodeIsNotMemoized()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/protobuf/e;->computeHashCode()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->setMemoizedHashCode(I)V

    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->getMemoizedHashCode()I

    move-result v0

    return v0
.end method

.method public hashCodeIsNotMemoized()Z
    .locals 1

    invoke-virtual {p0}, Lcom/google/protobuf/e;->getMemoizedHashCode()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isInitialized()Z
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, v0}, Lcom/google/protobuf/e;->isInitialized(Lcom/google/protobuf/e;Z)Z

    move-result v0

    return v0
.end method

.method public isMutable()Z
    .locals 2

    iget v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    const/high16 v1, -0x80000000

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public makeImmutable()V
    .locals 2

    sget-object v0, LYu1;->c:LYu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v0

    invoke-interface {v0, p0}, LoM1;->c(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/google/protobuf/e;->markImmutable()V

    return-void
.end method

.method public markImmutable()V
    .locals 2

    iget v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    const v1, 0x7fffffff

    and-int/2addr v0, v1

    iput v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    return-void
.end method

.method public mergeLengthDelimitedField(ILus;)V
    .locals 2

    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object v1, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne v0, v1, :cond_0

    new-instance v0, Lcom/google/protobuf/l;

    invoke-direct {v0}, Lcom/google/protobuf/l;-><init>()V

    iput-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v0}, Lcom/google/protobuf/l;->a()V

    if-eqz p1, :cond_1

    shl-int/lit8 p1, p1, 0x3

    or-int/lit8 p1, p1, 0x2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/l;->f(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Zero is not a valid field number."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/l;)V
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-static {v0, p1}, Lcom/google/protobuf/l;->e(Lcom/google/protobuf/l;Lcom/google/protobuf/l;)Lcom/google/protobuf/l;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    return-void
.end method

.method public mergeVarintField(II)V
    .locals 3

    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object v1, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne v0, v1, :cond_0

    new-instance v0, Lcom/google/protobuf/l;

    invoke-direct {v0}, Lcom/google/protobuf/l;-><init>()V

    iput-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v0}, Lcom/google/protobuf/l;->a()V

    if-eqz p1, :cond_1

    shl-int/lit8 p1, p1, 0x3

    int-to-long v1, p2

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/l;->f(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Zero is not a valid field number."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final newBuilderForType()LHf0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LHf0;"
        }
    .end annotation

    .line 2
    sget-object v0, LTf0;->e:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHf0;

    return-object v0
.end method

.method public bridge synthetic newBuilderForType()LYZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->newBuilderForType()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public newMutableInstance()Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/e;"
        }
    .end annotation

    sget-object v0, LTf0;->d:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/e;

    return-object v0
.end method

.method public parseUnknownField(ILdz;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    and-int/lit8 v0, p1, 0x7

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object v1, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne v0, v1, :cond_1

    new-instance v0, Lcom/google/protobuf/l;

    invoke-direct {v0}, Lcom/google/protobuf/l;-><init>()V

    iput-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/l;->d(ILdz;)Z

    move-result p1

    return p1
.end method

.method public setMemoizedHashCode(I)V
    .locals 0

    iput p1, p0, LE1;->memoizedHashCode:I

    return-void
.end method

.method public setMemoizedSerializedSize(I)V
    .locals 2

    if-ltz p1, :cond_0

    iget v0, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    const/high16 v1, -0x80000000

    and-int/2addr v0, v1

    const v1, 0x7fffffff

    and-int/2addr p1, v1

    or-int/2addr p1, v0

    iput p1, p0, Lcom/google/protobuf/e;->memoizedSerializedSize:I

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "serialized size must be non-negative, was "

    invoke-static {p1, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final toBuilder()LHf0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LHf0;"
        }
    .end annotation

    .line 2
    sget-object v0, LTf0;->e:LTf0;

    invoke-virtual {p0, v0}, Lcom/google/protobuf/e;->dynamicMethod(LTf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHf0;

    .line 3
    invoke-virtual {v0, p0}, LHf0;->mergeFrom(Lcom/google/protobuf/e;)LHf0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic toBuilder()LYZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/google/protobuf/f;->a:[C

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "# "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v0, 0x0

    invoke-static {p0, v1, v0}, Lcom/google/protobuf/f;->c(Lcom/google/protobuf/e;Ljava/lang/StringBuilder;I)V

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public writeTo(Ljz;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    sget-object v0, LYu1;->c:LYu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v0

    iget-object v1, p1, Ljz;->i:LQ71;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, LQ71;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-string v2, "output"

    invoke-static {p1, v2}, Lny0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v1, LQ71;->a:Ljava/lang/Object;

    iput-object v1, p1, Ljz;->i:LQ71;

    :goto_0
    invoke-interface {v0, p0, v1}, LoM1;->e(Ljava/lang/Object;LQ71;)V

    return-void
.end method
