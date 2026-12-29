.class public final synthetic Lq40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lte0;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:LGe0;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lh11;LXi1;Lkotlin/jvm/functions/Function1;Lte0;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    const/4 p7, 0x0

    iput p7, p0, Lq40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq40;->d:Ljava/lang/Object;

    iput-object p2, p0, Lq40;->e:Ljava/lang/Object;

    iput-object p3, p0, Lq40;->f:LGe0;

    iput-object p4, p0, Lq40;->c:Lte0;

    iput-object p5, p0, Lq40;->b:Ljava/lang/String;

    iput-object p6, p0, Lq40;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ls40;Lte0;Lte0;Lte0;Lte0;I)V
    .locals 0

    .line 2
    const/4 p7, 0x1

    iput p7, p0, Lq40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq40;->b:Ljava/lang/String;

    iput-object p2, p0, Lq40;->d:Ljava/lang/Object;

    iput-object p3, p0, Lq40;->c:Lte0;

    iput-object p4, p0, Lq40;->e:Ljava/lang/Object;

    iput-object p5, p0, Lq40;->f:LGe0;

    iput-object p6, p0, Lq40;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lq40;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lq40;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ls40;

    iget-object v0, p0, Lq40;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lte0;

    iget-object v0, p0, Lq40;->f:LGe0;

    move-object v5, v0

    check-cast v5, Lte0;

    iget-object v0, p0, Lq40;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lte0;

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p1, 0x36181

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v1, p0, Lq40;->b:Ljava/lang/String;

    iget-object v3, p0, Lq40;->c:Lte0;

    invoke-static/range {v1 .. v8}, Ls81;->b(Ljava/lang/String;Ls40;Lte0;Lte0;Lte0;Lte0;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lq40;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, Lq40;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LXi1;

    iget-object v0, p0, Lq40;->f:LGe0;

    move-object v3, v0

    check-cast v3, Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Lq40;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Ljava/lang/String;

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0xc01

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v4, p0, Lq40;->c:Lte0;

    iget-object v5, p0, Lq40;->b:Ljava/lang/String;

    invoke-static/range {v1 .. v8}, Lr40;->b(Lh11;LXi1;Lkotlin/jvm/functions/Function1;Lte0;Ljava/lang/String;Ljava/lang/String;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
