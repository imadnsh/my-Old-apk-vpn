.class public final Lzh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LBh1;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:LSx0;

.field public final synthetic m:Lh11;

.field public final synthetic n:LF72;

.field public final synthetic o:LAS1;

.field public final synthetic p:F

.field public final synthetic q:F

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public constructor <init>(LBh1;ZZLSx0;Lh11;LF72;LAS1;FFII)V
    .locals 0

    iput-object p1, p0, Lzh1;->i:LBh1;

    iput-boolean p2, p0, Lzh1;->j:Z

    iput-boolean p3, p0, Lzh1;->k:Z

    iput-object p4, p0, Lzh1;->l:LSx0;

    iput-object p5, p0, Lzh1;->m:Lh11;

    iput-object p6, p0, Lzh1;->n:LF72;

    iput-object p7, p0, Lzh1;->o:LAS1;

    iput p8, p0, Lzh1;->p:F

    iput p9, p0, Lzh1;->q:F

    iput p10, p0, Lzh1;->r:I

    iput p11, p0, Lzh1;->s:I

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

    iget p1, p0, Lzh1;->r:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v10

    iget v11, p0, Lzh1;->s:I

    iget-object v0, p0, Lzh1;->i:LBh1;

    iget-boolean v1, p0, Lzh1;->j:Z

    iget-boolean v2, p0, Lzh1;->k:Z

    iget-object v3, p0, Lzh1;->l:LSx0;

    iget-object v4, p0, Lzh1;->m:Lh11;

    iget-object v5, p0, Lzh1;->n:LF72;

    iget-object v6, p0, Lzh1;->o:LAS1;

    iget v7, p0, Lzh1;->p:F

    iget v8, p0, Lzh1;->q:F

    invoke-virtual/range {v0 .. v11}, LBh1;->a(ZZLSx0;Lh11;LF72;LAS1;FFLXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
