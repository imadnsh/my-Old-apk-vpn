.class public final Ldu0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LPt0;


# direct methods
.method public constructor <init>(LPt0;)V
    .locals 0

    iput-object p1, p0, Ldu0;->i:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, LYs0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ldu0;->i:LPt0;

    iget-object v1, v0, LPt0;->m:Llp0;

    check-cast v1, LPe2;

    invoke-virtual {v1, p1}, LPe2;->a(LYs0;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p1, LYs0;->j:Ljava/util/Date;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1, v3}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    move-result v1

    :goto_0
    if-nez v1, :cond_1

    iget-object v0, v0, LPt0;->y:Ljava/util/LinkedHashSet;

    iget-object p1, p1, LYs0;->a:Ljava/lang/String;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    const/4 v2, 0x1

    :cond_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
