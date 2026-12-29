.class public final Liw0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final COUNT_OF_LAST_SHOWN_CAMPAIGNS_FIELD_NUMBER:I = 0x5

.field private static final DEFAULT_INSTANCE:Liw0;

.field public static final ERROR_FIELD_NUMBER:I = 0x3

.field public static final MODULES_FIELD_NUMBER:I = 0x9

.field public static final NATIVE_CONFIGURATION_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final REQUEST_URL_OVERRIDES_FIELD_NUMBER:I = 0x8

.field public static final SCAR_ELIGIBLE_FORMATS_FIELD_NUMBER:I = 0x7

.field public static final SCAR_PLACEMENTS_FIELD_NUMBER:I = 0x6

.field public static final TRIGGER_INITIALIZATION_COMPLETED_REQUEST_FIELD_NUMBER:I = 0x4

.field public static final UNIVERSAL_REQUEST_URL_FIELD_NUMBER:I = 0x2

.field private static final scarEligibleFormats_converter_:Lgy0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lgy0;"
        }
    .end annotation
.end field


# instance fields
.field private bitField0_:I

.field private countOfLastShownCampaigns_:I

.field private error_:LL10;

.field private modules_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private nativeConfiguration_:Lg51;

.field private requestUrlOverrides_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private scarEligibleFormatsMemoizedSerializedSize:I

.field private scarEligibleFormats_:Lfy0;

.field private scarPlacements_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private triggerInitializationCompletedRequest_:Z

.field private universalRequestUrl_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LwN;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, LwN;-><init>(I)V

    sput-object v0, Liw0;->scarEligibleFormats_converter_:Lgy0;

    new-instance v0, Liw0;

    invoke-direct {v0}, Liw0;-><init>()V

    sput-object v0, Liw0;->DEFAULT_INSTANCE:Liw0;

    const-class v1, Liw0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, Liw0;->scarPlacements_:LQV0;

    const-string v0, ""

    iput-object v0, p0, Liw0;->universalRequestUrl_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, Liw0;->scarEligibleFormats_:Lfy0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Liw0;->requestUrlOverrides_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Liw0;->modules_:Lky0;

    return-void
.end method

.method public static e()Liw0;
    .locals 1

    sget-object v0, Liw0;->DEFAULT_INSTANCE:Liw0;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Liw0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class v1, Liw0;

    monitor-enter v1

    :try_start_0
    sget-object p1, Liw0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Liw0;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object p1

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Liw0;->DEFAULT_INSTANCE:Liw0;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object v0, Liw0;->DEFAULT_INSTANCE:Liw0;

    invoke-direct {p1, v0}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Liw0;

    invoke-direct {p1}, Liw0;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "nativeConfiguration_"

    const-string v2, "universalRequestUrl_"

    const-string v3, "error_"

    const-string v4, "triggerInitializationCompletedRequest_"

    const-string v5, "countOfLastShownCampaigns_"

    const-string v6, "scarPlacements_"

    sget-object v7, Lhw0;->a:LKV0;

    const-string v8, "scarEligibleFormats_"

    const-string v9, "requestUrlOverrides_"

    const-class v10, Llw0;

    const-string v11, "modules_"

    const-class v12, LA11;

    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "\u0000\t\u0000\u0001\u0001\t\t\u0001\u0003\u0000\u0001\u1009\u0000\u0002\u1208\u0001\u0003\u1009\u0002\u0004\u0007\u0005\u0004\u00062\u0007,\u0008\u001b\t\u001b"

    sget-object v1, Liw0;->DEFAULT_INSTANCE:Liw0;

    invoke-static {v1, v0, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final f()LL10;
    .locals 1

    iget-object v0, p0, Liw0;->error_:LL10;

    if-nez v0, :cond_0

    invoke-static {}, LL10;->f()LL10;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final g()Lky0;
    .locals 1

    iget-object v0, p0, Liw0;->modules_:Lky0;

    return-object v0
.end method

.method public final h()Lg51;
    .locals 1

    iget-object v0, p0, Liw0;->nativeConfiguration_:Lg51;

    if-nez v0, :cond_0

    invoke-static {}, Lg51;->u()Lg51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final i()Lky0;
    .locals 1

    iget-object v0, p0, Liw0;->requestUrlOverrides_:Lky0;

    return-object v0
.end method

.method public final j()Z
    .locals 1

    iget-boolean v0, p0, Liw0;->triggerInitializationCompletedRequest_:Z

    return v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Liw0;->universalRequestUrl_:Ljava/lang/String;

    return-object v0
.end method

.method public final l()Z
    .locals 1

    iget v0, p0, Liw0;->bitField0_:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final m()Z
    .locals 1

    iget v0, p0, Liw0;->bitField0_:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
