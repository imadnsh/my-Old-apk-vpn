.class public final synthetic LxG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LzG;


# direct methods
.method public synthetic constructor <init>(LzG;I)V
    .locals 0

    .line 1
    iput p2, p0, LxG;->a:I

    iput-object p1, p0, LxG;->b:LzG;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LzG;LYP1;)V
    .locals 0

    .line 2
    const/4 p2, 0x3

    iput p2, p0, LxG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LxG;->b:LzG;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LxG;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, LxG;->b:LzG;

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lwd;

    iget-boolean v0, v4, LzG;->f:Z

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v4, LzG;->e:LeN0;

    iget-object v0, v0, LeN0;->e:LR82;

    if-eqz v0, :cond_1

    new-instance v5, Le80;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    new-instance v6, LBA;

    invoke-direct {v6, p1, v3}, LBA;-><init>(Lwd;I)V

    const/4 p1, 0x2

    new-array p1, p1, [LfZ;

    aput-object v5, p1, v2

    aput-object v6, p1, v3

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object v2, v4, LzG;->e:LeN0;

    iget-object v4, v2, LeN0;->d:Lgz2;

    iget-object v2, v2, LeN0;->v:LjG;

    invoke-virtual {v4, p1}, Lgz2;->j(Ljava/util/List;)LB82;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, LR82;->a(LB82;LB82;)V

    invoke-virtual {v2, p1}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    move v2, v3

    goto :goto_1

    :cond_1
    iget-object v0, v4, LzG;->d:LB82;

    iget-object v1, v0, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget-wide v5, v0, LB82;->b:J

    sget v0, Lv92;->c:I

    const/16 v0, 0x20

    shr-long v7, v5, v0

    long-to-int v2, v7

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    long-to-int v5, v5

    invoke-static {v1, v2, v5, p1}, Lx12;->U0(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v4, LzG;->d:LB82;

    iget-wide v5, v2, LB82;->b:J

    shr-long/2addr v5, v0

    long-to-int v0, v5

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    add-int/2addr p1, v0

    invoke-static {p1, p1}, Lbv2;->g(II)J

    move-result-wide v5

    iget-object p1, v4, LzG;->e:LeN0;

    iget-object p1, p1, LeN0;->v:LjG;

    new-instance v0, LB82;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v5, v6, v2}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-virtual {p1, v0}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lwd;

    iget-object v0, v4, LzG;->e:LeN0;

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    iget-boolean v1, v4, LzG;->f:Z

    invoke-static {v0, p1, v1}, LzG;->u0(LeN0;Ljava/lang/String;Z)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/util/List;

    iget-object v0, v4, LzG;->e:LeN0;

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, v4, LzG;->e:LeN0;

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v0, Lf92;->a:Le92;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v2, v3

    :cond_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Ly9;

    iget-object v0, v4, LzG;->e:LeN0;

    iget-object v0, v0, LeN0;->t:LOl1;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v4, LzG;->e:LeN0;

    iget-object v0, v0, LeN0;->s:LOl1;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v4, LzG;->e:LeN0;

    iget-object p1, p1, Ly9;->a:Landroid/view/autofill/AutofillValue;

    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isText()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    move-result-object v1

    :cond_3
    const-string p1, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v1, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/String;

    iget-boolean p1, v4, LzG;->f:Z

    invoke-static {v0, v1, p1}, LzG;->u0(LeN0;Ljava/lang/String;Z)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
