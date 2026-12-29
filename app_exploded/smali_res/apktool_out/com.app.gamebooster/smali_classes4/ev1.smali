.class public final Lev1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:J

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(JLjava/lang/Object;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    iput p6, p0, Lev1;->i:I

    iput-wide p1, p0, Lev1;->j:J

    iput-object p3, p0, Lev1;->k:Ljava/lang/Object;

    iput-object p4, p0, Lev1;->l:Lkotlin/jvm/functions/Function2;

    iput p5, p0, Lev1;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lev1;->i:I

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, Lev1;->k:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LxV1;

    iget p1, p0, Lev1;->m:I

    or-int/lit8 v1, p1, 0x1

    iget-wide v2, p0, Lev1;->j:J

    iget-object v6, p0, Lev1;->l:Lkotlin/jvm/functions/Function2;

    invoke-static/range {v1 .. v6}, Lgw2;->d(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object p1, p0, Lev1;->k:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LF92;

    iget p1, p0, Lev1;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-wide v0, p0, Lev1;->j:J

    iget-object v3, p0, Lev1;->l:Lkotlin/jvm/functions/Function2;

    invoke-static/range {v0 .. v5}, LS72;->b(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object p1, p0, Lev1;->k:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LF92;

    iget p1, p0, Lev1;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-wide v0, p0, Lev1;->j:J

    iget-object v3, p0, Lev1;->l:Lkotlin/jvm/functions/Function2;

    invoke-static/range {v0 .. v5}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
