.class public final synthetic Lp62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lu62;


# direct methods
.method public synthetic constructor <init>(Lu62;I)V
    .locals 0

    iput p2, p0, Lp62;->a:I

    iput-object p1, p0, Lp62;->b:Lu62;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lp62;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "task"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->e()Z

    move-result v0

    iget-object v1, p0, Lp62;->b:Lu62;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Lu62;->c()V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    invoke-virtual {v1, p1}, Lu62;->d(Ljava/lang/Exception;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, Lu62;->e(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const-string v0, "task"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->e()Z

    move-result v0

    iget-object v1, p0, Lp62;->b:Lu62;

    if-eqz v0, :cond_2

    invoke-virtual {v1}, Lu62;->c()V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    invoke-virtual {v1, p1}, Lu62;->d(Ljava/lang/Exception;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, Lu62;->e(Ljava/lang/Object;)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
