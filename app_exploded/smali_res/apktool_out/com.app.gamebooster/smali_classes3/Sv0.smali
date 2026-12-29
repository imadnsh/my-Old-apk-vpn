.class public final LSv0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:LSv0;

.field public static final INITIALIZATION_REQUEST_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SHARED_DATA_FIELD_NUMBER:I = 0x2


# instance fields
.field private bitField0_:I

.field private initializationRequest_:LYv0;

.field private sharedData_:Lmj2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LSv0;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LSv0;->DEFAULT_INSTANCE:LSv0;

    const-class v1, LSv0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(LSv0;LYv0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LSv0;->initializationRequest_:LYv0;

    iget p1, p0, LSv0;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, LSv0;->bitField0_:I

    return-void
.end method

.method public static f(LSv0;Lmj2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LSv0;->sharedData_:Lmj2;

    iget p1, p0, LSv0;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, LSv0;->bitField0_:I

    return-void
.end method

.method public static g()LRv0;
    .locals 1

    sget-object v0, LSv0;->DEFAULT_INSTANCE:LSv0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LRv0;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LSv0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LSv0;

    monitor-enter p2

    :try_start_0
    sget-object p1, LSv0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LSv0;->PARSER:LWl1;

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
    sget-object p1, LSv0;->DEFAULT_INSTANCE:LSv0;

    return-object p1

    :pswitch_2
    new-instance p1, LRv0;

    sget-object p2, LSv0;->DEFAULT_INSTANCE:LSv0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LSv0;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "initializationRequest_"

    const-string p3, "sharedData_"

    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001"

    sget-object p3, LSv0;->DEFAULT_INSTANCE:LSv0;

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
