.class public final La60;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqm0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La60$a;
    }
.end annotation


# instance fields
.field public final a:Ld60;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, La60$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, La60$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lym0;)V
    .locals 2

    const-string v0, "http"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld60;

    new-instance v1, Lg60;

    invoke-direct {v1, p1}, Lg60;-><init>(Lym0;)V

    invoke-direct {v0, v1}, Ld60;-><init>(Lrm0;)V

    iput-object v0, p0, La60;->a:Ld60;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lc60;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lc60;

    iget v1, v0, Lc60;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lc60;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Lc60;

    invoke-direct {v0, p0, p2}, Lc60;-><init>(La60;LyF;)V

    :goto_0
    iget-object p2, v0, Lc60;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lc60;->k:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lc60;->h:Ljava/lang/String;

    iget-object v1, v0, Lc60;->g:Ljava/lang/String;

    iget-object v0, v0, Lc60;->f:La60;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v7, p2

    move-object p2, p1

    move-object p1, v1

    move-object v1, v0

    move-object v0, v7

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "FeatureFlagsBackendService.fetchRemoteFeatureFlags(appId="

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0x29

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {p2, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object p2, Laf1;->a:Laf1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object p2

    iput-object p0, v0, Lc60;->f:La60;

    iput-object p1, v0, Lc60;->g:Ljava/lang/String;

    iput-object p2, v0, Lc60;->h:Ljava/lang/String;

    iput v3, v0, Lc60;->k:I

    iget-object v2, p0, La60;->a:Ld60;

    const-string v4, "android"

    invoke-virtual {v2, p1, v4, p2, v0}, Ld60;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v1, p0

    :goto_1
    check-cast v0, LCG1;

    iget-boolean v2, v0, LCG1;->a:Z

    if-nez v2, :cond_c

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LCG1;->c:LEG1;

    iget-object v2, v0, LCG1;->e:Ljava/lang/String;

    iget-object v4, v0, LCG1;->d:Ljava/lang/Integer;

    const/4 v5, -0x1

    if-nez v1, :cond_4

    move v1, v5

    goto :goto_2

    :cond_4
    sget-object v6, Lb60;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v6, v1

    :goto_2
    const/4 v6, 0x0

    if-eq v1, v5, :cond_b

    const/16 v5, 0x27

    if-eq v1, v3, :cond_a

    const/4 p1, 0x2

    if-eq v1, p1, :cond_9

    const/4 p1, 0x3

    if-eq v1, p1, :cond_7

    const/4 p1, 0x4

    if-eq v1, p1, :cond_6

    const/4 p1, 0x5

    if-eq v1, p1, :cond_5

    goto/16 :goto_3

    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "FeatureFlagsBackendService: response body is not valid Turbine feature-flags JSON: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "FeatureFlagsBackendService: empty body for success status="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "FeatureFlagsBackendService: non-success status="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " body="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/16 v1, 0x190

    if-gt v1, p2, :cond_8

    const/16 v1, 0x1f4

    if-ge p2, v1, :cond_8

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_8
    invoke-static {p1, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_9
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "FeatureFlagsBackendService: sdk version not usable for Turbine path (expected 6-digit label optional -suffix, e.g. 050801 or 050801-beta): \'"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_a
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "FeatureFlagsBackendService: app id not usable for Turbine path: \'"

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_b
    const-string p1, "FeatureFlagsBackendService: unavailable without reason"

    invoke-static {p1, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_c
    :goto_3
    return-object v0
.end method
