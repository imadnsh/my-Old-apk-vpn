.class public final synthetic Li40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, Li40;->a:I

    iput-object p1, p0, Li40;->b:Landroid/content/Context;

    iput-object p2, p0, Li40;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Li40;->a:I

    check-cast p1, Landroid/widget/ImageView;

    packed-switch v0, :pswitch_data_0

    const-string v0, "img"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Li40;->b:Landroid/content/Context;

    invoke-static {v0}, Lcom/bumptech/glide/a;->c(Landroid/content/Context;)LuH1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LnH1;

    iget-object v2, v0, LuH1;->a:Lcom/bumptech/glide/a;

    iget-object v3, v0, LuH1;->b:Landroid/content/Context;

    const-class v4, Landroid/graphics/drawable/Drawable;

    invoke-direct {v1, v2, v0, v4, v3}, LnH1;-><init>(Lcom/bumptech/glide/a;LuH1;Ljava/lang/Class;Landroid/content/Context;)V

    iget-object v0, p0, Li40;->c:Ljava/lang/String;

    invoke-virtual {v1, v0}, LnH1;->w(Ljava/lang/Object;)LnH1;

    move-result-object v0

    new-instance v1, LKw;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LJm;->n(LId2;Z)LJm;

    move-result-object v0

    check-cast v0, LnH1;

    invoke-virtual {v0, p1}, LnH1;->v(Landroid/widget/ImageView;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const-string v0, "img"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Li40;->b:Landroid/content/Context;

    invoke-static {v0}, Lcom/bumptech/glide/a;->c(Landroid/content/Context;)LuH1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LnH1;

    iget-object v2, v0, LuH1;->a:Lcom/bumptech/glide/a;

    iget-object v3, v0, LuH1;->b:Landroid/content/Context;

    const-class v4, Landroid/graphics/drawable/Drawable;

    invoke-direct {v1, v2, v0, v4, v3}, LnH1;-><init>(Lcom/bumptech/glide/a;LuH1;Ljava/lang/Class;Landroid/content/Context;)V

    iget-object v0, p0, Li40;->c:Ljava/lang/String;

    invoke-virtual {v1, v0}, LnH1;->w(Ljava/lang/Object;)LnH1;

    move-result-object v0

    new-instance v1, LKw;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LJm;->n(LId2;Z)LJm;

    move-result-object v0

    check-cast v0, LnH1;

    invoke-virtual {v0, p1}, LnH1;->v(Landroid/widget/ImageView;)V

    goto :goto_0

    :pswitch_1
    const-string v0, "img"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Li40;->b:Landroid/content/Context;

    invoke-static {v0}, Lcom/bumptech/glide/a;->c(Landroid/content/Context;)LuH1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LnH1;

    iget-object v2, v0, LuH1;->a:Lcom/bumptech/glide/a;

    iget-object v3, v0, LuH1;->b:Landroid/content/Context;

    const-class v4, Landroid/graphics/drawable/Drawable;

    invoke-direct {v1, v2, v0, v4, v3}, LnH1;-><init>(Lcom/bumptech/glide/a;LuH1;Ljava/lang/Class;Landroid/content/Context;)V

    iget-object v0, p0, Li40;->c:Ljava/lang/String;

    invoke-virtual {v1, v0}, LnH1;->w(Ljava/lang/Object;)LnH1;

    move-result-object v0

    new-instance v1, LKw;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LJm;->n(LId2;Z)LJm;

    move-result-object v0

    check-cast v0, LnH1;

    invoke-virtual {v0, p1}, LnH1;->v(Landroid/widget/ImageView;)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
