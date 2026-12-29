.class public final Lqu0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Llu0;

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public constructor <init>(Llu0;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu0;",
            "Ljava/util/List<",
            "LYs0;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lqu0;->f:Llu0;

    iput-object p2, p0, Lqu0;->g:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lqu0;

    iget-object v0, p0, Lqu0;->f:Llu0;

    iget-object v1, p0, Lqu0;->g:Ljava/util/List;

    invoke-direct {p1, v0, v1, p2}, Lqu0;-><init>(Llu0;Ljava/util/List;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lqu0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lqu0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lqu0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, Lqu0;->f:Llu0;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, v0, Llu0;->a:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object v1

    const-string v2, "in_app_message"

    new-instance v8, Lpu0;

    iget-object p1, p0, Lqu0;->g:Ljava/util/List;

    invoke-direct {v8, v0, p1}, Lpu0;-><init>(Llu0;Ljava/util/List;)V

    const/16 v9, 0xfe

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    const-string v0, "Generating JSONArray from iam click ids:JSON Failed."

    invoke-static {v0, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
