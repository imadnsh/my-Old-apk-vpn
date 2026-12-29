.class public final LIL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:J

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:LjP1;

.field public final synthetic m:Lgt;

.field public final synthetic n:LBx0;

.field public final synthetic o:LTK;

.field public final synthetic p:I


# direct methods
.method public constructor <init>(Lh11;JLkotlin/jvm/functions/Function1;LjP1;Lgt;LBx0;LTK;I)V
    .locals 0

    iput-object p1, p0, LIL;->i:Lh11;

    iput-wide p2, p0, LIL;->j:J

    iput-object p4, p0, LIL;->k:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LIL;->l:LjP1;

    iput-object p6, p0, LIL;->m:Lgt;

    iput-object p7, p0, LIL;->n:LBx0;

    iput-object p8, p0, LIL;->o:LTK;

    iput p9, p0, LIL;->p:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LIL;->p:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v0, p0, LIL;->i:Lh11;

    iget-wide v1, p0, LIL;->j:J

    iget-object v3, p0, LIL;->k:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LIL;->l:LjP1;

    iget-object v5, p0, LIL;->m:Lgt;

    iget-object v6, p0, LIL;->n:LBx0;

    iget-object v7, p0, LIL;->o:LTK;

    invoke-static/range {v0 .. v9}, LNL;->m(Lh11;JLkotlin/jvm/functions/Function1;LjP1;Lgt;LBx0;LTK;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
