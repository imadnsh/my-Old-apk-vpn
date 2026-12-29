.class public final Lfb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:LXa2;

.field public final synthetic j:LF7;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LXa2;LF7;Z)V
    .locals 0

    iput-object p1, p0, Lfb2;->i:LXa2;

    iput-object p2, p0, Lfb2;->j:LF7;

    iput-boolean p3, p0, Lfb2;->k:Z

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lo31;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    sget-object p3, Le11;->a:Le11;

    sget v0, LAb2;->a:F

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object p3

    sget-object v0, LLj1;->D:LLj1;

    const/4 v1, 0x0

    invoke-static {p3, v1, v0}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p3

    sget v0, Lvb2;->a:F

    new-instance v1, Leb2;

    iget-object v2, p0, Lfb2;->j:LF7;

    iget-boolean v3, p0, Lfb2;->k:Z

    iget-object v4, p0, Lfb2;->i:LXa2;

    invoke-direct {v1, v4, p1, v2, v3}, Leb2;-><init>(LXa2;Lo31;LF7;Z)V

    const p1, -0x131782f0

    invoke-static {p1, v1, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p1

    const/16 v1, 0x1b0

    invoke-static {p3, v0, p1, p2, v1}, Lvb2;->l(Lh11;FLwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
