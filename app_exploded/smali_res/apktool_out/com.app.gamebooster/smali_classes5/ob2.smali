.class public final Lob2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lh11;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Z

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(LF7;Lh11;LXa2;ZII)V
    .locals 0

    .line 1
    iput p6, p0, Lob2;->i:I

    iput-object p1, p0, Lob2;->j:Ljava/lang/Object;

    iput-object p2, p0, Lob2;->k:Lh11;

    iput-object p3, p0, Lob2;->l:Ljava/lang/Object;

    iput-boolean p4, p0, Lob2;->m:Z

    iput p5, p0, Lob2;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lte0;ZLh11;LwB;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lob2;->i:I

    .line 2
    iput-object p1, p0, Lob2;->j:Ljava/lang/Object;

    iput-boolean p2, p0, Lob2;->m:Z

    iput-object p3, p0, Lob2;->k:Lh11;

    iput-object p4, p0, Lob2;->l:Ljava/lang/Object;

    iput p5, p0, Lob2;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lob2;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lob2;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lte0;

    iget-object p1, p0, Lob2;->l:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LwB;

    iget p1, p0, Lob2;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-boolean v2, p0, Lob2;->m:Z

    iget-object v3, p0, Lob2;->k:Lh11;

    invoke-static/range {v1 .. v6}, LNL;->n(Lte0;ZLh11;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lob2;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, LF7;

    iget-object p1, p0, Lob2;->l:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LXa2;

    iget p1, p0, Lob2;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v1, p0, Lob2;->k:Lh11;

    iget-boolean v3, p0, Lob2;->m:Z

    invoke-static/range {v0 .. v5}, Lvb2;->k(LF7;Lh11;LXa2;ZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Lob2;->j:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, LF7;

    iget-object p1, p0, Lob2;->l:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LXa2;

    iget p1, p0, Lob2;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v1, p0, Lob2;->k:Lh11;

    iget-boolean v3, p0, Lob2;->m:Z

    invoke-static/range {v0 .. v5}, Lvb2;->e(LF7;Lh11;LXa2;ZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
