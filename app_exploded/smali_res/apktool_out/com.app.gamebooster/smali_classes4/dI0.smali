.class public final synthetic LdI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    iput p2, p0, LdI0;->a:I

    iput-object p1, p0, LdI0;->b:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LdI0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/content/Context;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Landroid/widget/ImageView;

    iget-object v0, p0, LdI0;->b:Landroid/content/Context;

    invoke-direct {p1, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object v0, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    return-object p1

    :pswitch_0
    check-cast p1, Lm11;

    const-string v0, "$this$module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LdI0;->b:Landroid/content/Context;

    instance-of v1, v0, Landroid/app/Application;

    const-class v2, Landroid/content/Context;

    if-eqz v1, :cond_0

    new-instance v7, LeI0;

    const/4 v1, 0x0

    invoke-direct {v7, v0, v1}, LeI0;-><init>(Landroid/content/Context;I)V

    sget-object v4, LTs;->i:Lu12;

    sget-object v8, LbH0;->a:LbH0;

    new-instance v3, Lxn;

    sget-object v0, LIF1;->a:LJF1;

    const-class v1, Landroid/app/Application;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v6, 0x0

    invoke-direct/range {v3 .. v8}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v1, LPU1;

    invoke-direct {v1, v3}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {p1, v1}, Lm11;->a(Lgx0;)V

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    iget-object v2, v3, Lxn;->f:Ljava/lang/Object;

    check-cast v2, Ljava/util/Collection;

    invoke-static {v2, v0}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    iput-object v2, v3, Lxn;->f:Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v0}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "::"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lm11;->c:Ljava/util/LinkedHashMap;

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    new-instance v6, LeI0;

    const/4 v1, 0x1

    invoke-direct {v6, v0, v1}, LeI0;-><init>(Landroid/content/Context;I)V

    sget-object v3, LTs;->i:Lu12;

    sget-object v7, LbH0;->a:LbH0;

    move-object v0, v2

    new-instance v2, Lxn;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v0, LPU1;

    invoke-direct {v0, v2}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {p1, v0}, Lm11;->a(Lgx0;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
