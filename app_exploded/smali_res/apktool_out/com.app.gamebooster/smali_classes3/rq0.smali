.class public final Lrq0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lte0;

.field public final synthetic j:Lh11;

.field public final synthetic k:Z

.field public final synthetic l:Lqq0;

.field public final synthetic m:LwB;

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public constructor <init>(Lte0;Lh11;ZLqq0;LwB;II)V
    .locals 0

    iput-object p1, p0, Lrq0;->i:Lte0;

    iput-object p2, p0, Lrq0;->j:Lh11;

    iput-boolean p3, p0, Lrq0;->k:Z

    iput-object p4, p0, Lrq0;->l:Lqq0;

    iput-object p5, p0, Lrq0;->m:LwB;

    iput p6, p0, Lrq0;->n:I

    iput p7, p0, Lrq0;->o:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lrq0;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget v7, p0, Lrq0;->o:I

    iget-object v0, p0, Lrq0;->i:Lte0;

    iget-object v1, p0, Lrq0;->j:Lh11;

    iget-boolean v2, p0, Lrq0;->k:Z

    iget-object v3, p0, Lrq0;->l:Lqq0;

    iget-object v4, p0, Lrq0;->m:LwB;

    invoke-static/range {v0 .. v7}, Lgw2;->c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
