.class public final synthetic LfJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LJs2;

.field public final synthetic c:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(LJs2;Landroid/graphics/Bitmap;I)V
    .locals 0

    iput p3, p0, LfJ;->a:I

    iput-object p1, p0, LfJ;->b:LJs2;

    iput-object p2, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LfJ;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    packed-switch v0, :pswitch_data_0

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    const/16 p2, 0x30

    iget-object v0, p0, LfJ;->b:LJs2;

    iget-object v1, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-static {v0, v2, v1, p1, p2}, LrJ;->a(LJs2;ZLandroid/graphics/Bitmap;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    and-int/2addr p2, v2

    move-object v4, p1

    check-cast v4, LfC;

    invoke-virtual {v4, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LfJ;->b:LJs2;

    invoke-static {p1}, LrJ;->h(LJs2;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "app://route/DailyGG"

    const-string v1, "daily_gg_small"

    invoke-static {v0, v1, p2}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object p2

    invoke-static {p2}, LrJ;->i(LKZ1;)Lfh0;

    move-result-object v1

    new-instance p2, LfJ;

    const/4 v0, 0x5

    iget-object v2, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-direct {p2, p1, v2, v0}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    const p1, 0x43029a6a

    invoke-static {p1, p2, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    const/4 v6, 0x2

    const/4 v2, 0x0

    invoke-static/range {v1 .. v6}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_3

    :cond_3
    invoke-virtual {v4}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_4

    move v0, v2

    goto :goto_4

    :cond_4
    const/4 v0, 0x0

    :goto_4
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_5

    new-instance p2, LfJ;

    const/4 v0, 0x4

    iget-object v1, p0, LfJ;->b:LJs2;

    iget-object v2, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-direct {p2, v1, v2, v0}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    const v0, 0x9aad58c

    invoke-static {v0, p2, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v0, 0x30

    const/4 v1, 0x0

    invoke-static {v1, p2, p1, v0}, LLV1;->e(LCY;LwB;LXB;I)V

    goto :goto_5

    :cond_5
    invoke-virtual {p1}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_6

    move v0, v2

    goto :goto_6

    :cond_6
    const/4 v0, 0x0

    :goto_6
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_7

    const/16 p2, 0x30

    iget-object v0, p0, LfJ;->b:LJs2;

    iget-object v1, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-static {v0, v2, v1, p1, p2}, LrJ;->a(LJs2;ZLandroid/graphics/Bitmap;LXB;I)V

    goto :goto_7

    :cond_7
    invoke-virtual {p1}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_8

    move v0, v2

    goto :goto_8

    :cond_8
    const/4 v0, 0x0

    :goto_8
    and-int/2addr p2, v2

    move-object v4, p1

    check-cast v4, LfC;

    invoke-virtual {v4, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, p0, LfJ;->b:LJs2;

    invoke-static {p1}, LrJ;->h(LJs2;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "app://route/DailyGG"

    const-string v1, "daily_gg_medium"

    invoke-static {v0, v1, p2}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object p2

    invoke-static {p2}, LrJ;->i(LKZ1;)Lfh0;

    move-result-object v1

    new-instance p2, LfJ;

    const/4 v0, 0x2

    iget-object v2, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-direct {p2, p1, v2, v0}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    const p1, 0x26566b42

    invoke-static {p1, p2, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    const/4 v6, 0x2

    const/4 v2, 0x0

    invoke-static/range {v1 .. v6}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_9

    :cond_9
    invoke-virtual {v4}, LfC;->R()V

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_a

    move v0, v2

    goto :goto_a

    :cond_a
    const/4 v0, 0x0

    :goto_a
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_b

    new-instance p2, LfJ;

    const/4 v0, 0x1

    iget-object v1, p0, LfJ;->b:LJs2;

    iget-object v2, p0, LfJ;->c:Landroid/graphics/Bitmap;

    invoke-direct {p2, v1, v2, v0}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    const v0, 0x34b59460

    invoke-static {v0, p2, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v0, 0x30

    const/4 v1, 0x0

    invoke-static {v1, p2, p1, v0}, LLV1;->e(LCY;LwB;LXB;I)V

    goto :goto_b

    :cond_b
    invoke-virtual {p1}, LfC;->R()V

    :goto_b
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
