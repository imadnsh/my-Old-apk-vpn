.class public final Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;
.implements LsC0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;",
        "LsC0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u0000 \u00162\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0016B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J)\u0010\u000c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00080\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;",
        "LMB0;",
        "Lcom/adapty/internal/data/models/AnalyticsData;",
        "LsC0;",
        "<init>",
        "()V",
        "LPB0;",
        "jsonElement",
        "Ljava/lang/reflect/Type;",
        "type",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsData;",
        "src",
        "typeOfSrc",
        "LrC0;",
        "serialize",
        "(Lcom/adapty/internal/data/models/AnalyticsData;Ljava/lang/reflect/Type;LrC0;)LPB0;",
        "kotlin.jvm.PlatformType",
        "eventsListType",
        "Ljava/lang/reflect/Type;",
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
.field private static final Companion:Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;

.field public static final EVENTS:Ljava/lang/String; = "events"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PREV_ORDINAL:Ljava/lang/String; = "prev_ordinal"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final eventsListType:Ljava/lang/reflect/Type;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->Companion:Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$eventsListType$1;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$eventsListType$1;-><init>()V

    invoke-virtual {v0}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->eventsListType:Ljava/lang/reflect/Type;

    return-void
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsData;
    .locals 7

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    if-eqz p2, :cond_5

    .line 3
    :try_start_0
    move-object p2, p1

    check-cast p2, LgC0;

    const-string v3, "events"

    invoke-virtual {p2, v3}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 4
    :goto_0
    instance-of v3, p2, LiI1;

    if-eqz v3, :cond_0

    move-object p2, v2

    .line 5
    :cond_0
    check-cast p2, LzB0;

    if-eqz p2, :cond_1

    .line 6
    iget-object v3, p0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->eventsListType:Ljava/lang/reflect/Type;

    check-cast p3, LGU1;

    invoke-virtual {p3, p2, v3}, LGU1;->b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/ArrayList;

    goto :goto_1

    :cond_1
    move-object p2, v2

    :goto_1
    if-nez p2, :cond_2

    .line 7
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    :cond_2
    :try_start_1
    check-cast p1, LgC0;

    const-string p3, "prev_ordinal"

    invoke-virtual {p1, p3}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->l()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 9
    :goto_2
    instance-of p3, p1, LiI1;

    if-eqz p3, :cond_3

    goto :goto_3

    :cond_3
    move-object v2, p1

    .line 10
    :goto_3
    check-cast v2, Ljava/lang/Long;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    .line 11
    :cond_4
    new-instance p1, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-direct {p1, p2, v0, v1}, Lcom/adapty/internal/data/models/AnalyticsData;-><init>(Ljava/util/List;J)V

    return-object p1

    .line 12
    :cond_5
    instance-of p2, p1, LzB0;

    if-eqz p2, :cond_9

    .line 13
    iget-object p2, p0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->eventsListType:Ljava/lang/reflect/Type;

    check-cast p3, LGU1;

    invoke-virtual {p3, p1, p2}, LGU1;->b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 14
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 p3, 0x0

    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, p3, 0x1

    if-ltz p3, :cond_6

    check-cast v3, Lcom/adapty/internal/data/models/AnalyticsEvent;

    int-to-long v5, v4

    .line 15
    invoke-virtual {v3, v5, v6}, Lcom/adapty/internal/data/models/AnalyticsEvent;->setOrdinal(J)V

    move p3, v4

    goto :goto_4

    .line 16
    :cond_6
    invoke-static {}, LUv2;->p0()V

    throw v2

    .line 17
    :cond_7
    check-cast p1, Ljava/util/ArrayList;

    .line 18
    invoke-static {p1}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/AnalyticsEvent;

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getOrdinal()J

    move-result-wide v0

    .line 19
    :cond_8
    new-instance p2, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-direct {p2, p1, v0, v1}, Lcom/adapty/internal/data/models/AnalyticsData;-><init>(Ljava/util/List;J)V

    return-object p2

    :cond_9
    return-object v2
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsData;

    move-result-object p1

    return-object p1
.end method

.method public serialize(Lcom/adapty/internal/data/models/AnalyticsData;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 3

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
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsData;->getEvents()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->eventsListType:Ljava/lang/reflect/Type;

    check-cast p3, LGU1;

    .line 4
    iget-object p3, p3, LGU1;->a:Ljava/lang/Object;

    check-cast p3, LDe2;

    iget-object p3, p3, LDe2;->c:LTi0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    new-instance v2, LEC0;

    invoke-direct {v2}, LEC0;-><init>()V

    .line 6
    invoke-virtual {p3, v0, v1, v2}, LTi0;->l(Ljava/lang/Object;Ljava/lang/reflect/Type;LHC0;)V

    .line 7
    invoke-virtual {v2}, LEC0;->i0()LPB0;

    move-result-object p3

    .line 8
    const-string v0, "events"

    invoke-virtual {p2, v0, p3}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 9
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsData;->getPrevOrdinal()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p3, "prev_ordinal"

    invoke-virtual {p2, p1, p3}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    return-object p2
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;->serialize(Lcom/adapty/internal/data/models/AnalyticsData;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
