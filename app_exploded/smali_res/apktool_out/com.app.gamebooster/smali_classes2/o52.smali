.class public final Lo52;
.super Ljd1;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lp52;


# direct methods
.method public synthetic constructor <init>(Lp52;I)V
    .locals 0

    iput p2, p0, Lo52;->b:I

    iput-object p1, p0, Lo52;->c:Lp52;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Ljd1;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(LqF0;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    iget v0, p0, Lo52;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Landroid/graphics/drawable/Drawable;

    check-cast p2, Landroid/graphics/drawable/Drawable;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    invoke-static {p3, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-virtual {p1}, Lp52;->getReactContext()LS92;

    move-result-object p2

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "drawable"

    invoke-virtual {v1, p3, v3, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-lez v1, :cond_1

    invoke-static {v1, p2}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "android"

    invoke-virtual {v1, p3, v3, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-lez v1, :cond_2

    invoke-static {v1, p2}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_2
    const-string p2, "TabsScreen could not resolve drawable resource with the name "

    invoke-virtual {p2, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "TabsScreen"

    invoke-static {p3, p2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    invoke-virtual {p1, v0}, Lp52;->setIcon(Landroid/graphics/drawable/Drawable;)V

    :cond_3
    return-void

    :pswitch_1
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_2
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_3
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/Integer;

    check-cast p2, Ljava/lang/Integer;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_4
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/Integer;

    check-cast p2, Ljava/lang/Integer;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_5
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_6
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p0, Lo52;->c:Lp52;

    invoke-static {p1, p2, p3}, Lp52;->a(Lp52;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
