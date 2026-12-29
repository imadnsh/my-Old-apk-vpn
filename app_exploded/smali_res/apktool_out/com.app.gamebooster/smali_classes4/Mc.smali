.class public final LMc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Z

.field public final synthetic k:Lh11;

.field public final synthetic l:Lo10;

.field public final synthetic m:LP30;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:LwB;

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public synthetic constructor <init>(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;III)V
    .locals 0

    iput p9, p0, LMc;->i:I

    iput-boolean p1, p0, LMc;->j:Z

    iput-object p2, p0, LMc;->k:Lh11;

    iput-object p3, p0, LMc;->l:Lo10;

    iput-object p4, p0, LMc;->m:LP30;

    iput-object p5, p0, LMc;->n:Ljava/lang/String;

    iput-object p6, p0, LMc;->o:LwB;

    iput p7, p0, LMc;->p:I

    iput p8, p0, LMc;->q:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LMc;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LMc;->p:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget v9, p0, LMc;->q:I

    iget-boolean v1, p0, LMc;->j:Z

    iget-object v2, p0, LMc;->k:Lh11;

    iget-object v3, p0, LMc;->l:Lo10;

    iget-object v4, p0, LMc;->m:LP30;

    iget-object v5, p0, LMc;->n:Ljava/lang/String;

    iget-object v6, p0, LMc;->o:LwB;

    invoke-static/range {v1 .. v9}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LMc;->p:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget v8, p0, LMc;->q:I

    iget-boolean v0, p0, LMc;->j:Z

    iget-object v1, p0, LMc;->k:Lh11;

    iget-object v2, p0, LMc;->l:Lo10;

    iget-object v3, p0, LMc;->m:LP30;

    iget-object v4, p0, LMc;->n:Ljava/lang/String;

    iget-object v5, p0, LMc;->o:LwB;

    invoke-static/range {v0 .. v8}, Lsh0;->c(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
