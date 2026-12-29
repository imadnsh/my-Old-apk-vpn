.class public final synthetic LuB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LuB;->a:I

    iput-object p3, p0, LuB;->c:Ljava/lang/Object;

    iput-object p4, p0, LuB;->d:Ljava/lang/Object;

    iput-object p5, p0, LuB;->e:Ljava/lang/Object;

    iput-object p6, p0, LuB;->f:Ljava/lang/Object;

    iput p1, p0, LuB;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;I)V
    .locals 0

    .line 2
    const/4 p6, 0x1

    iput p6, p0, LuB;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuB;->c:Ljava/lang/Object;

    iput-object p2, p0, LuB;->d:Ljava/lang/Object;

    iput p3, p0, LuB;->b:I

    iput-object p4, p0, LuB;->e:Ljava/lang/Object;

    iput-object p5, p0, LuB;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LuB;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LuB;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, LuB;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, LuB;->e:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, LuB;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LuB;->b:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    invoke-static/range {v1 .. v6}, LR81;->f(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LuB;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, LuB;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, LuB;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, LuB;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LBx0;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x7

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget v3, p0, LuB;->b:I

    invoke-static/range {v1 .. v7}, Lr40;->g(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LuB;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LwB;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LuB;->b:I

    invoke-static {p1}, LCg2;->r0(I)I

    move-result p1

    or-int/lit8 v6, p1, 0x1

    iget-object v2, p0, LuB;->d:Ljava/lang/Object;

    iget-object v3, p0, LuB;->e:Ljava/lang/Object;

    iget-object v4, p0, LuB;->f:Ljava/lang/Object;

    invoke-virtual/range {v1 .. v6}, LwB;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
