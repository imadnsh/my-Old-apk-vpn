.class public final LcJ;
.super Luh0;
.source "SourceFile"


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/io/Serializable;


# direct methods
.method public constructor <init>(LYE1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LcJ;->f:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LcJ;->h:Ljava/io/Serializable;

    iput-object p2, p0, LcJ;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p3, p0, LcJ;->f:I

    iput-object p1, p0, LcJ;->g:Ljava/lang/Object;

    iput-object p2, p0, LcJ;->h:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final O()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LcJ;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LSC0;

    if-nez v0, :cond_0

    sget-object v0, LSC0;->d:LSC0;

    :cond_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lmt;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, [Z

    const/4 v1, 0x0

    aget-boolean v0, v0, v1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, LcJ;->f:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    check-cast p1, Lmt;

    const-string v0, "current"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, LYE1;

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    if-nez v1, :cond_0

    iget-object v1, p0, LcJ;->g:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Ljava/lang/Object;)Z
    .locals 3

    iget v0, p0, LcJ;->f:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ldx;

    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, LYE1;

    const-string v1, "javaClassDescriptor"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LcJ;->g:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {p1, v1}, LY51;->P(Ldx;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v1, LWC0;->b:Ljava/util/LinkedHashSet;

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object p1, LSC0;->a:LSC0;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    sget-object v1, LWC0;->d:Ljava/util/LinkedHashSet;

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p1, LSC0;->b:LSC0;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_1
    sget-object v1, LWC0;->c:Ljava/util/LinkedHashSet;

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object p1, LSC0;->c:LSC0;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    sget-object v1, LWC0;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LSC0;->e:LSC0;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    :cond_3
    :goto_0
    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    if-nez p1, :cond_4

    const/4 p1, 0x1

    goto :goto_1

    :cond_4
    const/4 p1, 0x0

    :goto_1
    return p1

    :pswitch_0
    check-cast p1, Lmt;

    const-string v0, "current"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast p1, LYE1;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    if-nez p1, :cond_5

    const/4 p1, 0x1

    goto :goto_2

    :cond_5
    const/4 p1, 0x0

    :goto_2
    return p1

    :pswitch_1
    iget-object v0, p0, LcJ;->h:Ljava/io/Serializable;

    check-cast v0, [Z

    iget-object v1, p0, LcJ;->g:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_6

    aput-boolean v1, v0, v2

    :cond_6
    aget-boolean p1, v0, v2

    xor-int/2addr p1, v1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
