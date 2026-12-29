.class public final LAL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lte0;

.field public final synthetic o:Lte0;

.field public final synthetic p:Lte0;

.field public final synthetic q:LTK;

.field public final synthetic r:I


# direct methods
.method public constructor <init>(Lh11;ZZZLjava/lang/String;Lte0;Lte0;Lte0;LTK;I)V
    .locals 0

    iput-object p1, p0, LAL;->i:Lh11;

    iput-boolean p2, p0, LAL;->j:Z

    iput-boolean p3, p0, LAL;->k:Z

    iput-boolean p4, p0, LAL;->l:Z

    iput-object p5, p0, LAL;->m:Ljava/lang/String;

    iput-object p6, p0, LAL;->n:Lte0;

    iput-object p7, p0, LAL;->o:Lte0;

    iput-object p8, p0, LAL;->p:Lte0;

    iput-object p9, p0, LAL;->q:LTK;

    iput p10, p0, LAL;->r:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v9, p1

    check-cast v9, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LAL;->r:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v10

    iget-object v0, p0, LAL;->i:Lh11;

    iget-boolean v1, p0, LAL;->j:Z

    iget-boolean v2, p0, LAL;->k:Z

    iget-boolean v3, p0, LAL;->l:Z

    iget-object v4, p0, LAL;->m:Ljava/lang/String;

    iget-object v5, p0, LAL;->n:Lte0;

    iget-object v6, p0, LAL;->o:Lte0;

    iget-object v7, p0, LAL;->p:Lte0;

    iget-object v8, p0, LAL;->q:LTK;

    invoke-static/range {v0 .. v10}, LNL;->h(Lh11;ZZZLjava/lang/String;Lte0;Lte0;Lte0;LTK;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
