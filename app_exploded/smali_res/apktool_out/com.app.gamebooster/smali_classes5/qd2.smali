.class public final Lqd2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final APP_STORE_FIELD_NUMBER:I = 0x3

.field public static final CUSTOM_STORE_FIELD_NUMBER:I = 0x4

.field private static final DEFAULT_INSTANCE:Lqd2;

.field public static final DYNAMIC_DEVICE_INFO_FIELD_NUMBER:I = 0x2

.field public static final GOOGLE_PLAY_BILLING_LIBRARY_VERSION_FIELD_NUMBER:I = 0x8

.field public static final ORIGIN_FIELD_NUMBER:I = 0x6

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final RECEIPT_FIELD_NUMBER:I = 0x9

.field public static final STATIC_DEVICE_INFO_FIELD_NUMBER:I = 0x1

.field public static final STORE_KIT_VERSION_FIELD_NUMBER:I = 0x7

.field public static final TRANSACTION_DATA_FIELD_NUMBER:I = 0x5


# instance fields
.field private appStore_:I

.field private bitField0_:I

.field private customStore_:Ljava/lang/String;

.field private dynamicDeviceInfo_:LBY;

.field private googlePlayBillingLibraryVersion_:Ljava/lang/String;

.field private origin_:I

.field private receipt_:Lus;

.field private staticDeviceInfo_:LA02;

.field private storeKitVersion_:I

.field private transactionData_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lqd2;

    invoke-direct {v0}, Lqd2;-><init>()V

    sput-object v0, Lqd2;->DEFAULT_INSTANCE:Lqd2;

    const-class v1, Lqd2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lqd2;->customStore_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v1

    iput-object v1, p0, Lqd2;->transactionData_:Lky0;

    iput-object v0, p0, Lqd2;->googlePlayBillingLibraryVersion_:Ljava/lang/String;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lqd2;->receipt_:Lus;

    return-void
.end method

.method public static e(Lqd2;LA02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lqd2;->staticDeviceInfo_:LA02;

    iget p1, p0, Lqd2;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lqd2;->bitField0_:I

    return-void
.end method

.method public static f(Lqd2;LBY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lqd2;->dynamicDeviceInfo_:LBY;

    iget p1, p0, Lqd2;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lqd2;->bitField0_:I

    return-void
.end method

.method public static g(Lqd2;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lmd2;->b:Lmd2;

    invoke-virtual {v0}, Lmd2;->getNumber()I

    move-result v0

    iput v0, p0, Lqd2;->appStore_:I

    return-void
.end method

.method public static h(Lqd2;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, Lqd2;->transactionData_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, Lqd2;->transactionData_:Lky0;

    :cond_0
    iget-object p0, p0, Lqd2;->transactionData_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static i(Lqd2;Lrd2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lrd2;->getNumber()I

    move-result p1

    iput p1, p0, Lqd2;->origin_:I

    return-void
.end method

.method public static j(Lqd2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lqd2;->googlePlayBillingLibraryVersion_:Ljava/lang/String;

    return-void
.end method

.method public static l()Lpd2;
    .locals 1

    sget-object v0, Lqd2;->DEFAULT_INSTANCE:Lqd2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lpd2;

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
    sget-object p1, Lqd2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lqd2;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lqd2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lqd2;->PARSER:LWl1;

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
    sget-object p1, Lqd2;->DEFAULT_INSTANCE:Lqd2;

    return-object p1

    :pswitch_2
    new-instance p1, Lpd2;

    sget-object p2, Lqd2;->DEFAULT_INSTANCE:Lqd2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lqd2;

    invoke-direct {p1}, Lqd2;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "staticDeviceInfo_"

    const-string v2, "dynamicDeviceInfo_"

    const-string v3, "appStore_"

    const-string v4, "customStore_"

    const-string v5, "transactionData_"

    const-class v6, Lod2;

    const-string v7, "origin_"

    const-string v8, "storeKitVersion_"

    const-string v9, "googlePlayBillingLibraryVersion_"

    const-string v10, "receipt_"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u000c\u0004\u0208\u0005\u001b\u0006\u000c\u0007\u000c\u0008\u0208\t\u100a\u0002"

    sget-object p3, Lqd2;->DEFAULT_INSTANCE:Lqd2;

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

.method public final k()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lqd2;->transactionData_:Lky0;

    return-object v0
.end method
