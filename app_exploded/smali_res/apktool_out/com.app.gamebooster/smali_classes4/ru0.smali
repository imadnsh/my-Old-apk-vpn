.class public final Lru0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Llu0;

.field public final synthetic g:Landroid/content/ContentValues;

.field public final synthetic h:LYs0;


# direct methods
.method public constructor <init>(Llu0;Landroid/content/ContentValues;LYs0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu0;",
            "Landroid/content/ContentValues;",
            "LYs0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lru0;->f:Llu0;

    iput-object p2, p0, Lru0;->g:Landroid/content/ContentValues;

    iput-object p3, p0, Lru0;->h:LYs0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lru0;

    iget-object v0, p0, Lru0;->g:Landroid/content/ContentValues;

    iget-object v1, p0, Lru0;->h:LYs0;

    iget-object v2, p0, Lru0;->f:Llu0;

    invoke-direct {p1, v2, v0, v1, p2}, Lru0;-><init>(Llu0;Landroid/content/ContentValues;LYs0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lru0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lru0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lru0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lru0;->f:Llu0;

    iget-object v0, p1, Llu0;->a:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    iget-object v1, p0, Lru0;->h:LYs0;

    iget-object v1, v1, LYs0;->a:Ljava/lang/String;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "in_app_message"

    iget-object v3, p0, Lru0;->g:Landroid/content/ContentValues;

    const-string v4, "message_id = ?"

    invoke-virtual {v0, v2, v3, v4, v1}, LEc1;->C(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    iget-object p1, p1, Llu0;->a:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object p1

    invoke-virtual {p1, v2, v3}, LEc1;->h(Ljava/lang/String;Landroid/content/ContentValues;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
