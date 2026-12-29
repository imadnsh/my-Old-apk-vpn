.class public final LVV1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:LbW1;

.field public final synthetic k:Z

.field public final synthetic l:Ls31;

.field public final synthetic m:LwB;

.field public final synthetic n:LwB;

.field public final synthetic o:I


# direct methods
.method public constructor <init>(Lh11;LbW1;ZLs31;LwB;LwB;I)V
    .locals 0

    iput-object p1, p0, LVV1;->i:Lh11;

    iput-object p2, p0, LVV1;->j:LbW1;

    iput-boolean p3, p0, LVV1;->k:Z

    iput-object p4, p0, LVV1;->l:Ls31;

    iput-object p5, p0, LVV1;->m:LwB;

    iput-object p6, p0, LVV1;->n:LwB;

    iput p7, p0, LVV1;->o:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LVV1;->o:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v0, p0, LVV1;->i:Lh11;

    iget-object v1, p0, LVV1;->j:LbW1;

    iget-boolean v2, p0, LVV1;->k:Z

    iget-object v3, p0, LVV1;->l:Ls31;

    iget-object v4, p0, LVV1;->m:LwB;

    iget-object v5, p0, LVV1;->n:LwB;

    invoke-static/range {v0 .. v7}, LYV1;->c(Lh11;LbW1;ZLs31;LwB;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
