.class public final Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;
.implements LsC0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;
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
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00192\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0019B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;",
        "LMB0;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "LsC0;",
        "<init>",
        "()V",
        "LgC0;",
        "eventJson",
        "",
        "paramKey",
        "getEventParam",
        "(LgC0;Ljava/lang/String;)Ljava/lang/String;",
        "LPB0;",
        "jsonElement",
        "Ljava/lang/reflect/Type;",
        "type",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "src",
        "typeOfSrc",
        "LrC0;",
        "serialize",
        "(Lcom/adapty/internal/data/models/AnalyticsEvent;Ljava/lang/reflect/Type;LrC0;)LPB0;",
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
.field public static final COUNTER:Ljava/lang/String; = "counter"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final CREATED_AT:Ljava/lang/String; = "created_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;

.field public static final DATA:Ljava/lang/String; = "Data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final DEVICE_ID:Ljava/lang/String; = "device_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final DEVICE_ID_OLD:Ljava/lang/String; = "profile_installation_meta_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final EVENT_ID:Ljava/lang/String; = "event_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final EVENT_NAME:Ljava/lang/String; = "event_name"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PARTITION_KEY:Ljava/lang/String; = "PartitionKey"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLATFORM:Ljava/lang/String; = "platform"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PROFILE_ID:Ljava/lang/String; = "profile_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final SESSION_ID:Ljava/lang/String; = "session_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final defaultKeys:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->Companion:Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;

    const-string v9, "platform"

    const-string v10, "counter"

    const-string v2, "event_id"

    const-string v3, "event_name"

    const-string v4, "profile_id"

    const-string v5, "session_id"

    const-string v6, "device_id"

    const-string v7, "profile_installation_meta_id"

    const-string v8, "created_at"

    filled-new-array/range {v2 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->defaultKeys:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getDefaultKeys$cp()Ljava/util/Set;
    .locals 1

    sget-object v0, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->defaultKeys:Ljava/util/Set;

    return-object v0
.end method

.method private final getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    :try_start_0
    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->n()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    check-cast p1, Ljava/lang/String;

    return-object p1
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsEvent;
    .locals 9

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 3
    :goto_0
    instance-of p2, p1, LiI1;

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    move-object p1, p3

    .line 4
    :cond_0
    check-cast p1, LgC0;

    if-nez p1, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object p2, p1, LgC0;->a:LRO0;

    .line 5
    const-string v0, "Data"

    invoke-virtual {p2, v0}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 6
    const-string v1, "PartitionKey"

    .line 7
    invoke-virtual {p2, v1}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    .line 8
    :try_start_1
    invoke-virtual {p1, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 9
    :goto_1
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_2

    move-object p1, p3

    .line 10
    :cond_2
    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_f

    .line 11
    const-string p2, "\\u003d"

    const-string v0, "="

    invoke-static {p1, p2, v0}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/common/util/Base64Utils;->decode(Ljava/lang/String;)[B

    move-result-object p1

    const-string p2, "decode(encoded.replace(\"\\\\u003d\", \"=\"))"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance p2, Ljava/lang/String;

    sget-object v0, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-direct {p2, p1, v0}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 13
    :try_start_2
    invoke-static {p2}, LU51;->F(Ljava/lang/String;)LPB0;

    move-result-object p1

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 14
    :goto_2
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_3

    move-object p1, p3

    .line 15
    :cond_3
    check-cast p1, LgC0;

    if-nez p1, :cond_4

    goto/16 :goto_5

    .line 16
    :cond_4
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 17
    iget-object p2, p1, LgC0;->a:LRO0;

    invoke-virtual {p2}, LRO0;->keySet()Ljava/util/Set;

    move-result-object p2

    .line 18
    check-cast p2, LPO0;

    invoke-virtual {p2}, LPO0;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 19
    sget-object v1, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->defaultKeys:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    .line 20
    invoke-virtual {p1, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    if-eqz v1, :cond_5

    instance-of v2, v1, LlC0;

    if-nez v2, :cond_7

    instance-of v2, v1, LgC0;

    if-eqz v2, :cond_6

    goto :goto_4

    :cond_6
    move-object v1, p3

    :cond_7
    :goto_4
    if-eqz v1, :cond_5

    .line 21
    const-string v2, "key"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 22
    :cond_8
    const-string p2, "event_id"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_9

    goto :goto_5

    .line 23
    :cond_9
    const-string p2, "event_name"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_a

    goto :goto_5

    .line 24
    :cond_a
    const-string p2, "profile_id"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_b

    goto :goto_5

    .line 25
    :cond_b
    const-string p2, "session_id"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_c

    goto :goto_5

    .line 26
    :cond_c
    const-string p2, "device_id"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_d

    const-string p2, "profile_installation_meta_id"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_d

    goto :goto_5

    :cond_d
    move-object v5, p2

    .line 27
    const-string p2, "created_at"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_e

    goto :goto_5

    .line 28
    :cond_e
    const-string p2, "platform"

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->getEventParam(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_10

    :cond_f
    :goto_5
    return-object p3

    .line 29
    :cond_10
    :try_start_3
    const-string p2, "counter"

    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->l()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_6

    :catchall_3
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 30
    :goto_6
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_11

    goto :goto_7

    :cond_11
    move-object p3, p1

    .line 31
    :goto_7
    check-cast p3, Ljava/lang/Long;

    if-eqz p3, :cond_12

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    goto :goto_8

    :cond_12
    const-wide/16 p1, 0x0

    .line 32
    :goto_8
    new-instance v0, Lcom/adapty/internal/data/models/AnalyticsEvent;

    invoke-direct/range {v0 .. v8}, Lcom/adapty/internal/data/models/AnalyticsEvent;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 33
    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/models/AnalyticsEvent;->setOrdinal(J)V

    return-object v0
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsEvent;

    move-result-object p1

    return-object p1
.end method

.method public serialize(Lcom/adapty/internal/data/models/AnalyticsEvent;Ljava/lang/reflect/Type;LrC0;)LPB0;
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
    const-string v0, "event_id"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getEventId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string v0, "event_name"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getEventName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    const-string v0, "profile_id"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getProfileId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    const-string v0, "session_id"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getSessionId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    const-string v0, "device_id"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getDeviceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const-string v0, "created_at"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getCreatedAt()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    const-string v0, "platform"

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getPlatform()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getOrdinal()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "counter"

    invoke-virtual {p2, v0, v1}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getOther()Ljava/util/Map;

    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 13
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    .line 14
    instance-of v2, v0, LPB0;

    if-eqz v2, :cond_1

    check-cast v0, LPB0;

    invoke-virtual {p2, v1, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    .line 15
    :cond_1
    instance-of v2, v0, Ljava/lang/Number;

    if-eqz v2, :cond_2

    new-instance v2, LlC0;

    check-cast v0, Ljava/lang/Number;

    invoke-direct {v2, v0}, LlC0;-><init>(Ljava/lang/Number;)V

    invoke-virtual {p2, v1, v2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    .line 16
    :cond_2
    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_3

    new-instance v2, LlC0;

    check-cast v0, Ljava/lang/String;

    invoke-direct {v2, v0}, LlC0;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1, v2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    .line 17
    :cond_3
    instance-of v2, v0, Ljava/lang/Boolean;

    if-eqz v2, :cond_4

    new-instance v2, LlC0;

    check-cast v0, Ljava/lang/Boolean;

    invoke-direct {v2, v0}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-virtual {p2, v1, v2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    .line 18
    :cond_4
    instance-of v2, v0, Ljava/util/Map;

    if-eqz v2, :cond_0

    move-object v2, p3

    check-cast v2, LGU1;

    invoke-virtual {v2, v0}, LGU1;->c(Ljava/lang/Object;)LPB0;

    move-result-object v0

    invoke-virtual {p2, v1, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    :cond_5
    return-object p2
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/internal/data/models/AnalyticsEvent;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;->serialize(Lcom/adapty/internal/data/models/AnalyticsEvent;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
