.class public final synthetic LFD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LNs2;

.field public final synthetic c:F

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;I)V
    .locals 0

    .line 1
    const/4 p5, 0x2

    iput p5, p0, LFD1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFD1;->b:LNs2;

    iput p2, p0, LFD1;->c:F

    iput-object p3, p0, LFD1;->d:Ljava/lang/Object;

    iput-object p4, p0, LFD1;->e:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(LNs2;FLjava/util/Map;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p5, p0, LFD1;->a:I

    iput-object p1, p0, LFD1;->b:LNs2;

    iput p2, p0, LFD1;->c:F

    iput-object p3, p0, LFD1;->d:Ljava/lang/Object;

    iput-object p4, p0, LFD1;->e:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LFD1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFD1;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroid/graphics/Bitmap;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v1, p0, LFD1;->b:LNs2;

    iget v2, p0, LFD1;->c:F

    iget-object v4, p0, LFD1;->e:Ljava/lang/String;

    invoke-static/range {v1 .. v6}, LLD1;->b(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object v1, p0, LFD1;->b:LNs2;

    iget-object p1, v1, LNs2;->a:Ljava/lang/String;

    iget-object p2, p0, LFD1;->d:Ljava/lang/Object;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Landroid/graphics/Bitmap;

    const/4 v6, 0x0

    iget v2, p0, LFD1;->c:F

    iget-object v4, p0, LFD1;->e:Ljava/lang/String;

    invoke-static/range {v1 .. v6}, LLD1;->b(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v5}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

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

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object v1, p0, LFD1;->b:LNs2;

    iget-object p1, v1, LNs2;->a:Ljava/lang/String;

    iget-object p2, p0, LFD1;->d:Ljava/lang/Object;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Landroid/graphics/Bitmap;

    const/4 v6, 0x0

    iget v2, p0, LFD1;->c:F

    iget-object v4, p0, LFD1;->e:Ljava/lang/String;

    invoke-static/range {v1 .. v6}, LLD1;->b(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;LXB;I)V

    goto :goto_3

    :cond_3
    invoke-virtual {v5}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
