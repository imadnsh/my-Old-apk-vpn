.class public final LWT0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LYT0;

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:Lgo1;


# direct methods
.method public constructor <init>(LYT0;JJLgo1;)V
    .locals 0

    iput-object p1, p0, LWT0;->i:LYT0;

    iput-wide p2, p0, LWT0;->j:J

    iput-wide p4, p0, LWT0;->k:J

    iput-object p6, p0, LWT0;->l:Lgo1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LWT0;->i:LYT0;

    invoke-virtual {v0}, LYT0;->F0()LVT0;

    move-result-object v1

    const/4 v2, 0x0

    iput-boolean v2, v1, LVT0;->a:Z

    invoke-virtual {v0}, LYT0;->F0()LVT0;

    move-result-object v1

    iget-wide v2, p0, LWT0;->j:J

    iput-wide v2, v1, LVT0;->b:J

    invoke-virtual {v0}, LYT0;->F0()LVT0;

    move-result-object v1

    iget-wide v2, p0, LWT0;->k:J

    iput-wide v2, v1, LVT0;->c:J

    iget-object v1, p0, LWT0;->l:Lgo1;

    iget-object v1, v1, Lgo1;->a:LoX0;

    invoke-interface {v1}, LoX0;->c()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LYT0;->F0()LVT0;

    move-result-object v0

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
