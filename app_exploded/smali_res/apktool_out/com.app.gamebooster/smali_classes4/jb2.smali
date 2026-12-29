.class public final Ljb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:LSG;

.field public final synthetic k:LF7;

.field public final synthetic l:F

.field public final synthetic m:Z

.field public final synthetic n:LV31;

.field public final synthetic o:LV31;


# direct methods
.method public constructor <init>(ZLSG;LF7;FZLV31;LV31;)V
    .locals 0

    iput-boolean p1, p0, Ljb2;->i:Z

    iput-object p2, p0, Ljb2;->j:LSG;

    iput-object p3, p0, Ljb2;->k:LF7;

    iput p4, p0, Ljb2;->l:F

    iput-boolean p5, p0, Ljb2;->m:Z

    iput-object p6, p0, Ljb2;->n:LV31;

    iput-object p7, p0, Ljb2;->o:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, LYP1;

    new-instance v0, Lib2;

    iget-object v5, p0, Ljb2;->n:LV31;

    iget-object v6, p0, Ljb2;->o:LV31;

    iget-object v1, p0, Ljb2;->j:LSG;

    iget-object v2, p0, Ljb2;->k:LF7;

    iget v3, p0, Ljb2;->l:F

    iget-boolean v4, p0, Ljb2;->m:Z

    invoke-direct/range {v0 .. v6}, Lib2;-><init>(LSG;LF7;FZLV31;LV31;)V

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LJP1;->b:LXP1;

    new-instance v2, Lz2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-boolean v0, p0, Ljb2;->i:Z

    invoke-static {p1, v0}, LWP1;->e(LYP1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
