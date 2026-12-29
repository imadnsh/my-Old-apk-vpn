.class public final LJz0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LJz0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LJz0;

    invoke-direct {v0}, LJz0;-><init>()V

    sput-object v0, LJz0;->i:LJz0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p1

    check-cast v0, Lorg/json/JSONObject;

    const-string v1, "it"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LC22;->Companion:LC22$a;

    const-string v2, "type"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "getString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LC22;->values()[LC22;

    move-result-object v1

    array-length v3, v1

    const/4 v4, 0x0

    :goto_0
    const/4 v5, 0x0

    if-ge v4, v3, :cond_1

    aget-object v6, v1, v4

    invoke-virtual {v6}, LC22;->a()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x1

    invoke-static {v7, v2, v8}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_0

    move-object v7, v6

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    move-object v7, v5

    :goto_1
    if-eqz v7, :cond_2

    new-instance v5, LA22;

    const-string v1, "id"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v1, "token"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v8

    const-string v1, "enabled"

    invoke-static {v1, v0}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v9

    const-string v1, "notification_types"

    invoke-static {v1, v0}, LLV1;->c0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    move-result-object v10

    const-string v1, "sdk"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v11

    const-string v1, "device_model"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v12

    const-string v1, "device_os"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v13

    const-string v1, "rooted"

    invoke-static {v1, v0}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v14

    const-string v1, "net_type"

    invoke-static {v1, v0}, LLV1;->c0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    move-result-object v15

    const-string v1, "carrier"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v16

    const-string v1, "app_version"

    invoke-static {v1, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v17

    invoke-direct/range {v5 .. v17}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-object v5
.end method
