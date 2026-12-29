.class public final Lqj2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_REFRESH_RESPONSE_FIELD_NUMBER:I = 0x4

.field public static final AD_PLAYER_CONFIG_RESPONSE_FIELD_NUMBER:I = 0x3

.field public static final AD_RESPONSE_FIELD_NUMBER:I = 0x2

.field public static final AD_VIEWER_RESPONSE_FIELD_NUMBER:I = 0x8

.field public static final AUDIENCE_MANAGEMENT_RESPONSE_FIELD_NUMBER:I = 0x6

.field private static final DEFAULT_INSTANCE:Lqj2;

.field public static final INITIALIZATION_RESPONSE_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRIVACY_UPDATE_RESPONSE_FIELD_NUMBER:I = 0x5

.field public static final REWARDED_OFFERS_RESPONSE_FIELD_NUMBER:I = 0x7


# instance fields
.field private valueCase_:I

.field private value_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lqj2;

    invoke-direct {v0}, Lqj2;-><init>()V

    sput-object v0, Lqj2;->DEFAULT_INSTANCE:Lqj2;

    const-class v1, Lqj2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lqj2;->valueCase_:I

    return-void
.end method

.method public static i()Lqj2;
    .locals 1

    sget-object v0, Lqj2;->DEFAULT_INSTANCE:Lqj2;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lqj2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lqj2;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lqj2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lqj2;->PARSER:LWl1;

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
    sget-object p1, Lqj2;->DEFAULT_INSTANCE:Lqj2;

    return-object p1

    :pswitch_2
    new-instance p1, Lpj2;

    sget-object p2, Lqj2;->DEFAULT_INSTANCE:Lqj2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lqj2;

    invoke-direct {p1}, Lqj2;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "value_"

    const-string v1, "valueCase_"

    const-class v2, Liw0;

    const-class v3, Lt5;

    const-class v4, Lj5;

    const-class v5, Lc5;

    const-class v6, Lis1;

    const-class v7, Lwj;

    const-class v8, LSI1;

    const-class v9, LN5;

    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0008\u0001\u0000\u0001\u0008\u0008\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\u0008<\u0000"

    sget-object p3, Lqj2;->DEFAULT_INSTANCE:Lqj2;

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

.method public final e()Lc5;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, Lc5;

    return-object v0

    :cond_0
    invoke-static {}, Lc5;->h()Lc5;

    move-result-object v0

    return-object v0
.end method

.method public final f()Lj5;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, Lj5;

    return-object v0

    :cond_0
    invoke-static {}, Lj5;->i()Lj5;

    move-result-object v0

    return-object v0
.end method

.method public final g()Lt5;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, Lt5;

    return-object v0

    :cond_0
    invoke-static {}, Lt5;->q()Lt5;

    move-result-object v0

    return-object v0
.end method

.method public final h()LN5;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, LN5;

    return-object v0

    :cond_0
    invoke-static {}, LN5;->e()LN5;

    move-result-object v0

    return-object v0
.end method

.method public final j()Liw0;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, Liw0;

    return-object v0

    :cond_0
    invoke-static {}, Liw0;->e()Liw0;

    move-result-object v0

    return-object v0
.end method

.method public final k()Lis1;
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lqj2;->value_:Ljava/lang/Object;

    check-cast v0, Lis1;

    return-object v0

    :cond_0
    invoke-static {}, Lis1;->f()Lis1;

    move-result-object v0

    return-object v0
.end method

.method public final l()Z
    .locals 2

    iget v0, p0, Lqj2;->valueCase_:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
