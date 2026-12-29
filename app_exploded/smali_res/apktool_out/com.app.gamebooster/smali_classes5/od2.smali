.class public final Lod2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:Lod2;

.field public static final EVENT_ID_FIELD_NUMBER:I = 0x3

.field public static final JWS_REPRESENTATION_FIELD_NUMBER:I = 0x9

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRODUCT_FIELD_NUMBER:I = 0x5

.field public static final PRODUCT_ID_FIELD_NUMBER:I = 0x2

.field public static final RECEIPT_FIELD_NUMBER:I = 0x7

.field public static final SIGNATURE_FIELD_NUMBER:I = 0xa

.field public static final TIMESTAMP_FIELD_NUMBER:I = 0x1

.field public static final TRANSACTION_FIELD_NUMBER:I = 0x6

.field public static final TRANSACTION_ID_FIELD_NUMBER:I = 0x4

.field public static final TRANSACTION_STATE_FIELD_NUMBER:I = 0x8


# instance fields
.field private bitField0_:I

.field private eventId_:Lus;

.field private jwsRepresentation_:Ljava/lang/String;

.field private productId_:Ljava/lang/String;

.field private product_:Ljava/lang/String;

.field private receipt_:Ljava/lang/String;

.field private signature_:Ljava/lang/String;

.field private timestamp_:Lcom/google/protobuf/j;

.field private transactionId_:Ljava/lang/String;

.field private transactionState_:I

.field private transaction_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lod2;

    invoke-direct {v0}, Lod2;-><init>()V

    sput-object v0, Lod2;->DEFAULT_INSTANCE:Lod2;

    const-class v1, Lod2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lod2;->productId_:Ljava/lang/String;

    sget-object v1, Lus;->b:Lrs;

    iput-object v1, p0, Lod2;->eventId_:Lus;

    iput-object v0, p0, Lod2;->transactionId_:Ljava/lang/String;

    iput-object v0, p0, Lod2;->product_:Ljava/lang/String;

    iput-object v0, p0, Lod2;->transaction_:Ljava/lang/String;

    iput-object v0, p0, Lod2;->receipt_:Ljava/lang/String;

    iput-object v0, p0, Lod2;->jwsRepresentation_:Ljava/lang/String;

    iput-object v0, p0, Lod2;->signature_:Ljava/lang/String;

    return-void
.end method

.method public static e(Lod2;Lcom/google/protobuf/j;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->timestamp_:Lcom/google/protobuf/j;

    iget p1, p0, Lod2;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lod2;->bitField0_:I

    return-void
.end method

.method public static f(Lod2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->product_:Ljava/lang/String;

    return-void
.end method

.method public static g(Lod2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->transaction_:Ljava/lang/String;

    return-void
.end method

.method public static h(Lod2;Lsd2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lsd2;->getNumber()I

    move-result p1

    iput p1, p0, Lod2;->transactionState_:I

    return-void
.end method

.method public static i(Lod2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lod2;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lod2;->bitField0_:I

    iput-object p1, p0, Lod2;->signature_:Ljava/lang/String;

    return-void
.end method

.method public static j(Lod2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->productId_:Ljava/lang/String;

    return-void
.end method

.method public static k(Lod2;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->eventId_:Lus;

    return-void
.end method

.method public static l(Lod2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lod2;->transactionId_:Ljava/lang/String;

    return-void
.end method

.method public static m()Lnd2;
    .locals 1

    sget-object v0, Lod2;->DEFAULT_INSTANCE:Lod2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lnd2;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lod2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lod2;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lod2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lod2;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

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
    sget-object p1, Lod2;->DEFAULT_INSTANCE:Lod2;

    return-object p1

    :pswitch_2
    new-instance p1, Lnd2;

    sget-object p2, Lod2;->DEFAULT_INSTANCE:Lod2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lod2;

    invoke-direct {p1}, Lod2;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "timestamp_"

    const-string v2, "productId_"

    const-string v3, "eventId_"

    const-string v4, "transactionId_"

    const-string v5, "product_"

    const-string v6, "transaction_"

    const-string v7, "receipt_"

    const-string v8, "transactionState_"

    const-string v9, "jwsRepresentation_"

    const-string v10, "signature_"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u0208\u0003\n\u0004\u0208\u0005\u0208\u0006\u0208\u0007\u1208\u0001\u0008\u000c\t\u1208\u0002\n\u1208\u0003"

    sget-object p3, Lod2;->DEFAULT_INSTANCE:Lod2;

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
