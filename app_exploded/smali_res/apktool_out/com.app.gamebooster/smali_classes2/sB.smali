.class public final synthetic LsB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lde2;LZd2;Ljava/lang/Object;Ljava/lang/Object;Lf80;I)V
    .locals 1

    .line 3
    const/4 v0, 0x2

    iput v0, p0, LsB;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsB;->b:Ljava/lang/Object;

    iput-object p2, p0, LsB;->f:Ljava/lang/Object;

    iput-object p3, p0, LsB;->d:Ljava/lang/Object;

    iput-object p4, p0, LsB;->e:Ljava/lang/Object;

    iput-object p5, p0, LsB;->g:Ljava/lang/Object;

    iput p6, p0, LsB;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lh11;LIh;LKh;LAa0;LwB;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LsB;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsB;->d:Ljava/lang/Object;

    iput-object p2, p0, LsB;->e:Ljava/lang/Object;

    iput-object p3, p0, LsB;->f:Ljava/lang/Object;

    iput-object p4, p0, LsB;->g:Ljava/lang/Object;

    iput-object p5, p0, LsB;->b:Ljava/lang/Object;

    iput p6, p0, LsB;->c:I

    return-void
.end method

.method public synthetic constructor <init>(LwB;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LsB;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsB;->b:Ljava/lang/Object;

    iput-object p2, p0, LsB;->d:Ljava/lang/Object;

    iput-object p3, p0, LsB;->e:Ljava/lang/Object;

    iput-object p4, p0, LsB;->f:Ljava/lang/Object;

    iput-object p5, p0, LsB;->g:Ljava/lang/Object;

    iput p6, p0, LsB;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LsB;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LsB;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lde2;

    iget-object v0, p0, LsB;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LZd2;

    iget-object v0, p0, LsB;->g:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lf80;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LsB;->c:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v3, p0, LsB;->d:Ljava/lang/Object;

    iget-object v4, p0, LsB;->e:Ljava/lang/Object;

    invoke-static/range {v1 .. v7}, Lfe2;->a(Lde2;LZd2;Ljava/lang/Object;Ljava/lang/Object;Lf80;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LsB;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh11;

    iget-object v0, p0, LsB;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LIh;

    iget-object v0, p0, LsB;->f:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LKh;

    iget-object v0, p0, LsB;->g:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LAa0;

    iget-object v0, p0, LsB;->b:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LwB;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LsB;->c:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    invoke-static/range {v1 .. v7}, Lje0;->b(Lh11;LIh;LKh;LAa0;LwB;LXB;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LsB;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LwB;

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LsB;->c:I

    invoke-static {p1}, LCg2;->r0(I)I

    move-result p1

    or-int/lit8 v7, p1, 0x1

    iget-object v2, p0, LsB;->d:Ljava/lang/Object;

    iget-object v3, p0, LsB;->e:Ljava/lang/Object;

    iget-object v4, p0, LsB;->f:Ljava/lang/Object;

    iget-object v5, p0, LsB;->g:Ljava/lang/Object;

    invoke-virtual/range {v1 .. v7}, LwB;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
