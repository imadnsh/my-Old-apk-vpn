.class public final Lo51;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CONNECT_TIMEOUT_MS_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:Lo51;

.field public static final OVERALL_TIMEOUT_MS_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final READ_TIMEOUT_MS_FIELD_NUMBER:I = 0x2

.field public static final WRITE_TIMEOUT_MS_FIELD_NUMBER:I = 0x3


# instance fields
.field private connectTimeoutMs_:I

.field private overallTimeoutMs_:I

.field private readTimeoutMs_:I

.field private writeTimeoutMs_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lo51;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, Lo51;->DEFAULT_INSTANCE:Lo51;

    const-class v1, Lo51;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(Lo51;I)V
    .locals 0

    iput p1, p0, Lo51;->connectTimeoutMs_:I

    return-void
.end method

.method public static f(Lo51;I)V
    .locals 0

    iput p1, p0, Lo51;->readTimeoutMs_:I

    return-void
.end method

.method public static g(Lo51;I)V
    .locals 0

    iput p1, p0, Lo51;->writeTimeoutMs_:I

    return-void
.end method

.method public static h(Lo51;I)V
    .locals 0

    iput p1, p0, Lo51;->overallTimeoutMs_:I

    return-void
.end method

.method public static j()Lo51;
    .locals 1

    sget-object v0, Lo51;->DEFAULT_INSTANCE:Lo51;

    return-object v0
.end method

.method public static n()Ln51;
    .locals 1

    sget-object v0, Lo51;->DEFAULT_INSTANCE:Lo51;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Ln51;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lo51;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lo51;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lo51;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lo51;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lo51;->DEFAULT_INSTANCE:Lo51;

    return-object p1

    :pswitch_2
    new-instance p1, Ln51;

    sget-object p2, Lo51;->DEFAULT_INSTANCE:Lo51;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lo51;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "connectTimeoutMs_"

    const-string p2, "readTimeoutMs_"

    const-string p3, "writeTimeoutMs_"

    const-string v0, "overallTimeoutMs_"

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004"

    sget-object p3, Lo51;->DEFAULT_INSTANCE:Lo51;

    invoke-static {p3, p2, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    nop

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

.method public final i()I
    .locals 1

    iget v0, p0, Lo51;->connectTimeoutMs_:I

    return v0
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Lo51;->overallTimeoutMs_:I

    return v0
.end method

.method public final l()I
    .locals 1

    iget v0, p0, Lo51;->readTimeoutMs_:I

    return v0
.end method

.method public final m()I
    .locals 1

    iget v0, p0, Lo51;->writeTimeoutMs_:I

    return v0
.end method
