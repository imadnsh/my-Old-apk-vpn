.class public final Lib2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LSG;

.field public final synthetic j:LF7;

.field public final synthetic k:F

.field public final synthetic l:Z

.field public final synthetic m:LV31;

.field public final synthetic n:LV31;


# direct methods
.method public constructor <init>(LSG;LF7;FZLV31;LV31;)V
    .locals 0

    iput-object p1, p0, Lib2;->i:LSG;

    iput-object p2, p0, Lib2;->j:LF7;

    iput p3, p0, Lib2;->k:F

    iput-boolean p4, p0, Lib2;->l:Z

    iput-object p5, p0, Lib2;->m:LV31;

    iput-object p6, p0, Lib2;->n:LV31;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    new-instance v0, Lhb2;

    iget-object v5, p0, Lib2;->n:LV31;

    const/4 v6, 0x0

    iget-object v1, p0, Lib2;->j:LF7;

    iget v2, p0, Lib2;->k:F

    iget-boolean v3, p0, Lib2;->l:Z

    iget-object v4, p0, Lib2;->m:LV31;

    invoke-direct/range {v0 .. v6}, Lhb2;-><init>(LF7;FZLV31;LV31;LyF;)V

    const/4 v1, 0x3

    iget-object v2, p0, Lib2;->i:LSG;

    const/4 v3, 0x0

    invoke-static {v2, v3, v3, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method
