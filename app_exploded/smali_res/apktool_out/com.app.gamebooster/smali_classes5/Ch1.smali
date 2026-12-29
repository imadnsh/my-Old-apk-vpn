.class public final LCh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:Ls31;

.field public final synthetic l:LF72;

.field public final synthetic m:LAS1;


# direct methods
.method public constructor <init>(ZZLs31;LF72;LAS1;)V
    .locals 0

    iput-boolean p1, p0, LCh1;->i:Z

    iput-boolean p2, p0, LCh1;->j:Z

    iput-object p3, p0, LCh1;->k:Ls31;

    iput-object p4, p0, LCh1;->l:LF72;

    iput-object p5, p0, LCh1;->m:LAS1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v9, p1

    check-cast v9, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    move-object p1, v9

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v0, LBh1;->a:LBh1;

    const/high16 v10, 0x6000000

    const/16 v11, 0xc8

    iget-boolean v1, p0, LCh1;->i:Z

    iget-boolean v2, p0, LCh1;->j:Z

    iget-object v3, p0, LCh1;->k:Ls31;

    const/4 v4, 0x0

    iget-object v5, p0, LCh1;->l:LF72;

    iget-object v6, p0, LCh1;->m:LAS1;

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v0 .. v11}, LBh1;->a(ZZLSx0;Lh11;LF72;LAS1;FFLXB;II)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
