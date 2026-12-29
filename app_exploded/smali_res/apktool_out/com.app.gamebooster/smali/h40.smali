.class public final synthetic Lh40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:LGe0;


# direct methods
.method public synthetic constructor <init>(Lh11;ZLN30;LJg1;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 2
    const/4 p6, 0x0

    iput p6, p0, Lh40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh40;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lh40;->b:Z

    iput-object p3, p0, Lh40;->d:Ljava/lang/Object;

    iput-object p4, p0, Lh40;->e:Ljava/lang/Object;

    iput-object p5, p0, Lh40;->f:LGe0;

    return-void
.end method

.method public synthetic constructor <init>(Lte0;Lte0;Lte0;Lte0;ZI)V
    .locals 0

    .line 1
    const/4 p6, 0x1

    iput p6, p0, Lh40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh40;->c:Ljava/lang/Object;

    iput-object p2, p0, Lh40;->d:Ljava/lang/Object;

    iput-object p3, p0, Lh40;->e:Ljava/lang/Object;

    iput-object p4, p0, Lh40;->f:LGe0;

    iput-boolean p5, p0, Lh40;->b:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lh40;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lh40;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lte0;

    iget-object v0, p0, Lh40;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lte0;

    iget-object v0, p0, Lh40;->e:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lte0;

    iget-object v0, p0, Lh40;->f:LGe0;

    move-object v4, v0

    check-cast v4, Lte0;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-boolean v5, p0, Lh40;->b:Z

    invoke-static/range {v1 .. v7}, LIK1;->H(Lte0;Lte0;Lte0;Lte0;ZLXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lh40;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, Lh40;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LN30;

    iget-object v0, p0, Lh40;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LJg1;

    iget-object v0, p0, Lh40;->f:LGe0;

    move-object v5, v0

    check-cast v5, Lkotlin/jvm/functions/Function1;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x7

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-boolean v2, p0, Lh40;->b:Z

    invoke-static/range {v1 .. v7}, Lr40;->c(Lh11;ZLN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
