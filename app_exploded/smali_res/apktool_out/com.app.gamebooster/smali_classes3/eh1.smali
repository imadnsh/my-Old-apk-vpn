.class public final Leh1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loh1;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Loh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Leh1;->f:Ljava/lang/String;

    iput-object p2, p0, Leh1;->g:Ljava/lang/String;

    iput-object p3, p0, Leh1;->h:Loh1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Leh1;

    iget-object v0, p0, Leh1;->g:Ljava/lang/String;

    iget-object v1, p0, Leh1;->h:Loh1;

    iget-object v2, p0, Leh1;->f:Ljava/lang/String;

    invoke-direct {p1, v2, v0, v1, p2}, Leh1;-><init>(Ljava/lang/String;Ljava/lang/String;Loh1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Leh1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Leh1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Leh1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "NOT EXISTS(SELECT NULL FROM "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Leh1;->f:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " n WHERE n."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Leh1;->g:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " = channel_influence_id AND channel_type = \""

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v0, Ljv0;->NOTIFICATION:Ljv0;

    invoke-virtual {v0}, Ljv0;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "toLowerCase(...)"

    invoke-static {v1, v2, v0, v1, v3}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\")"

    invoke-static {v0, v1, p1}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Leh1;->h:Loh1;

    iget-object v0, v0, Loh1;->a:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    const-string v1, "cached_unique_outcome"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, p1}, LEc1;->c(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
