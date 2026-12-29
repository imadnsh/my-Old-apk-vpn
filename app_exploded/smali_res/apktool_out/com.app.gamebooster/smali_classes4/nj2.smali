.class public final Lnj2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final DATA_LIBRARY_COMMON_ATTRIBUTES_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Lnj2;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PAYLOAD_FIELD_NUMBER:I = 0x2

.field public static final SHARED_DATA_FIELD_NUMBER:I = 0x1


# instance fields
.field private bitField0_:I

.field private dataLibraryCommonAttributes_:Lus;

.field private payload_:Lkj2;

.field private sharedData_:Lmj2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lnj2;

    invoke-direct {v0}, Lnj2;-><init>()V

    sput-object v0, Lnj2;->DEFAULT_INSTANCE:Lnj2;

    const-class v1, Lnj2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lnj2;->dataLibraryCommonAttributes_:Lus;

    return-void
.end method

.method public static e(Lnj2;Lmj2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lnj2;->sharedData_:Lmj2;

    iget p1, p0, Lnj2;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lnj2;->bitField0_:I

    return-void
.end method

.method public static f(Lnj2;Lkj2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lnj2;->payload_:Lkj2;

    iget p1, p0, Lnj2;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lnj2;->bitField0_:I

    return-void
.end method

.method public static g(Lnj2;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lnj2;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lnj2;->bitField0_:I

    iput-object p1, p0, Lnj2;->dataLibraryCommonAttributes_:Lus;

    return-void
.end method

.method public static j()Lij2;
    .locals 1

    sget-object v0, Lnj2;->DEFAULT_INSTANCE:Lnj2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lij2;

    return-object v0
.end method

.method public static k(Lus;)Lnj2;
    .locals 1

    sget-object v0, Lnj2;->DEFAULT_INSTANCE:Lnj2;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lnj2;

    return-object p0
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
    sget-object p1, Lnj2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lnj2;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lnj2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lnj2;->PARSER:LWl1;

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
    sget-object p1, Lnj2;->DEFAULT_INSTANCE:Lnj2;

    return-object p1

    :pswitch_2
    new-instance p1, Lij2;

    sget-object p2, Lnj2;->DEFAULT_INSTANCE:Lnj2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lnj2;

    invoke-direct {p1}, Lnj2;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "sharedData_"

    const-string p3, "payload_"

    const-string v0, "dataLibraryCommonAttributes_"

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u100a\u0002"

    sget-object p3, Lnj2;->DEFAULT_INSTANCE:Lnj2;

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

.method public final h()Lkj2;
    .locals 1

    iget-object v0, p0, Lnj2;->payload_:Lkj2;

    if-nez v0, :cond_0

    invoke-static {}, Lkj2;->q()Lkj2;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final i()Lmj2;
    .locals 1

    iget-object v0, p0, Lnj2;->sharedData_:Lmj2;

    if-nez v0, :cond_0

    invoke-static {}, Lmj2;->l()Lmj2;

    move-result-object v0

    :cond_0
    return-object v0
.end method
