.class public final Ly5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_REVENUE_DATA_FIELD_NUMBER:I = 0x3

.field public static final AD_REVENUE_ORIGIN_FIELD_NUMBER:I = 0x5

.field private static final DEFAULT_INSTANCE:Ly5;

.field public static final DYNAMIC_DEVICE_INFO_FIELD_NUMBER:I = 0x2

.field public static final MEDIATION_PROVIDER_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final STATIC_DEVICE_INFO_FIELD_NUMBER:I = 0x1


# instance fields
.field private adRevenueData_:Lw5;

.field private adRevenueOrigin_:I

.field private bitField0_:I

.field private dynamicDeviceInfo_:LBY;

.field private mediationProvider_:I

.field private staticDeviceInfo_:LA02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly5;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, Ly5;->DEFAULT_INSTANCE:Ly5;

    const-class v1, Ly5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(Ly5;LA02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly5;->staticDeviceInfo_:LA02;

    iget p1, p0, Ly5;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Ly5;->bitField0_:I

    return-void
.end method

.method public static f(Ly5;LBY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly5;->dynamicDeviceInfo_:LBY;

    iget p1, p0, Ly5;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Ly5;->bitField0_:I

    return-void
.end method

.method public static g(Ly5;Lw5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Ly5;->adRevenueData_:Lw5;

    iget p1, p0, Ly5;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Ly5;->bitField0_:I

    return-void
.end method

.method public static h(Ly5;LUx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LUx;->getNumber()I

    move-result p1

    iput p1, p0, Ly5;->mediationProvider_:I

    return-void
.end method

.method public static i(Ly5;Lz5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lz5;->getNumber()I

    move-result p1

    iput p1, p0, Ly5;->adRevenueOrigin_:I

    return-void
.end method

.method public static j()Lx5;
    .locals 1

    sget-object v0, Ly5;->DEFAULT_INSTANCE:Ly5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lx5;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Ly5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Ly5;

    monitor-enter p2

    :try_start_0
    sget-object p1, Ly5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Ly5;->PARSER:LWl1;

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
    sget-object p1, Ly5;->DEFAULT_INSTANCE:Ly5;

    return-object p1

    :pswitch_2
    new-instance p1, Lx5;

    sget-object p2, Ly5;->DEFAULT_INSTANCE:Ly5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Ly5;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "staticDeviceInfo_"

    const-string v2, "dynamicDeviceInfo_"

    const-string v3, "adRevenueData_"

    const-string v4, "mediationProvider_"

    const-string v5, "adRevenueOrigin_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u000c\u0005\u000c"

    sget-object p3, Ly5;->DEFAULT_INSTANCE:Ly5;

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
