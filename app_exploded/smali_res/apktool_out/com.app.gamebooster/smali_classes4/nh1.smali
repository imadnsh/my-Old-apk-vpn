.class public final Lnh1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LQg1;

.field public final synthetic g:Loh1;


# direct methods
.method public constructor <init>(LQg1;Loh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQg1;",
            "Loh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lnh1;->f:LQg1;

    iput-object p2, p0, Lnh1;->g:Loh1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lnh1;

    iget-object v0, p0, Lnh1;->f:LQg1;

    iget-object v1, p0, Lnh1;->g:Loh1;

    invoke-direct {p1, v0, v1, p2}, Lnh1;-><init>(LQg1;Loh1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lnh1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lnh1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lnh1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lnh1;->f:LQg1;

    iget-object v0, p1, LQg1;->a:Ljava/lang/String;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object p1, p1, LQg1;->b:Lph1;

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    iget-object v3, p1, Lph1;->a:Lqh1;

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz p1, :cond_1

    iget-object v2, p1, Lph1;->b:Lqh1;

    :cond_1
    iget-object p1, p0, Lnh1;->g:Loh1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_2

    iget-object v4, v3, Lqh1;->b:Lorg/json/JSONArray;

    iget-object v3, v3, Lqh1;->a:Lorg/json/JSONArray;

    sget-object v5, Ljv0;->IAM:Ljv0;

    invoke-static {v1, v4, v5}, Loh1;->b(Ljava/util/ArrayList;Lorg/json/JSONArray;Ljv0;)V

    sget-object v4, Ljv0;->NOTIFICATION:Ljv0;

    invoke-static {v1, v3, v4}, Loh1;->b(Ljava/util/ArrayList;Lorg/json/JSONArray;Ljv0;)V

    :cond_2
    if-eqz v2, :cond_3

    iget-object v3, v2, Lqh1;->b:Lorg/json/JSONArray;

    iget-object v2, v2, Lqh1;->a:Lorg/json/JSONArray;

    sget-object v4, Ljv0;->IAM:Ljv0;

    invoke-static {v1, v3, v4}, Loh1;->b(Ljava/util/ArrayList;Lorg/json/JSONArray;Ljv0;)V

    sget-object v3, Ljv0;->NOTIFICATION:Ljv0;

    invoke-static {v1, v2, v3}, Loh1;->b(Ljava/util/ArrayList;Lorg/json/JSONArray;Ljv0;)V

    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXs;

    new-instance v3, Landroid/content/ContentValues;

    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    const-string v4, "channel_influence_id"

    iget-object v5, v2, LXs;->a:Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v2, LXs;->b:Ljv0;

    invoke-virtual {v2}, Ljv0;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "channel_type"

    invoke-virtual {v3, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "name"

    invoke-virtual {v3, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, p1, Loh1;->a:Lkm0;

    check-cast v2, LLK;

    invoke-virtual {v2}, LLK;->a()LEc1;

    move-result-object v2

    const-string v4, "cached_unique_outcome"

    invoke-virtual {v2, v4, v3}, LEc1;->h(Ljava/lang/String;Landroid/content/ContentValues;)V

    goto :goto_1

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
