.class public final synthetic Liq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LN30;Ljava/lang/String;ILte0;I)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    iput v0, p0, Liq;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liq;->d:Ljava/lang/Object;

    iput-object p2, p0, Liq;->e:Ljava/lang/Object;

    iput p3, p0, Liq;->b:I

    iput-object p4, p0, Liq;->f:Ljava/lang/Object;

    iput p5, p0, Liq;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lh11;Lp7;LwB;II)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Liq;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liq;->d:Ljava/lang/Object;

    iput-object p2, p0, Liq;->e:Ljava/lang/Object;

    iput-object p3, p0, Liq;->f:Ljava/lang/Object;

    iput p4, p0, Liq;->b:I

    iput p5, p0, Liq;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILPL0;LwB;I)V
    .locals 1

    .line 3
    const/4 v0, 0x2

    iput v0, p0, Liq;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liq;->d:Ljava/lang/Object;

    iput p2, p0, Liq;->b:I

    iput-object p3, p0, Liq;->e:Ljava/lang/Object;

    iput-object p4, p0, Liq;->f:Ljava/lang/Object;

    iput p5, p0, Liq;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;IILJg1;I)V
    .locals 0

    .line 4
    const/4 p6, 0x1

    iput p6, p0, Liq;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liq;->d:Ljava/lang/Object;

    iput-object p2, p0, Liq;->e:Ljava/lang/Object;

    iput p3, p0, Liq;->b:I

    iput p4, p0, Liq;->c:I

    iput-object p5, p0, Liq;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Liq;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Liq;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LN30;

    iget-object v0, p0, Liq;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Liq;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lte0;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, Liq;->c:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget v3, p0, Liq;->b:I

    invoke-static/range {v1 .. v6}, LIK1;->G(LN30;Ljava/lang/String;ILte0;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Liq;->e:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LPL0;

    iget-object v0, p0, Liq;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LwB;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Liq;->c:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v1, p0, Liq;->d:Ljava/lang/Object;

    iget v2, p0, Liq;->b:I

    invoke-static/range {v1 .. v6}, Lqh2;->c(Ljava/lang/Object;ILPL0;LwB;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Liq;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v0, p0, Liq;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Liq;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LJg1;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget v3, p0, Liq;->b:I

    iget v4, p0, Liq;->c:I

    invoke-static/range {v1 .. v7}, Lr40;->f(Ljava/lang/String;Ljava/lang/String;IILJg1;LXB;I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Liq;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, Liq;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lp7;

    iget-object v0, p0, Liq;->f:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LwB;

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Liq;->b:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget v6, p0, Liq;->c:I

    invoke-static/range {v1 .. v6}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
