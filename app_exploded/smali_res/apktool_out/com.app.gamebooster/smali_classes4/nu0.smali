.class public final Lnu0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Llu0;


# direct methods
.method public constructor <init>(Llu0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lnu0;->f:Llu0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lnu0;

    iget-object v0, p0, Lnu0;->f:Llu0;

    invoke-direct {p1, v0, p2}, Lnu0;-><init>(Llu0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lnu0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lnu0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lnu0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v1, p0, Lnu0;->f:Llu0;

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "message_id"

    const-string v0, "click_ids"

    filled-new-array {p1, v0}, [Ljava/lang/String;

    move-result-object v4

    const-string v5, "last_display < ?"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-wide/16 v6, 0x3e8

    div-long/2addr v2, v6

    const-wide/32 v6, 0xed4e00

    sub-long/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v6

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v11, Ljava/util/LinkedHashSet;

    invoke-direct {v11}, Ljava/util/LinkedHashSet;-><init>()V

    :try_start_0
    iget-object v0, v1, Llu0;->a:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v2

    const-string v3, "in_app_message"

    new-instance v9, Lmu0;

    invoke-direct {v9, p1, v11}, Lmu0;-><init>(Ljava/util/Set;Ljava/util/Set;)V

    const/16 v10, 0xf0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v10}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    iget-object v0, v1, Llu0;->a:Lkm0;

    iget-object v1, v1, Llu0;->c:LKm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    const-string v2, "in_app_message"

    invoke-virtual {v0, v2, v6, v5}, LEc1;->c(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v1

    check-cast v0, Lku0;

    iget-object v0, v0, Lku0;->a:LCo0;

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    check-cast v0, Llr1;

    const-string v2, "PREFS_OS_DISPLAYED_IAMS"

    invoke-virtual {v0, v2}, Llr1;->d(Ljava/lang/String;)Ljava/util/Set;

    move-result-object v3

    const-string v4, "PREFS_OS_IMPRESSIONED_IAMS"

    invoke-virtual {v0, v4}, Llr1;->d(Ljava/lang/String;)Ljava/util/Set;

    move-result-object v5

    if-eqz v3, :cond_0

    move-object v6, v3

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_0

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3, p1}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    invoke-virtual {v0, v2, v3}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    :cond_0
    if-eqz v5, :cond_1

    move-object v2, v5

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    invoke-virtual {v0, v4, v2}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    :cond_1
    check-cast v1, Lku0;

    iget-object p1, v1, Lku0;->a:LCo0;

    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    check-cast p1, Llr1;

    const-string v0, "PREFS_OS_CLICKED_CLICK_IDS_IAMS"

    invoke-virtual {p1, v0}, Llr1;->d(Ljava/lang/String;)Ljava/util/Set;

    move-result-object v1

    if-eqz v1, :cond_2

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1, v11}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    invoke-virtual {p1, v0, v1}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
