.class public final Lcom/ironsource/Sb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Sb$a;,
        Lcom/ironsource/Sb$b;,
        Lcom/ironsource/Sb$c;,
        Lcom/ironsource/Sb$d;
    }
.end annotation


# static fields
.field public static final e:Lcom/ironsource/Sb$a;

.field private static final f:Ljava/lang/String; = "graceDuration"

.field private static final g:Ljava/lang/String; = "graceOutcome"

.field private static final h:Ljava/lang/String; = "heldDuration"

.field private static final i:Ljava/lang/String; = "instances"

.field private static final j:Ljava/lang/String; = "id"

.field private static final k:Ljava/lang/String; = "adNetwork"

.field private static final l:Ljava/lang/String; = "showOrderIndex"

.field private static final m:Ljava/lang/String; = "loadOrderIndex"

.field private static final n:Ljava/lang/String; = "revenue"

.field private static final o:Ljava/lang/String; = "precision"

.field private static final p:Ljava/lang/String; = "status"

.field private static final q:Ljava/lang/String; = "delivered"


# instance fields
.field private final a:J

.field private final b:Lcom/ironsource/Sb$b;

.field private final c:J

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/Sb$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/Sb$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/Sb$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Sb;->e:Lcom/ironsource/Sb$a;

    return-void
.end method

.method public constructor <init>(JLcom/ironsource/Sb$b;JLjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ironsource/Sb$b;",
            "J",
            "Ljava/util/List<",
            "Lcom/ironsource/Sb$c;",
            ">;)V"
        }
    .end annotation

    const-string v0, "graceOutcome"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "instances"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/ironsource/Sb;->a:J

    iput-object p3, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    iput-wide p4, p0, Lcom/ironsource/Sb;->c:J

    iput-object p6, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    return-void
.end method

.method private final a(Lcom/ironsource/Sb$c;)D
    .locals 4

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->n()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    move-result-wide v0

    const-wide v2, 0x7fefffffffffffffL    # Double.MAX_VALUE

    cmpg-double v0, v0, v2

    if-gtz v0, :cond_0

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->n()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x1

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string v1, "%.3f"

    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    return-wide v0
.end method

.method public static synthetic a(Lcom/ironsource/Sb;JLcom/ironsource/Sb$b;JLjava/util/List;ILjava/lang/Object;)Lcom/ironsource/Sb;
    .locals 7

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    .line 3
    iget-wide p1, p0, Lcom/ironsource/Sb;->a:J

    :cond_0
    move-wide v1, p1

    and-int/lit8 p1, p7, 0x2

    if-eqz p1, :cond_1

    iget-object p3, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    :cond_1
    move-object v3, p3

    and-int/lit8 p1, p7, 0x4

    if-eqz p1, :cond_2

    iget-wide p4, p0, Lcom/ironsource/Sb;->c:J

    :cond_2
    move-wide v4, p4

    and-int/lit8 p1, p7, 0x8

    if-eqz p1, :cond_3

    iget-object p6, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    :cond_3
    move-object v0, p0

    move-object v6, p6

    invoke-virtual/range {v0 .. v6}, Lcom/ironsource/Sb;->a(JLcom/ironsource/Sb$b;JLjava/util/List;)Lcom/ironsource/Sb;

    move-result-object p0

    return-object p0
.end method

.method private final b(Lcom/ironsource/Sb$c;)Lorg/json/JSONObject;
    .locals 4

    .line 2
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->k()Ljava/lang/String;

    move-result-object v1

    const-string v2, "id"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->i()Ljava/lang/String;

    move-result-object v1

    const-string v2, "adNetwork"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->o()I

    move-result v1

    const-string v2, "showOrderIndex"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v0

    .line 6
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->l()I

    move-result v1

    const-string v2, "loadOrderIndex"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v0

    .line 7
    invoke-direct {p0, p1}, Lcom/ironsource/Sb;->a(Lcom/ironsource/Sb$c;)D

    move-result-wide v1

    const-string v3, "revenue"

    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    move-result-object v0

    .line 8
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->m()Ljava/lang/String;

    move-result-object v1

    const-string v2, "precision"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->p()Lcom/ironsource/Sb$d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Sb$d;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "status"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 10
    const-string v1, "delivered"

    invoke-virtual {p1}, Lcom/ironsource/Sb$c;->j()Z

    move-result p1

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object p1

    const-string v0, "put(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ironsource/Sb;->a:J

    return-wide v0
.end method

.method public final a(JLcom/ironsource/Sb$b;JLjava/util/List;)Lcom/ironsource/Sb;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ironsource/Sb$b;",
            "J",
            "Ljava/util/List<",
            "Lcom/ironsource/Sb$c;",
            ">;)",
            "Lcom/ironsource/Sb;"
        }
    .end annotation

    .line 2
    const-string v0, "graceOutcome"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "instances"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/Sb;

    move-wide v2, p1

    move-object v4, p3

    move-wide v5, p4

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/Sb;-><init>(JLcom/ironsource/Sb$b;JLjava/util/List;)V

    return-object v1
.end method

.method public final b()Lcom/ironsource/Sb$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Sb;->c:J

    return-wide v0
.end method

.method public final d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/Sb$c;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    return-object v0
.end method

.method public final e()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Sb;->a:J

    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/Sb;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/Sb;

    iget-wide v3, p0, Lcom/ironsource/Sb;->a:J

    iget-wide v5, p1, Lcom/ironsource/Sb;->a:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    iget-object v3, p1, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/ironsource/Sb;->c:J

    iget-wide v5, p1, Lcom/ironsource/Sb;->c:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    iget-object p1, p1, Lcom/ironsource/Sb;->d:Ljava/util/List;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final f()Lcom/ironsource/Sb$b;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    return-object v0
.end method

.method public final g()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Sb;->c:J

    return-wide v0
.end method

.method public final h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/Sb$c;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 5

    iget-wide v0, p0, Lcom/ironsource/Sb;->a:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-wide v3, p0, Lcom/ironsource/Sb;->c:J

    invoke-static {v2, v1, v3, v4}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v1, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 4

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    iget-wide v1, p0, Lcom/ironsource/Sb;->a:J

    const-string v3, "graceDuration"

    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    invoke-virtual {v1}, Lcom/ironsource/Sb$b;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "graceOutcome"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    iget-wide v1, p0, Lcom/ironsource/Sb;->c:J

    const-string v3, "heldDuration"

    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ironsource/Sb$c;

    invoke-direct {p0, v3}, Lcom/ironsource/Sb;->b(Lcom/ironsource/Sb$c;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1, v2}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    const-string v2, "instances"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    iget-wide v0, p0, Lcom/ironsource/Sb;->a:J

    iget-object v2, p0, Lcom/ironsource/Sb;->b:Lcom/ironsource/Sb$b;

    iget-wide v3, p0, Lcom/ironsource/Sb;->c:J

    iget-object v5, p0, Lcom/ironsource/Sb;->d:Ljava/util/List;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "LoadGraceResult(graceDurationMs="

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", graceOutcome="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", heldDurationMs="

    const-string v1, ", instances="

    invoke-static {v6, v0, v3, v4, v1}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
