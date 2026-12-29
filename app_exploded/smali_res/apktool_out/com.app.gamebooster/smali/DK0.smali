.class public final synthetic LDK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/util/Collection;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LDK0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LDK0;->b:I

    iput-object p2, p0, LDK0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LHK0;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LDK0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDK0;->c:Ljava/lang/Object;

    iput p2, p0, LDK0;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LDK0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDK0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/Collection;

    check-cast p1, Ljava/util/List;

    iget v1, p0, LDK0;->b:I

    invoke-interface {p1, v1, v0}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LDK0;->c:Ljava/lang/Object;

    check-cast v0, LHK0;

    check-cast p1, LQL0;

    iget-object v0, v0, LHK0;->a:LQO;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p1, LQL0;->a:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    const/4 v0, 0x2

    :cond_1
    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_2

    iget v2, p0, LDK0;->b:I

    add-int/2addr v2, v1

    invoke-virtual {p1, v2}, LQL0;->a(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
