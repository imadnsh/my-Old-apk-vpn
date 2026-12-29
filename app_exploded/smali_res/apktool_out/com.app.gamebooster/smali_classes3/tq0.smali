.class public final Ltq0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lh11;

.field public final synthetic l:J

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LTr0;Ljava/lang/String;Lh11;JII)V
    .locals 0

    const/4 p6, 0x0

    iput p6, p0, Ltq0;->i:I

    .line 1
    iput-object p1, p0, Ltq0;->n:Ljava/lang/Object;

    iput-object p2, p0, Ltq0;->j:Ljava/lang/String;

    iput-object p3, p0, Ltq0;->k:Lh11;

    iput-wide p4, p0, Ltq0;->l:J

    iput p7, p0, Ltq0;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lhl1;Ljava/lang/String;Lh11;JI)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ltq0;->i:I

    .line 2
    iput-object p1, p0, Ltq0;->n:Ljava/lang/Object;

    iput-object p2, p0, Ltq0;->j:Ljava/lang/String;

    iput-object p3, p0, Ltq0;->k:Lh11;

    iput-wide p4, p0, Ltq0;->l:J

    iput p6, p0, Ltq0;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Ltq0;->i:I

    packed-switch v0, :pswitch_data_0

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Ltq0;->n:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lhl1;

    iget p1, p0, Ltq0;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v2, p0, Ltq0;->j:Ljava/lang/String;

    iget-object v3, p0, Ltq0;->k:Lh11;

    iget-wide v4, p0, Ltq0;->l:J

    invoke-static/range {v1 .. v7}, Luq0;->b(Lhl1;Ljava/lang/String;Lh11;JLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, Ltq0;->n:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, LTr0;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget v7, p0, Ltq0;->m:I

    iget-object v1, p0, Ltq0;->j:Ljava/lang/String;

    iget-object v2, p0, Ltq0;->k:Lh11;

    iget-wide v3, p0, Ltq0;->l:J

    invoke-static/range {v0 .. v7}, Luq0;->a(LTr0;Ljava/lang/String;Lh11;JLXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
