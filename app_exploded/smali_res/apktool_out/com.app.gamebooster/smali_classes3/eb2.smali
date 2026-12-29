.class public final Leb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LXa2;

.field public final synthetic j:Lo31;

.field public final synthetic k:LF7;

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(LXa2;Lo31;LF7;Z)V
    .locals 0

    iput-object p1, p0, Leb2;->i:LXa2;

    iput-object p2, p0, Leb2;->j:Lo31;

    iput-object p3, p0, Leb2;->k:LF7;

    iput-boolean p4, p0, Leb2;->l:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p2, LIE;->a:LYC;

    iget-object v0, p0, Leb2;->i:LXa2;

    iget-wide v0, v0, LXa2;->f:J

    new-instance v2, Lzz;

    invoke-direct {v2, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {p2, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    new-instance v0, Ldb2;

    iget-object v1, p0, Leb2;->k:LF7;

    iget-boolean v2, p0, Leb2;->l:Z

    iget-object v3, p0, Leb2;->j:Lo31;

    invoke-direct {v0, v3, v1, v2}, Ldb2;-><init>(Lo31;LF7;Z)V

    const v1, 0x76c8d1d0

    invoke-static {v1, v0, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
