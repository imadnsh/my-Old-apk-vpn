.class public final Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J3\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\u0004\u0008\u0000\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;",
        "Lqf2;",
        "<init>",
        "()V",
        "LgC0;",
        "",
        "memberName",
        "getAsJsonObjectOrNull",
        "(LgC0;Ljava/lang/String;)LgC0;",
        "T",
        "LTi0;",
        "gson",
        "LRg2;",
        "type",
        "Lpf2;",
        "create",
        "(LTi0;LRg2;)Lpf2;",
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
.field public static final ATTRS:Ljava/lang/String; = "attributes"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$Companion;

.field public static final DATA:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final META:Ljava/lang/String; = "installation_meta"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final STORE_COUNTRY:Ljava/lang/String; = "store_country"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;->Companion:Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getAsJsonObjectOrNull(Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;LgC0;Ljava/lang/String;)LgC0;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;->getAsJsonObjectOrNull(LgC0;Ljava/lang/String;)LgC0;

    move-result-object p0

    return-object p0
.end method

.method private final getAsJsonObjectOrNull(LgC0;Ljava/lang/String;)LgC0;
    .locals 1

    invoke-virtual {p1, p2}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_1

    instance-of v0, p1, LgC0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    return-object p1

    :cond_1
    return-object p2
.end method


# virtual methods
.method public create(LTi0;LRg2;)Lpf2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LTi0;",
            "LRg2<",
            "TT;>;)",
            "Lpf2;"
        }
    .end annotation

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    const-class v0, Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest;

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-static {v0}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p2

    invoke-virtual {p1, p0, p2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p2

    const-class v0, LPB0;

    invoke-virtual {p1, v0}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$create$result$1;

    invoke-direct {v0, p2, p0, p1}, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory$create$result$1;-><init>(Lpf2;Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;Lpf2;)V

    invoke-virtual {v0}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.data.serialization.CreateOrUpdateProfileRequestTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
