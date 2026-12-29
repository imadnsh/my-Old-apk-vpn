.class public final Lxx;
.super LFB1;
.source "SourceFile"


# instance fields
.field public final synthetic f:Lyx;

.field public final synthetic g:LQg2;


# direct methods
.method public constructor <init>(Lyx;LQg2;)V
    .locals 1

    const/16 v0, 0x1c

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    iput-object p1, p0, Lxx;->f:Lyx;

    iput-object p2, p0, Lxx;->g:LQg2;

    return-void
.end method


# virtual methods
.method public final J0(Lgg2;LxI0;)LaJ1;
    .locals 2

    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "type"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lxx;->f:Lyx;

    invoke-interface {p1, p2}, Lyx;->P(LxI0;)LKU1;

    move-result-object p2

    sget-object v0, LRl2;->c:LRl2;

    iget-object v1, p0, Lxx;->g:LQg2;

    invoke-virtual {v1, p2, v0}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object p2

    invoke-interface {p1, p2}, Lyx;->p(LtI0;)LKU1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method
