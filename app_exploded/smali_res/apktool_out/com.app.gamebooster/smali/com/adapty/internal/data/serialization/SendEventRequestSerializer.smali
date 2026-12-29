.class public final Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsC0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LsC0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;",
        "LsC0;",
        "Lcom/adapty/internal/data/models/requests/SendEventRequest;",
        "<init>",
        "()V",
        "src",
        "Ljava/lang/reflect/Type;",
        "typeOfSrc",
        "LrC0;",
        "context",
        "LPB0;",
        "serialize",
        "(Lcom/adapty/internal/data/models/requests/SendEventRequest;Ljava/lang/reflect/Type;LrC0;)LPB0;",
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

.field private static final Companion:Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;

.field public static final DATA:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final EVENTS:Ljava/lang/String; = "events"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TYPE:Ljava/lang/String; = "type"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;->Companion:Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public serialize(Lcom/adapty/internal/data/models/requests/SendEventRequest;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 1

    const-string v0, "src"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfSrc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p2, LgC0;

    invoke-direct {p2}, LgC0;-><init>()V

    .line 3
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/requests/SendEventRequest;->getEvents()Ljava/util/List;

    move-result-object p1

    check-cast p3, LGU1;

    invoke-virtual {p3, p1}, LGU1;->c(Ljava/lang/Object;)LPB0;

    move-result-object p1

    const-string p3, "events"

    invoke-virtual {p2, p3, p1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 4
    new-instance p1, LgC0;

    invoke-direct {p1}, LgC0;-><init>()V

    .line 5
    const-string p3, "type"

    const-string v0, "sdk_background_event"

    invoke-virtual {p1, p3, v0}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    const-string p3, "attributes"

    invoke-virtual {p1, p3, p2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 7
    new-instance p2, LgC0;

    invoke-direct {p2}, LgC0;-><init>()V

    .line 8
    const-string p3, "data"

    invoke-virtual {p2, p3, p1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-object p2
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/internal/data/models/requests/SendEventRequest;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;->serialize(Lcom/adapty/internal/data/models/requests/SendEventRequest;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
