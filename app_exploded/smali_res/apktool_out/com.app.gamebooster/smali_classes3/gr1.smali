.class public final Lgr1;
.super Landroidx/datastore/preferences/protobuf/e;
.source "SourceFile"


# static fields
.field private static final DEFAULT_INSTANCE:Lgr1;

.field private static volatile PARSER:LYl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYl1;"
        }
    .end annotation
.end field

.field public static final PREFERENCES_FIELD_NUMBER:I = 0x1


# instance fields
.field private preferences_:LRV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRV0;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lgr1;

    invoke-direct {v0}, Lgr1;-><init>()V

    sput-object v0, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    const-class v1, Lgr1;

    invoke-static {v1, v0}, Landroidx/datastore/preferences/protobuf/e;->j(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/datastore/preferences/protobuf/e;-><init>()V

    sget-object v0, LRV0;->b:LRV0;

    iput-object v0, p0, Lgr1;->preferences_:LRV0;

    return-void
.end method

.method public static l(Lgr1;)LRV0;
    .locals 2

    iget-object v0, p0, Lgr1;->preferences_:LRV0;

    iget-boolean v1, v0, LRV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LRV0;->b()LRV0;

    move-result-object v0

    iput-object v0, p0, Lgr1;->preferences_:LRV0;

    :cond_0
    iget-object p0, p0, Lgr1;->preferences_:LRV0;

    return-object p0
.end method

.method public static n()Ler1;
    .locals 2

    sget-object v0, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Lgr1;->c(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJf0;

    check-cast v0, Ler1;

    return-object v0
.end method

.method public static o(Ljava/io/InputStream;)Lgr1;
    .locals 4

    sget-object v0, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    if-nez p0, :cond_0

    sget-object p0, Lpy0;->b:[B

    array-length v1, p0

    new-instance v2, Landroidx/datastore/preferences/protobuf/b;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3, v1, v3}, Landroidx/datastore/preferences/protobuf/b;-><init>([BIIZ)V

    :try_start_0
    invoke-virtual {v2, v1}, Landroidx/datastore/preferences/protobuf/b;->e(I)I
    :try_end_0
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    new-instance v2, Landroidx/datastore/preferences/protobuf/c;

    invoke-direct {v2, p0}, Landroidx/datastore/preferences/protobuf/c;-><init>(Ljava/io/InputStream;)V

    :goto_0
    invoke-static {}, LY40;->a()LY40;

    move-result-object p0

    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/e;->i()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    :try_start_1
    sget-object v1, LZu1;->c:LZu1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v1, v3}, LZu1;->a(Ljava/lang/Class;)LpM1;

    move-result-object v1

    iget-object v3, v2, Lcz;->b:Ljava/lang/Object;

    check-cast v3, Landroidx/datastore/preferences/protobuf/d;

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    new-instance v3, Landroidx/datastore/preferences/protobuf/d;

    invoke-direct {v3, v2}, Landroidx/datastore/preferences/protobuf/d;-><init>(Lcz;)V

    :goto_1
    invoke-interface {v1, v0, v3, p0}, LpM1;->e(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/d;LY40;)V

    invoke-interface {v1, v0}, LpM1;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Landroidx/datastore/preferences/protobuf/UninitializedMessageException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 p0, 0x1

    invoke-static {v0, p0}, Landroidx/datastore/preferences/protobuf/e;->f(Landroidx/datastore/preferences/protobuf/e;Z)Z

    move-result p0

    if-eqz p0, :cond_2

    check-cast v0, Lgr1;

    return-object v0

    :cond_2
    new-instance p0, Landroidx/datastore/preferences/protobuf/UninitializedMessageException;

    invoke-direct {p0}, Landroidx/datastore/preferences/protobuf/UninitializedMessageException;-><init>()V

    new-instance v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    throw p0

    :cond_3
    throw p0

    :catch_2
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    check-cast p0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    throw p0

    :cond_4
    new-instance v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :catch_3
    move-exception p0

    new-instance v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_4
    move-exception p0

    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;->a:Z

    if-eqz v0, :cond_5

    new-instance v0, Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, v0

    :cond_5
    throw p0
.end method


# virtual methods
.method public final c(I)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lgr1;->PARSER:LYl1;

    if-nez p1, :cond_1

    const-class v0, Lgr1;

    monitor-enter v0

    :try_start_0
    sget-object p1, Lgr1;->PARSER:LYl1;

    if-nez p1, :cond_0

    new-instance p1, LMf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lgr1;->PARSER:LYl1;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-object p1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    return-object p1

    :pswitch_2
    new-instance p1, Ler1;

    sget-object v0, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    invoke-direct {p1, v0}, LJf0;-><init>(Landroidx/datastore/preferences/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lgr1;

    invoke-direct {p1}, Lgr1;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "preferences_"

    sget-object v0, Lfr1;->a:LLV0;

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012"

    sget-object v1, Lgr1;->DEFAULT_INSTANCE:Lgr1;

    new-instance v2, Lky1;

    invoke-direct {v2, v1, v0, p1}, Lky1;-><init>(Landroidx/datastore/preferences/protobuf/e;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final m()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lgr1;->preferences_:LRV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
