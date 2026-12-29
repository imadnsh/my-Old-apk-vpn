.class public final synthetic LiK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lh11;

.field public final synthetic c:LxM0;

.field public final synthetic d:La90;

.field public final synthetic e:Z

.field public final synthetic f:Ls9;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:I

.field public final synthetic i:Lrk1;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lh11;LxM0;Lrk1;Ljava/lang/Object;Ljava/lang/Object;La90;ZLs9;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    iput p11, p0, LiK0;->a:I

    iput-object p1, p0, LiK0;->b:Lh11;

    iput-object p2, p0, LiK0;->c:LxM0;

    iput-object p3, p0, LiK0;->i:Lrk1;

    iput-object p4, p0, LiK0;->j:Ljava/lang/Object;

    iput-object p5, p0, LiK0;->k:Ljava/lang/Object;

    iput-object p6, p0, LiK0;->d:La90;

    iput-boolean p7, p0, LiK0;->e:Z

    iput-object p8, p0, LiK0;->f:Ls9;

    iput-object p9, p0, LiK0;->g:Lkotlin/jvm/functions/Function1;

    iput p10, p0, LiK0;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LiK0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LiK0;->j:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LIh;

    iget-object v0, p0, LiK0;->k:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ln7;

    move-object v10, p1

    check-cast v10, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LiK0;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v11

    iget-object v1, p0, LiK0;->b:Lh11;

    iget-object v2, p0, LiK0;->c:LxM0;

    iget-object v3, p0, LiK0;->i:Lrk1;

    iget-object v6, p0, LiK0;->d:La90;

    iget-boolean v7, p0, LiK0;->e:Z

    iget-object v8, p0, LiK0;->f:Ls9;

    iget-object v9, p0, LiK0;->g:Lkotlin/jvm/functions/Function1;

    invoke-static/range {v1 .. v11}, LGz0;->l(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LiK0;->i:Lrk1;

    move-object v3, v0

    check-cast v3, Ltk1;

    iget-object v0, p0, LiK0;->j:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LKh;

    iget-object v0, p0, LiK0;->k:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ll7;

    move-object v10, p1

    check-cast v10, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LiK0;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v11

    iget-object v1, p0, LiK0;->b:Lh11;

    iget-object v2, p0, LiK0;->c:LxM0;

    iget-object v6, p0, LiK0;->d:La90;

    iget-boolean v7, p0, LiK0;->e:Z

    iget-object v8, p0, LiK0;->f:Ls9;

    iget-object v9, p0, LiK0;->g:Lkotlin/jvm/functions/Function1;

    invoke-static/range {v1 .. v11}, LGz0;->k(Lh11;LxM0;Ltk1;LKh;Ll7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
