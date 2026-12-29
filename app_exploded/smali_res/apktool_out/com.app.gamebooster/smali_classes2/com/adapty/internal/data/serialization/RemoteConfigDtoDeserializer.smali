.class public final Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0000\u0018\u0000 \u00132\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;",
        "LMB0;",
        "Lcom/adapty/internal/data/models/RemoteConfigDto;",
        "<init>",
        "()V",
        "LPB0;",
        "jsonElement",
        "Ljava/lang/reflect/Type;",
        "type",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/RemoteConfigDto;",
        "kotlin.jvm.PlatformType",
        "dataMapType$delegate",
        "Lkotlin/Lazy;",
        "getDataMapType",
        "()Ljava/lang/reflect/Type;",
        "dataMapType",
        "Companion",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;

.field public static final DATA:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final LANG:Ljava/lang/String; = "lang"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final dataMapType$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;->Companion:Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$dataMapType$2;->INSTANCE:Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$dataMapType$2;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;->dataMapType$delegate:Lkotlin/Lazy;

    return-void
.end method

.method private final getDataMapType()Ljava/lang/reflect/Type;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;->dataMapType$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    return-object v0
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/RemoteConfigDto;
    .locals 8

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    const/4 v1, 0x0

    if-eqz p2, :cond_8

    .line 3
    :try_start_0
    move-object p2, p1

    check-cast p2, LgC0;

    const-string v0, "lang"

    invoke-virtual {p2, v0}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p2

    invoke-virtual {p2}, LlC0;->n()Ljava/lang/String;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p2, v0

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 4
    :goto_0
    instance-of v0, p2, LiI1;

    if-eqz v0, :cond_0

    move-object p2, v1

    .line 5
    :cond_0
    check-cast p2, Ljava/lang/String;

    if-eqz p2, :cond_7

    .line 6
    :try_start_1
    check-cast p1, LgC0;

    const-string v0, "data"

    invoke-virtual {p1, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 7
    :goto_1
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_1

    move-object p1, v1

    .line 8
    :cond_1
    check-cast p1, LPB0;

    if-nez p1, :cond_2

    goto :goto_5

    .line 9
    :cond_2
    :try_start_2
    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 10
    :goto_2
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    move-object v1, p1

    .line 11
    :goto_3
    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_6

    .line 12
    :try_start_3
    invoke-static {v1}, LU51;->F(Ljava/lang/String;)LPB0;

    move-result-object p1

    invoke-direct {p0}, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;->getDataMapType()Ljava/lang/reflect/Type;

    move-result-object v0

    check-cast p3, LGU1;

    invoke-virtual {p3, p1, v0}, LGU1;->b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    if-nez p1, :cond_4

    sget-object p1, Lt00;->a:Lt00;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object p1, v0

    .line 13
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 14
    :cond_4
    :goto_4
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p3

    if-nez p3, :cond_5

    check-cast p1, Ljava/util/Map;

    .line 15
    new-instance p3, Lcom/adapty/internal/data/models/RemoteConfigDto;

    invoke-direct {p3, p2, v1, p1}, Lcom/adapty/internal/data/models/RemoteConfigDto;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-object p3

    .line 16
    :cond_5
    new-instance p1, Lcom/adapty/errors/AdaptyError;

    .line 17
    invoke-virtual {p3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p2

    const-string v0, "Couldn\'t parse data string in RemoteConfig: "

    .line 18
    invoke-static {v0, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 19
    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    .line 20
    invoke-direct {p1, p3, p2, v0}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)V

    throw p1

    .line 21
    :cond_6
    new-instance v1, Lcom/adapty/errors/AdaptyError;

    .line 22
    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v2, 0x0

    .line 23
    const-string v3, "data in RemoteConfig should not be null"

    invoke-direct/range {v1 .. v6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    .line 24
    :cond_7
    new-instance v2, Lcom/adapty/errors/AdaptyError;

    .line 25
    sget-object v5, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v3, 0x0

    .line 26
    const-string v4, "lang in RemoteConfig should not be null"

    invoke-direct/range {v2 .. v7}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v2

    :cond_8
    :goto_5
    return-object v1
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/RemoteConfigDto;

    move-result-object p1

    return-object p1
.end method
