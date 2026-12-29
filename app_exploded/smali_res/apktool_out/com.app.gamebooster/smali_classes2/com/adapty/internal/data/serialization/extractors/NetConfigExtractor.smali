.class public final Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$WhenMappings;,
        Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;",
        "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
        "Lcom/adapty/models/AdaptyConfig$ServerCluster;",
        "serverCluster",
        "<init>",
        "(Lcom/adapty/models/AdaptyConfig$ServerCluster;)V",
        "LgC0;",
        "jsonObject",
        "LPB0;",
        "extractInternal",
        "(LgC0;)LPB0;",
        "jsonElement",
        "extract",
        "(LPB0;)LPB0;",
        "Lcom/adapty/models/AdaptyConfig$ServerCluster;",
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
.field private static final Companion:Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;

.field public static final apiEndpointsKey:Ljava/lang/String; = "api_endpoints"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final dataKey:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final defaultExpiresIn:J = 0x36ee80L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final defaultRetryInterval:J = 0x3e8L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final eventBlacklistKey:Ljava/lang/String; = "event_blacklist"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final eventsExcludedFromRecordingKey:Ljava/lang/String; = "events_excluded_from_recording"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final eventsExcludedFromSendingKey:Ljava/lang/String; = "events_excluded_from_sending"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final expiresAtKey:Ljava/lang/String; = "expires_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final expiresInKey:Ljava/lang/String; = "expires_in"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final retryIntervalKey:Ljava/lang/String; = "retry_interval"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final serverCluster:Lcom/adapty/models/AdaptyConfig$ServerCluster;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->Companion:Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/models/AdaptyConfig$ServerCluster;)V
    .locals 1

    const-string v0, "serverCluster"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->serverCluster:Lcom/adapty/models/AdaptyConfig$ServerCluster;

    return-void
.end method

.method private final extractInternal(LgC0;)LPB0;
    .locals 7

    const-string v0, "api_endpoints"

    const-string v1, "retry_interval"

    :try_start_0
    const-string v2, "expires_in"

    invoke-virtual {p1, v2}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v2

    invoke-virtual {v2}, LPB0;->k()LlC0;

    move-result-object v2

    invoke-virtual {v2}, LlC0;->m()Ljava/lang/Number;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_0
    instance-of v3, v2, LiI1;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    move-object v2, v4

    :cond_0
    check-cast v2, Ljava/lang/Long;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    goto :goto_1

    :cond_1
    const-wide/32 v2, 0x36ee80

    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    add-long/2addr v5, v2

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const-string v3, "expires_at"

    invoke-virtual {p1, v2, v3}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    :try_start_1
    invoke-virtual {p1, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v2

    invoke-virtual {v2}, LPB0;->k()LlC0;

    move-result-object v2

    invoke-virtual {v2}, LlC0;->m()Ljava/lang/Number;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_2
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_2

    move-object v2, v4

    :cond_2
    check-cast v2, Ljava/lang/Long;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    goto :goto_3

    :cond_3
    const-wide/16 v2, 0x3e8

    :goto_3
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1, v2, v1}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    :try_start_2
    const-string v1, "event_blacklist"

    invoke-virtual {p1, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    invoke-virtual {v1}, LPB0;->f()LzB0;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_4
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_4

    move-object v1, v4

    :cond_4
    check-cast v1, LzB0;

    if-nez v1, :cond_5

    new-instance v1, LzB0;

    invoke-direct {v1}, LzB0;-><init>()V

    :cond_5
    const-string v2, "events_excluded_from_recording"

    invoke-virtual {p1, v2, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    const-string v2, "events_excluded_from_sending"

    invoke-virtual {p1, v2, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :try_start_3
    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    invoke-virtual {v1}, LPB0;->j()LgC0;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->serverCluster:Lcom/adapty/models/AdaptyConfig$ServerCluster;

    sget-object v3, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    const/4 v3, 0x1

    const-string v5, "this as java.lang.String).toLowerCase(locale)"

    const-string v6, "ENGLISH"

    if-ne v2, v3, :cond_7

    :try_start_4
    iget-object v2, p0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->serverCluster:Lcom/adapty/models/AdaptyConfig$ServerCluster;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v1

    :try_start_5
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_5
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_6

    move-object v1, v4

    :cond_6
    check-cast v1, LzB0;

    if-nez v1, :cond_b

    new-instance v1, LzB0;

    invoke-direct {v1}, LzB0;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_8

    :catchall_4
    move-exception v0

    goto :goto_9

    :cond_7
    :try_start_6
    iget-object v2, p0, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->serverCluster:Lcom/adapty/models/AdaptyConfig$ServerCluster;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto :goto_6

    :catchall_5
    move-exception v2

    :try_start_7
    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_6
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_8

    move-object v2, v4

    :cond_8
    check-cast v2, LzB0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    if-nez v2, :cond_a

    :try_start_8
    const-string v2, "DEFAULT"

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    goto :goto_7

    :catchall_6
    move-exception v1

    :try_start_9
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_7
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_9

    move-object v1, v4

    :cond_9
    check-cast v1, LzB0;

    if-nez v1, :cond_b

    new-instance v1, LzB0;

    invoke-direct {v1}, LzB0;-><init>()V

    goto :goto_8

    :cond_a
    move-object v1, v2

    :cond_b
    :goto_8
    invoke-virtual {p1, v0, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    sget-object v0, LTi2;->a:LTi2;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_a

    :goto_9
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_a
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_c

    move-object v0, v4

    :cond_c
    check-cast v0, LTi2;

    if-nez v0, :cond_d

    return-object v4

    :cond_d
    return-object p1
.end method


# virtual methods
.method public extract(LPB0;)LPB0;
    .locals 3

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of v0, p1, LiI1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p1, v1

    :cond_0
    check-cast p1, LgC0;

    if-nez p1, :cond_1

    goto :goto_2

    :cond_1
    iget-object v0, p1, LgC0;->a:LRO0;

    const-string v2, "data"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->extractInternal(LgC0;)LPB0;

    move-result-object p1

    return-object p1

    :cond_2
    :try_start_1
    invoke-virtual {p1, v2}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_1
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_3

    move-object p1, v1

    :cond_3
    check-cast p1, LgC0;

    if-nez p1, :cond_4

    :goto_2
    return-object v1

    :cond_4
    invoke-direct {p0, p1}, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;->extractInternal(LgC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
