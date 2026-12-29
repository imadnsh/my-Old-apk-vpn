.class public final synthetic LYh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LV31;

.field public final synthetic c:LV31;

.field public final synthetic d:LV31;


# direct methods
.method public synthetic constructor <init>(LV31;LV31;LV31;I)V
    .locals 0

    iput p4, p0, LYh1;->a:I

    iput-object p1, p0, LYh1;->b:LV31;

    iput-object p2, p0, LYh1;->c:LV31;

    iput-object p3, p0, LYh1;->d:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LYh1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LYh1;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LYh1;->c:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf40;

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    invoke-interface {v1, v2}, LV31;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ls81;->e(LV31;Z)V

    iget-object v0, p0, LYh1;->d:LV31;

    invoke-interface {v0, v2}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    const/4 v0, 0x0

    iget-object v1, p0, LYh1;->b:LV31;

    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iget-object v1, p0, LYh1;->c:LV31;

    invoke-static {v1, v0}, Ls81;->e(LV31;Z)V

    sget-object v0, Lf40;->b:Lf40;

    iget-object v1, p0, LYh1;->d:LV31;

    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    const/4 v0, 0x0

    iget-object v1, p0, LYh1;->b:LV31;

    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iget-object v1, p0, LYh1;->c:LV31;

    invoke-static {v1, v0}, Ls81;->e(LV31;Z)V

    sget-object v0, Lf40;->a:Lf40;

    iget-object v1, p0, LYh1;->d:LV31;

    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, LYh1;->b:LV31;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ls81;->e(LV31;Z)V

    iget-object v2, p0, LYh1;->c:LV31;

    const/4 v3, 0x0

    invoke-interface {v2, v3}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-static {v0, v1}, Ls81;->e(LV31;Z)V

    iget-object v0, p0, LYh1;->d:LV31;

    invoke-interface {v0, v3}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, LYh1;->b:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LYh1;->c:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf40;

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    invoke-interface {v1, v2}, LV31;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ls81;->e(LV31;Z)V

    iget-object v0, p0, LYh1;->d:LV31;

    invoke-interface {v0, v2}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
