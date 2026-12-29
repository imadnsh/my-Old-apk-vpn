.class public final LA7;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final APPSET_ID_FIELD_NUMBER:I = 0x4

.field private static final DEFAULT_INSTANCE:LA7;

.field public static final FID_FIELD_NUMBER:I = 0x3

.field public static final IDFA_FIELD_NUMBER:I = 0x1

.field public static final IDFV_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private appsetId_:Z

.field private fid_:Z

.field private idfa_:Z

.field private idfv_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LA7;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LA7;->DEFAULT_INSTANCE:LA7;

    const-class v1, LA7;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(LA7;Z)V
    .locals 0

    iput-boolean p1, p0, LA7;->idfa_:Z

    return-void
.end method

.method public static f(LA7;Z)V
    .locals 0

    iput-boolean p1, p0, LA7;->idfv_:Z

    return-void
.end method

.method public static g(LA7;Z)V
    .locals 0

    iput-boolean p1, p0, LA7;->appsetId_:Z

    return-void
.end method

.method public static i()LA7;
    .locals 1

    sget-object v0, LA7;->DEFAULT_INSTANCE:LA7;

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
    sget-object p1, LA7;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LA7;

    monitor-enter p2

    :try_start_0
    sget-object p1, LA7;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LA7;->PARSER:LWl1;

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
    sget-object p1, LA7;->DEFAULT_INSTANCE:LA7;

    return-object p1

    :pswitch_2
    new-instance p1, Lz7;

    sget-object p2, LA7;->DEFAULT_INSTANCE:LA7;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LA7;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "idfa_"

    const-string p2, "idfv_"

    const-string p3, "fid_"

    const-string v0, "appsetId_"

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007"

    sget-object p3, LA7;->DEFAULT_INSTANCE:LA7;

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

.method public final h()Z
    .locals 1

    iget-boolean v0, p0, LA7;->appsetId_:Z

    return v0
.end method

.method public final j()Z
    .locals 1

    iget-boolean v0, p0, LA7;->fid_:Z

    return v0
.end method

.method public final k()Z
    .locals 1

    iget-boolean v0, p0, LA7;->idfa_:Z

    return v0
.end method

.method public final l()Z
    .locals 1

    iget-boolean v0, p0, LA7;->idfv_:Z

    return v0
.end method
