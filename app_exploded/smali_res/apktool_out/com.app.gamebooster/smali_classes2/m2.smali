.class public final Lm2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lm2;->a:I

    iput-object p1, p0, Lm2;->b:Ljava/lang/Object;

    iput-object p2, p0, Lm2;->c:Ljava/lang/Object;

    iput-object p3, p0, Lm2;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lp2;LV02;LV81;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lm2;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2;->d:Ljava/lang/Object;

    iput-object p2, p0, Lm2;->b:Ljava/lang/Object;

    iput-object p3, p0, Lm2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lm2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lm2;->b:Ljava/lang/Object;

    check-cast v0, LtI0;

    iget-object v1, p0, Lm2;->c:Ljava/lang/Object;

    check-cast v1, LcE0;

    iget-object v2, p0, Lm2;->d:Ljava/lang/Object;

    check-cast v2, LfE0;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v3, v0, Ldx;

    if-eqz v3, :cond_3

    move-object v3, v0

    check-cast v3, Ldx;

    invoke-static {v3}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v2, v2, LfE0;->b:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v2}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    move-result-object v4

    const-string v5, "getInterfaces(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v3}, Lli;->B0([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v3

    if-ltz v3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Class;->getGenericInterfaces()[Ljava/lang/reflect/Type;

    move-result-object v0

    aget-object v0, v0, v3

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_0
    return-object v0

    :cond_1
    new-instance v2, LpI0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "No superclass of "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " in Java reflection for "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_2
    new-instance v2, LpI0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported superclass of "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_3
    new-instance v1, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Supertype not a class: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v0, p0, Lm2;->b:Ljava/lang/Object;

    check-cast v0, LXl1;

    iget-object v1, p0, Lm2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/io/ByteArrayInputStream;

    iget-object v2, p0, Lm2;->d:Ljava/lang/Object;

    check-cast v2, LhS;

    iget-object v2, v2, LhS;->b:LBL0;

    iget-object v2, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->p:Ljava/lang/Object;

    check-cast v2, LX40;

    check-cast v0, LtD0;

    invoke-virtual {v0, v1, v2}, LtD0;->b(Ljava/io/ByteArrayInputStream;LX40;)LD1;

    move-result-object v0

    return-object v0

    :pswitch_1
    new-instance v0, Lo2;

    iget-object v1, p0, Lm2;->d:Ljava/lang/Object;

    check-cast v1, Lp2;

    iget-object v2, p0, Lm2;->b:Ljava/lang/Object;

    check-cast v2, LV02;

    iget-object v3, p0, Lm2;->c:Ljava/lang/Object;

    check-cast v3, LV81;

    invoke-direct {v0, v1, v2, v3}, Lo2;-><init>(Lp2;LV02;LV81;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
